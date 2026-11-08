package com.Woshi68.TianjingFumie.world.gen;

import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.util.Lazy;

public enum OreType {
    HEAVEN_REALM_FRAGMENT_ORE(
            Lazy.of(() -> ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get()),
            8,
            1,
            64
    );

    private final Lazy<Block> block;
    private final int maxVeinSize;
    private final int minHeight;
    private final int maxHeight;

    OreType(Lazy<Block> block, int maxVeinSize, int minHeight, int maxHeight) {
        this.block = block;
        this.maxVeinSize = maxVeinSize;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
    }

    public Block getBlock() {
        return block.get();
    }
    public int getMaxVeinSize() {
        return maxVeinSize;
    }
    public int getMinHeight() {
        return minHeight;
    }
    public int getMaxHeight() {
        return maxHeight;
    }
}