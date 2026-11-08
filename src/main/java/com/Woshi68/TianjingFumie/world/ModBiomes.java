package com.Woshi68.TianjingFumie.world;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes {
    public static final ResourceKey<Biome> LOST_LAND_KEY =
            ResourceKey.create(Registries.BIOME,
                    ResourceLocation.parse(TianjingFumieMod.MOD_ID + ":lost_land"));

}