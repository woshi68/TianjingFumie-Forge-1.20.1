package com.Woshi68.TianjingFumie.item.tool;

import com.Woshi68.TianjingFumie.enchantment.ModEnchants;
import com.Woshi68.TianjingFumie.sound.ModSounds;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.sounds.SoundSource;

import java.util.UUID;

public class EvolvedHolySword extends SwordItem {
    private static final UUID SWORD_ATTACK_SPEED = UUID.fromString("88888888-bbbb-4444-9999-12345678ffff");
    private static final UUID HEAVEN_ATTACK_UUID = UUID.fromString("9e108850-1234-4321-aaaa-1234567890ab");
    private static final UUID HOLY_BASE_ATK_UUID = UUID.fromString("88888888-bbbb-4444-9999-12345678fff0");

    public EvolvedHolySword(Tier tier, int damage, float speed, Properties props) {
        super(tier, damage, speed, props);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create(super.getDefaultAttributeModifiers(slot));
        if (slot == EquipmentSlot.MAINHAND) {
            map.put(Attributes.ATTACK_SPEED,
                    new AttributeModifier(SWORD_ATTACK_SPEED, "holy_sword_speed", 0.15D, AttributeModifier.Operation.ADDITION));
            map.put(Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(HOLY_BASE_ATK_UUID, "holy_atk_bonus", 2D, AttributeModifier.Operation.ADDITION));
        }
        return map;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create(this.getDefaultAttributeModifiers(slot));

        if (slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND) {
            int enchantLevel = stack.getEnchantmentLevel(ModEnchants.HEAVEN_ATTACK.get());
            if (enchantLevel > 0) {
                double bonusAtk = enchantLevel * 10.0D;
                map.put(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(HEAVEN_ATTACK_UUID, "heaven_attack_bonus", bonusAtk, AttributeModifier.Operation.ADDITION));
            }
        }
        return map;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean hit = super.hurtEnemy(stack, target, attacker);
        if (!attacker.level().isClientSide() && hit) {
            float lifesteal = target.getHealth() * 0.20F;
            attacker.heal(lifesteal);
            attacker.level().addParticle(net.minecraft.core.particles.ParticleTypes.HEART,
                    attacker.getX(), attacker.getY() + 1, attacker.getZ(),
                    0, 0.1, 0);
            attacker.level().playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(),
                    ModSounds.EVOLVED_HOLY_SWORD_HIT.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return hit;
    }

    public static boolean isEvolvedHolySword(ItemStack stack) {
        return stack.getItem() instanceof EvolvedHolySword;
    }
}
