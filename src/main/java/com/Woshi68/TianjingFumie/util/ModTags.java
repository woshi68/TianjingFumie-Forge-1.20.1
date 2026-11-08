package com.Woshi68.TianjingFumie.util;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    public static final TagKey<Block> SCAN_ORES = TagKey.create(
            Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "scan_ores"));

    private ModTags() {
    }
}
