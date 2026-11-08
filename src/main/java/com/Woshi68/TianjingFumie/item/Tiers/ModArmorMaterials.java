package com.Woshi68.TianjingFumie.item.Tiers;

import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
    PRIMARY_HOLY_ARMOR("primary_holy", 12, new int[]{4,7,6,4}, 8, SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.0F, 0F, () -> Ingredient.of(ModItems.HEAVEN_REALM_FRAGMENT.get())),
    ADVANCED_HOLY_ARMOR("advanced_holy", 20, new int[]{6,10,8,6}, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, 3.0F, 0.05F, 0F, () -> Ingredient.of(ModItems.HEAVEN_REALM_FRAGMENT.get())),
    BASIC_HOLY_ARMOR("basic_holy", 32, new int[]{8,14,12,8}, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, 10F, 0.5F, 0F, () -> Ingredient.of(ModItems.HEAVEN_REALM_FRAGMENT.get())),
    HOLY_ARMOR("holy", 45, new int[]{20,30,25,20}, 20, SoundEvents.ARMOR_EQUIP_NETHERITE, 18F, 4.0F, 1.2F, () -> Ingredient.of(ModItems.HEAVEN_REALM_CORE.get()));

    public static final String MOD_ID = "tianjingfumie_mod";

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};
    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantValue;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResist;
    private final float extraScale;
    private final Supplier<Ingredient> repairIngredient;

    ModArmorMaterials(String name, int durMult, int[] prot, int ench, SoundEvent sound, float tough, float kb, float extraScale, Supplier<Ingredient> repair) {
        this.name = name;
        this.durabilityMultiplier = durMult;
        this.slotProtections = prot;
        this.enchantValue = ench;
        this.equipSound = sound;
        this.toughness = tough;
        this.knockbackResist = kb;
        this.extraScale = extraScale;
        this.repairIngredient = repair;
    }

    public float getExtraScale() {
        return this.extraScale;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return HEALTH_PER_SLOT[type.getSlot().getIndex()] * this.durabilityMultiplier;
    }
    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return this.slotProtections[type.getSlot().getIndex()];
    }
    @Override
    public int getEnchantmentValue() {
        return this.enchantValue;
    }
    @Override
    public SoundEvent getEquipSound() {
        return this.equipSound;
    }
    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return MOD_ID + ":" + this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }
    @Override
    public float getKnockbackResistance() {
        return this.knockbackResist;
    }
}