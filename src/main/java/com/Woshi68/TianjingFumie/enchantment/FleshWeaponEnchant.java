package com.Woshi68.TianjingFumie.enchantment;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class FleshWeaponEnchant extends Enchantment {
    public FleshWeaponEnchant() {
        super(Rarity.UNCOMMON, EnchantmentCategory.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND});
    }

    @Override
    public int getMinLevel() {
        return 1;
    }

    @Override
    public int getMaxLevel() {
        return 10;
    }

    @Override
    public boolean isAllowedOnBooks() {
        return true;
    }

    @Override
    public boolean isTreasureOnly() {
        return false;
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        return EnchantmentCategory.WEAPON.canEnchant(stack.getItem());
    }

    @Override
    public void doPostAttack(LivingEntity attacker, Entity target, int level) {
        if(target instanceof LivingEntity livingTarget){
            target.hurt(attacker.damageSources().mobAttack(attacker), level * 10.0F);
        }
        super.doPostAttack(attacker, target, level);
    }
}
