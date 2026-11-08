package com.Woshi68.TianjingFumie.worldgen.tree;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> HOLY_TREE_PLACED_KEY = PlacementUtils.createKey("holy_tree_placed");
    public static final ResourceKey<PlacedFeature> CORRUPT_HOLY_TREE_PLACED_KEY = PlacementUtils.createKey("corrupt_holy_tree_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?,?>> holderGetter = context.lookup(Registries.CONFIGURED_FEATURE);

        PlacementUtils.register(context,HOLY_TREE_PLACED_KEY,
                holderGetter.getOrThrow(ModConfiguredFeatures.HOLY_TREE_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(2,0.1F,2),
                        ModBlocks.HOLY_SAPLING.get()));

        PlacementUtils.register(context,CORRUPT_HOLY_TREE_PLACED_KEY,
                holderGetter.getOrThrow(ModConfiguredFeatures.CORRUPT_HOLY_TREE_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(2,0.1F,2),
                        ModBlocks.CORRUPT_HOLY_SAPLING.get()));
    }


    private static ResourceKey<PlacedFeature> createKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE,
                ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, name));
    }
}


