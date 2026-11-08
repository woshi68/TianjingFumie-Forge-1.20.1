package com.Woshi68.TianjingFumie.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraftforge.eventbus.api.IEventBus;

import static com.Woshi68.TianjingFumie.TianjingFumieMod.MOD_ID;
@SuppressWarnings("removal")
public class ModDimensions {
    public static final ResourceKey<Level> HEAVEN_DIM =
            ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(MOD_ID, "heaven_world"));

    public static final ResourceKey<LevelStem> HEAVEN_STEM =
            ResourceKey.create(Registries.LEVEL_STEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "heaven_world"));

    public static void register(IEventBus bus) {
    }
}