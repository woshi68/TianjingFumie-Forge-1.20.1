package com.Woshi68.TianjingFumie.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class FleshArmorEnchant extends Enchantment {
    public FleshArmorEnchant() {
        super(Rarity.UNCOMMON, EnchantmentCategory.ARMOR, EquipmentSlot.values());
    }

    @Override
    public int getMinLevel() {
        return 1;}

    @Override
    public boolean isAllowedOnBooks() {
        return true;}

    @Override
    public int getMaxLevel() {
        return 10;
    }

    @Override
    public boolean isTreasureOnly() {
        return false;
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        return EnchantmentCategory.ARMOR.canEnchant(stack.getItem());
    }
}
