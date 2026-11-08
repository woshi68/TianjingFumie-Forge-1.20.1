package com.Woshi68.TianjingFumie.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties DRIED_MEAL = new FoodProperties.Builder()
            .nutrition(10)
            .saturationMod(0.6F)
            .build();

    public static final FoodProperties SIMPLE_MEAL = new FoodProperties.Builder()
            .nutrition(12)
            .saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 2), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 1), 1.0F)
            .build();

    public static final FoodProperties SACRED_FEAST = new FoodProperties.Builder()
            .nutrition(20)
            .saturationMod(2.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 600, 2), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 4), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3600, 2), 1.0F)
            .alwaysEat()
            .build();

    public static final FoodProperties SMELTING_HONEY_CAKE = new FoodProperties.Builder()
            .nutrition(5)
            .saturationMod(0.8F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F)
            .build();

    public static final FoodProperties DISTANT_ANCHOR_JELLY = new FoodProperties.Builder()
            .nutrition(4)
            .saturationMod(0.7F)
            .build();

    public static final FoodProperties ORE_SCOUT_STEAK = new FoodProperties.Builder()
            .nutrition(8)
            .saturationMod(1.0F)
            .effect(() -> new MobEffectInstance(com.Woshi68.TianjingFumie.effect.ModEffects.ORE_SURVEY.get(), 4000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 4000, 0), 1.0F)
            .build();
}