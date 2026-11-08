package com.Woshi68.TianjingFumie.worldgen.tree;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<CorruptTreeFeature> CORRUPT_TREE =
            FEATURES.register("corrupt_tree", () -> new CorruptTreeFeature(TreeConfiguration.CODEC));

    public static void register(net.minecraftforge.eventbus.api.IEventBus modEventBus) {
        FEATURES.register(modEventBus);
    }
}
