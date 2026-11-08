package com.Woshi68.TianjingFumie.enchantment;

import com.Woshi68.TianjingFumie.item.armor.EvolvedHolyArmorItem;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class HeavenProtectionEnchant extends Enchantment {
    public HeavenProtectionEnchant() {
        super(Rarity.RARE, EnchantmentCategory.ARMOR, EquipmentSlot.values());
    }

    @Override
    public int getMaxLevel() {
        return 10;
    }

    @Override
    public int getDamageProtection(int level, DamageSource source) {
        return level * 3;
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        return stack.getItem() instanceof EvolvedHolyArmorItem;
    }
}