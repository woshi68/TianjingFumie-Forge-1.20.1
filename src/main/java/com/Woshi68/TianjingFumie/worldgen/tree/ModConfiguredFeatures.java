package com.Woshi68.TianjingFumie.worldgen.tree;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

public class ModConfiguredFeatures {
public static final ResourceKey<ConfiguredFeature<?, ?>> HOLY_TREE_KEY = createKey("holy_tree");
public static final ResourceKey<ConfiguredFeature<?, ?>> CORRUPT_HOLY_TREE_KEY = createKey("corrupt_holy_tree");



    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        FeatureUtils.register(context,HOLY_TREE_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.HOLY_LOG.get()),
                        new StraightTrunkPlacer(4,2,1),
                        BlockStateProvider.simple(ModBlocks.HOLY_LEAVES.get()),
                        new BlobFoliagePlacer(ConstantInt.of(3),ConstantInt.of(2),3),
                        new TwoLayersFeatureSize(1,0,1)
                ).build());

        FeatureUtils.register(context,CORRUPT_HOLY_TREE_KEY, ModFeatures.CORRUPT_TREE.get(),
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.CORRUPT_HOLY_LOG.get()),
                        new StraightTrunkPlacer(4,2,1),
                        BlockStateProvider.simple(ModBlocks.CORRUPT_HOLY_LEAVES.get()),
                        new BlobFoliagePlacer(ConstantInt.of(3),ConstantInt.of(2),3),
                        new TwoLayersFeatureSize(1,0,1)
                ).build());
    }




    public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String pName) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID,pName));
    }
}
