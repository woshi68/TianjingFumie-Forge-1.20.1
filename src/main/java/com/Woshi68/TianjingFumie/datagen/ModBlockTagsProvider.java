package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, TianjingFumieMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "scan_ores")))
                .add(net.minecraft.world.level.block.Blocks.COAL_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_COAL_ORE)
                .add(net.minecraft.world.level.block.Blocks.IRON_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_IRON_ORE)
                .add(net.minecraft.world.level.block.Blocks.COPPER_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_COPPER_ORE)
                .add(net.minecraft.world.level.block.Blocks.GOLD_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_GOLD_ORE)
                .add(net.minecraft.world.level.block.Blocks.REDSTONE_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_REDSTONE_ORE)
                .add(net.minecraft.world.level.block.Blocks.LAPIS_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_LAPIS_ORE)
                .add(net.minecraft.world.level.block.Blocks.DIAMOND_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_DIAMOND_ORE)
                .add(net.minecraft.world.level.block.Blocks.EMERALD_ORE)
                .add(net.minecraft.world.level.block.Blocks.DEEPSLATE_EMERALD_ORE)
                .add(net.minecraft.world.level.block.Blocks.NETHER_GOLD_ORE)
                .add(net.minecraft.world.level.block.Blocks.NETHER_QUARTZ_ORE)
                .add(net.minecraft.world.level.block.Blocks.ANCIENT_DEBRIS)
                .add(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.PORTAL_BASE_OFF.get())
                .add(ModBlocks.RADIATION_POLLUTION_SOURCE.get())
                .add(ModBlocks.HEAVEN_ALTAR.get())
                .add(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get())
                .add(ModBlocks.POLLUTION_CORE.get());
        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.PORTAL_BASE_OFF.get())
                .add(ModBlocks.RADIATION_POLLUTION_SOURCE.get())
                .add(ModBlocks.HEAVEN_ALTAR.get())
                .add(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get())
                .add(ModBlocks.POLLUTION_CORE.get());
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.HOLY_LOG.get())
                .add(ModBlocks.HOLY_PLANKS.get())
                .add(ModBlocks.CORRUPT_HOLY_LOG.get())
                .add(ModBlocks.CORRUPT_HOLY_PLANKS.get());
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.CORRUPT_DIRT.get());
        tag(BlockTags.LOGS)
                .add(ModBlocks.HOLY_LOG.get())
                .add(ModBlocks.CORRUPT_HOLY_LOG.get());
        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.HOLY_LOG.get())
                .add(ModBlocks.CORRUPT_HOLY_LOG.get());
        tag(BlockTags.LEAVES)
                .add(ModBlocks.CORRUPT_HOLY_LEAVES.get())
                .add(ModBlocks.HOLY_LEAVES.get());
        tag(BlockTags.SAPLINGS)
                .add(ModBlocks.CORRUPT_HOLY_SAPLING.get())
                .add(ModBlocks.HOLY_SAPLING.get());
        tag(BlockTags.DIRT)
                .add(ModBlocks.CLOUD.get())
                .add(ModBlocks.CORRUPT_CLOUD_BLOCK.get())
                .add(ModBlocks.CORRUPT_DIRT.get());
    }
}
