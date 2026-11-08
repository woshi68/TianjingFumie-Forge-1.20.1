package com.Woshi68.TianjingFumie.item.Tiers;

import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

public enum ModItemTiers implements Tier {
    HEAVEN_MATERIAL_NORMAL(3, 99999, 8F, 30F, 10,
            Ingredient.of(ModItems.HEAVEN_REALM_FRAGMENT.get())),
    HEAVEN_MATERIAL(4, 99999, 10.2F, 50F, 18,
            Ingredient.of(ModItems.HEAVEN_REALM_FRAGMENT.get()));

    private final int miningLevel;
    private final int uses;
    private final float speed;
    private final float attackDamageBonus;
    private final int enchantmentValue;
    private final Ingredient repairIngredient;

    ModItemTiers(int miningLevel, int uses, float speed, float attackDamageBonus, int enchantmentValue, Ingredient repairIngredient) {
        this.miningLevel = miningLevel;
        this.uses = uses;
        this.speed = speed;
        this.attackDamageBonus = attackDamageBonus;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getUses() {
        return this.uses;
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.attackDamageBonus;
    }

    @Override
    @Deprecated
    public int getLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient;
    }
}