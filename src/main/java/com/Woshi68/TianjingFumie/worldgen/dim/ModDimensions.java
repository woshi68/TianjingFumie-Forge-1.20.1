package com.Woshi68.TianjingFumie.worldgen.dim;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

import java.util.OptionalLong;


public class ModDimensions {

    public static final ResourceKey<LevelStem> HEAVEN_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "heaven"));
    public static final ResourceKey<Level> HEAVEN_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "heaven"));
    public static final ResourceKey<DimensionType> HEAVEN_DIMENSION_TYPE_KEY = ResourceKey.create(Registries.DIMENSION_TYPE,
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "heaven_type"));

    public static void bootstrap(BootstapContext<DimensionType> context) {
        context.register(HEAVEN_DIMENSION_TYPE_KEY, new DimensionType(
                OptionalLong.of(12000L),
           true,
                false,
                false,
                true,
                1.0,
                true,
                false,
                0,
                256,
                256,
                BlockTags.INFINIBURN_OVERWORLD,
                BuiltinDimensionTypes.OVERWORLD_EFFECTS,
                8.0f,
                new DimensionType.MonsterSettings(false,false, ConstantInt.of(0),0)));
    }

}
