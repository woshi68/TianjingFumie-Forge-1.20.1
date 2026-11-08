package com.Woshi68.TianjingFumie.util;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.item.armor.AdvancedHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.BasicHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.EvolvedHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.PrimaryHolyArmorItem;
import net.minecraft.advancements.Advancement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID)
public class PlayerSealData {
    private static final String TAG_SEAL_LAYER = "seal_layer_count";
    private static final String TAG_KILLED_DEVOURER = "killed_devourer";
    private static final String TAG_KILLED_PRIEST = "killed_priest";
    private static final String TAG_KILLED_MESSENGER = "killed_messenger";
    private static final String TAG_SPAWNED_DEVOURER = "spawned_devourer";

    public static final int PER_LAYER_HEART = 12;
    public static final float PER_LAYER_DMG_UP = 0.20F;
    public static final float PER_LAYER_DMG_DOWN = 0.15F;
    public static final int MAX_LAYER = 3;

    private static final UUID HP_MOD_UUID = UUID.fromString("7e9f2d00-1111-4444-8888-aaaaaaaaaaaa");
    private static final UUID ATK_MOD_UUID = UUID.fromString("7e9f2d01-2222-4444-8888-aaaaaaaaaaaa");

    public static PlayerSealData get(Player player) {
        return new PlayerSealData();
    }

    public boolean isFirstSealUnlocked(Player player) {
        return getSealLayer(player) >= 1;
    }

    public static boolean hasKilledDevourer(Player player) {
        return player.getPersistentData().getBoolean(TAG_KILLED_DEVOURER);
    }

    public static void setKilledDevourer(Player player, boolean value) {
        player.getPersistentData().putBoolean(TAG_KILLED_DEVOURER, value);
    }

    public static boolean hasKilledPriest(Player player) {
        return player.getPersistentData().getBoolean(TAG_KILLED_PRIEST);
    }

    public static void setKilledPriest(Player player, boolean value) {
        player.getPersistentData().putBoolean(TAG_KILLED_PRIEST, value);
    }

    public static boolean hasKilledMessenger(Player player) {
        return player.getPersistentData().getBoolean(TAG_KILLED_MESSENGER);
    }

    public static void setKilledMessenger(Player player, boolean value) {
        player.getPersistentData().putBoolean(TAG_KILLED_MESSENGER, value);
    }

    public boolean hasSpawnedDevourer(Player player) {
        return player.getPersistentData().getBoolean(TAG_SPAWNED_DEVOURER);
    }

    public void setSpawnedDevourer(Player player, boolean value) {
        player.getPersistentData().putBoolean(TAG_SPAWNED_DEVOURER, value);
    }

    public void syncToPlayer(Player player) {
    }

    public static int getSealLayer(Player player) {
        CompoundTag tag = player.getPersistentData();
        return tag.getInt(TAG_SEAL_LAYER);
    }

    public static int getRequiredSeal(ItemStack stack) {
        if (stack.getItem() instanceof PrimaryHolyArmorItem) return 1;
        if (stack.getItem() instanceof AdvancedHolyArmorItem
                || stack.getItem() instanceof BasicHolyArmorItem) return 2;
        if (stack.getItem() instanceof EvolvedHolyArmorItem) return 3;
        return 0;
    }

    @SuppressWarnings("deprecation")
    public static boolean unlockOneLayer(Player player) {
        int layer = getSealLayer(player);
        if (layer >= MAX_LAYER) return false;
        CompoundTag tag = player.getPersistentData();
        tag.putInt(TAG_SEAL_LAYER, layer + 1);
        refreshSealBonus(player);

        if(player instanceof ServerPlayer sp){
            int newLayer = layer + 1;
            ResourceLocation rl;
            if(newLayer == 1){
                rl = ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "seal_1");
            }else if(newLayer == 2){
                rl = ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "seal_2");
            }else if(newLayer == 3){
                rl = ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "seal_3");
            }else{
                return true;
            }
            Advancement adv = sp.server.getAdvancements().getAdvancement(rl);
            if(adv != null){
                sp.getAdvancements().award(adv, "dummy");
            }
        }
        return true;
    }

    public static void grantAdvancement(ServerPlayer p, String advId, String criName)
    {
        ResourceLocation rl = ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, advId);
        Advancement adv = p.getServer().getAdvancements().getAdvancement(rl);
        if (adv == null)
        {
            return;
        }
        p.getAdvancements().award(adv, criName);
    }

    public static void grantAdvancement(ServerPlayer p, String advId) {
        grantAdvancement(p, advId, "dummy");
    }

    public static void refreshSealBonus(Player player) {
        if (player instanceof FakePlayer) return;

        double oldMaxHealth = player.getMaxHealth();
        float healthRatio = oldMaxHealth > 0.0D ? (float) (player.getHealth() / oldMaxHealth) : 1.0F;
        int layer = getSealLayer(player);
        player.getAttribute(Attributes.MAX_HEALTH).removeModifier(HP_MOD_UUID);
        player.getAttribute(Attributes.ATTACK_DAMAGE).removeModifier(ATK_MOD_UUID);

        if (layer > 0) {
            float addHp = layer * PER_LAYER_HEART;
            AttributeModifier hpMod = new AttributeModifier(HP_MOD_UUID, "seal_hp", addHp, AttributeModifier.Operation.ADDITION);
            player.getAttribute(Attributes.MAX_HEALTH).addTransientModifier(hpMod);

            float atkBonus = layer * PER_LAYER_DMG_UP;
            AttributeModifier atkMod = new AttributeModifier(ATK_MOD_UUID, "seal_atk", atkBonus, AttributeModifier.Operation.MULTIPLY_BASE);
            player.getAttribute(Attributes.ATTACK_DAMAGE).addTransientModifier(atkMod);
        }

        adjustHealthToMaxRatio(player, healthRatio);
    }

    public static void adjustHealthToMaxRatio(Player player, float healthRatio) {
        if (player.isAlive()) {
            player.setHealth((float) (player.getMaxHealth() * Math.max(0.0F, Math.min(1.0F, healthRatio))));
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        refreshSealBonus(player);
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        refreshSealBonus(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();
        CompoundTag oldTag = oldPlayer.getPersistentData();
        CompoundTag newTag = newPlayer.getPersistentData();

        int layer = oldTag.getInt(TAG_SEAL_LAYER);
        newTag.putInt(TAG_SEAL_LAYER, layer);

        boolean killDev = oldTag.getBoolean(TAG_KILLED_DEVOURER);
        newTag.putBoolean(TAG_KILLED_DEVOURER, killDev);

        boolean killPriest = oldTag.getBoolean(TAG_KILLED_PRIEST);
        newTag.putBoolean(TAG_KILLED_PRIEST, killPriest);

        boolean killMessenger = oldTag.getBoolean(TAG_KILLED_MESSENGER);
        newTag.putBoolean(TAG_KILLED_MESSENGER, killMessenger);

        boolean spawnDev = oldTag.getBoolean(TAG_SPAWNED_DEVOURER);
        newTag.putBoolean(TAG_SPAWNED_DEVOURER, spawnDev);

        refreshSealBonus(newPlayer);
    }
}