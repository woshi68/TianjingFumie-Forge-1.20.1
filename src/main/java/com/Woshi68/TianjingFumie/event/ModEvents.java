package com.Woshi68.TianjingFumie.event;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.effect.OreSurveyEffect;
import com.Woshi68.TianjingFumie.enchantment.ModEnchants;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.item.tool.EvolvedHolySword;
import com.Woshi68.TianjingFumie.sound.ModSounds;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    private static final HashMap<UUID, Long> WARN_COOLDOWN = new HashMap<>();
    private static final Set<UUID> SEAL_REJECTION_IN_PROGRESS = new HashSet<>();

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();
        newPlayer.getAbilities().instabuild = oldPlayer.getAbilities().instabuild;
        newPlayer.getAbilities().mayfly = oldPlayer.getAbilities().mayfly;
        newPlayer.getAbilities().flying = oldPlayer.getAbilities().flying;
    }

    @SubscribeEvent
    public static void evolvedSwordSweep(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()
                || !(player.getMainHandItem().getItem() instanceof EvolvedHolySword)
                || !player.onGround()
                || player.isSprinting()
                || player.getAttackStrengthScale(0.5F) < 0.9F) {
            return;
        }

        Entity primaryTarget = event.getTarget();
        Vec3 look = player.getLookAngle().normalize();
        AABB sweepArea = player.getBoundingBox().inflate(3.0D, 1.0D, 3.0D);
        float sweepDamage = (float) Math.max(1.0D,
                player.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.6D);
        boolean hitAnything = false;

        for (LivingEntity target : player.level().getEntitiesOfClass(LivingEntity.class, sweepArea)) {
            if (target == player || target == primaryTarget || !target.isAlive()
                    || target.isAlliedTo(player)
                    || player.distanceToSqr(target) > 9.0D) {
                continue;
            }

            Vec3 toTarget = target.position().subtract(player.position()).multiply(1.0D, 0.0D, 1.0D);
            if (toTarget.lengthSqr() < 1.0E-6D) continue;
            toTarget = toTarget.normalize();
            if (look.x * toTarget.x + look.z * toTarget.z < 0.15D) continue;

            if (target.hurt(player.damageSources().playerAttack(player), sweepDamage)) {
                hitAnything = true;
            }
        }

        if (hitAnything) {
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1.0F, 1.0F);
            if (player.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.SWEEP_ATTACK,
                        player.getX() + look.x * 1.2D,
                        player.getY() + 0.8D,
                        player.getZ() + look.z * 1.2D,
                        1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        }
    }

    @SubscribeEvent
    public static void onTargetHurt(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        ItemStack mainHand = player.getMainHandItem();
        if (mainHand.getItem() instanceof EvolvedHolySword && ModSounds.EVOLVED_HOLY_SWORD_HIT.isPresent()) {
            float randomPitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
            player.level().playSound(
                    null,
                    event.getEntity().blockPosition(),
                    ModSounds.EVOLVED_HOLY_SWORD_HIT.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    randomPitch
            );
        }
    }

    @SubscribeEvent
    public static void heavenAttackBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        ItemStack mainHand = player.getMainHandItem();
        int level = mainHand.getEnchantmentLevel(ModEnchants.HEAVEN_ATTACK.get());
        if (level > 0) {
            event.setAmount(event.getAmount() + level * 3.0F);
        }
    }


    @SubscribeEvent
    public static void onEquipmentChanged(LivingEquipmentChangeEvent event){
        LivingEntity living = event.getEntity();
        if(living.level().isClientSide()) return;
        if(!(living instanceof Player player)) return;
        if (event.getSlot().getType() == EquipmentSlot.Type.HAND) return;

        ItemStack newStack = event.getTo();
        if(newStack.isEmpty()) return;

        int requiredSeal = PlayerSealData.getRequiredSeal(newStack);
        if (requiredSeal == 0 || PlayerSealData.getSealLayer(player) >= requiredSeal) return;

        UUID playerId = player.getUUID();
        if (!SEAL_REJECTION_IN_PROGRESS.add(playerId)) return;
        try {
            ItemStack rejectedStack = event.getTo().copy();
            ItemStack previousStack = event.getFrom().copy();

            player.setItemSlot(event.getSlot(), previousStack);
            if (!player.getInventory().add(rejectedStack) && !rejectedStack.isEmpty()) {
                player.drop(rejectedStack, false);
            }

            long now = System.currentTimeMillis();
            long lastWarn = WARN_COOLDOWN.getOrDefault(playerId, 0L);
            if (now - lastWarn >= 3000) {
                WARN_COOLDOWN.put(playerId, now);
                player.sendSystemMessage(Component.translatable("message.tianjingfumie.seal_not_enough"));
            }
        } finally {
            SEAL_REJECTION_IN_PROGRESS.remove(playerId);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        WARN_COOLDOWN.remove(event.getEntity().getUUID());
    }


    @SubscribeEvent
    public static void swordJumpCritAndLifesteal(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        ItemStack mainHand = player.getMainHandItem();
        if (!(mainHand.getItem() instanceof EvolvedHolySword)) return;
        if (!player.onGround() && player.fallDistance > 0 && !player.isFallFlying()) {
            float originalDamage = event.getAmount();
            event.setAmount(originalDamage * 1.5F);
            if (!player.level().isClientSide) {
                float heal = originalDamage * 0.25F;
                player.heal(heal);
                player.level().addParticle(net.minecraft.core.particles.ParticleTypes.HEART,
                        player.getX(), player.getY() + 1.2, player.getZ(),
                        0, 0.08, 0);
            }
            event.getEntity().level().broadcastEntityEvent(event.getEntity(), (byte) 29);
        }
    }

    @SubscribeEvent
    public static void devourEssenceRightClickUpgrade(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        ItemStack essenceStack = player.getOffhandItem();
        if (!essenceStack.is(ModItems.DEVOURER_ESSENCE.get())) {
            return;
        }
        ItemStack targetItem = player.getMainHandItem();
        if (targetItem.isEmpty()) return;


        Enchantment swordTier1 = ModEnchants.FLESH_WEAPON.get();
        Enchantment swordTier2 = ModEnchants.HEAVEN_ATTACK.get();
        Enchantment armorTier1 = ModEnchants.FLESH_ARMOR.get();
        Enchantment armorTier2 = ModEnchants.HEAVEN_PROTECTION.get();

        boolean upgraded = false;
        Map<Enchantment, Integer> enchMap = EnchantmentHelper.getEnchantments(targetItem);
        java.util.List<Enchantment> upgradableList = new java.util.ArrayList<>();

        int fleshWeaponLvl = targetItem.getEnchantmentLevel(swordTier1);
        int heavenAttackLvl = targetItem.getEnchantmentLevel(swordTier2);
        int fleshArmorLvl = targetItem.getEnchantmentLevel(armorTier1);
        int heavenProtLvl = targetItem.getEnchantmentLevel(armorTier2);

        if (fleshWeaponLvl > 0 && fleshWeaponLvl < swordTier1.getMaxLevel()) {
            upgradableList.add(swordTier1);
        }
        if (heavenAttackLvl > 0 && heavenAttackLvl < swordTier2.getMaxLevel()) {
            upgradableList.add(swordTier2);
        }
        if (fleshArmorLvl > 0 && fleshArmorLvl < armorTier1.getMaxLevel()) {
            upgradableList.add(armorTier1);
        }
        if (heavenProtLvl > 0 && heavenProtLvl < armorTier2.getMaxLevel()) {
            upgradableList.add(armorTier2);
        }

        boolean hasAnyModEnchant = fleshWeaponLvl>0 || heavenAttackLvl>0 || fleshArmorLvl>0 || heavenProtLvl>0;

        if (!upgradableList.isEmpty()) {
            Enchantment selected = upgradableList.get(player.getRandom().nextInt(upgradableList.size()));
            int oldLvl = targetItem.getEnchantmentLevel(selected);
            enchMap.put(selected, oldLvl + 1);
            upgraded = true;
        } else {

            boolean swordT1Max = fleshWeaponLvl == swordTier1.getMaxLevel();
            boolean noSwordT2 = heavenAttackLvl == 0;
            if(swordT1Max && noSwordT2 && swordTier2.canEnchant(targetItem)){
                enchMap.put(swordTier2,1);
                upgraded = true;
                player.sendSystemMessage(Component.literal("§6血肉飞升达到巅峰 解锁会心一击"));
            }

            boolean armorT1Max = fleshArmorLvl == armorTier1.getMaxLevel();
            boolean noArmorT2 = heavenProtLvl == 0;
            if(armorT1Max && noArmorT2 && armorTier2.canEnchant(targetItem)){
                enchMap.put(armorTier2,1);
                upgraded = true;
                player.sendSystemMessage(Component.literal("§6机械苦弱达到巅峰 解锁天境守护"));
            }

            if(!hasAnyModEnchant){
                Enchantment[] tier1List = {swordTier1, armorTier1};
                Enchantment[] validTier1 = java.util.Arrays.stream(tier1List)
                        .filter(e -> e.canEnchant(targetItem))
                        .toArray(Enchantment[]::new);
                if(validTier1.length > 0){
                    Enchantment firstEnchant = validTier1[player.getRandom().nextInt(validTier1.length)];
                    enchMap.put(firstEnchant, 1);
                    upgraded = true;
                }
            }
        }

        if (upgraded) {
            EnchantmentHelper.setEnchantments(enchMap, targetItem);
            essenceStack.shrink(1);
            player.getCooldowns().addCooldown(essenceStack.getItem(), 10);
            event.setCanceled(true);
        }
    }
    @Mod.EventBusSubscriber
    public static class FlightEffectEvents {
        @SubscribeEvent
        public static void onLivingFall(LivingFallEvent event) {
            LivingEntity entity = event.getEntity();
            if (entity.hasEffect(ModEffects.CREATIVE_FLIGHT.get())
                    || entity.hasEffect(ModEffects.REFINED_CREATIVE_FLIGHT.get())) {
                event.setCanceled(true);
            }

        }

        @SubscribeEvent
        public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
            Player player = event.getEntity();
            if (player.hasEffect(ModEffects.CREATIVE_FLIGHT.get())
                    && !player.isCreative() && !player.isSpectator()) {
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
            }
            OreSurveyEffect.clearSurvey(player.getUUID());
        }
    }
    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        ServerPlayer sp = (ServerPlayer) event.getEntity();
        CompoundTag tag = sp.getPersistentData();
        if(tag.getBoolean("devour_protected")){
            sp.setInvulnerable(false);
            tag.remove("devour_protected");
        }
    }

}
