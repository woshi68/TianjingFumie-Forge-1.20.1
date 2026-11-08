package com.Woshi68.TianjingFumie.world;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class OreFeatures {
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIG_ORES
            = DeferredRegister.create(Registries.CONFIGURED_FEATURE, TianjingFumieMod.MOD_ID);

    public static final DeferredRegister<PlacedFeature> PLACED_ORES
            = DeferredRegister.create(Registries.PLACED_FEATURE, TianjingFumieMod.MOD_ID);

    private static final TagMatchTest STONE_TARGET = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);

    public static final RegistryObject<ConfiguredFeature<?, ?>> HEAVEN_ORE_CONFIG = CONFIG_ORES.register(
            "heaven_realm_ore",
            () -> new ConfiguredFeature<>(
                    Feature.ORE,
                    new OreConfiguration(
                            List.of(OreConfiguration.target(STONE_TARGET, ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get().defaultBlockState())),
                            8
                    )
            )
    );

    public static final RegistryObject<PlacedFeature> HEAVEN_ORE_PLACED = PLACED_ORES.register(
            "heaven_realm_ore",
            () -> new PlacedFeature(
                    Holder.direct(HEAVEN_ORE_CONFIG.get()),
                    List.of(
                            CountPlacement.of(10),
                            HeightRangePlacement.uniform(
                                    VerticalAnchor.absolute(1),
                                    VerticalAnchor.absolute(64)
                            )
                    )
            )
    );

    public static void registerAll(net.minecraftforge.eventbus.api.IEventBus bus) {
        CONFIG_ORES.register(bus);
        PLACED_ORES.register(bus);
    }
}