package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;
import java.util.Set;
import java.util.stream.StreamSupport;

public class ModBlockLootTablesProvider extends BlockLootSubProvider {
    public ModBlockLootTablesProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get());
        dropSelf(ModBlocks.POLLUTION_CORE.get());
        dropSelf(ModBlocks.HEAVEN_ALTAR.get());
        dropSelf(ModBlocks.PORTAL_BASE_OFF.get());
        dropSelf(ModBlocks.RADIATION_POLLUTION_SOURCE.get());
        dropSelf(ModBlocks.HOLY_LOG.get());
        add(ModBlocks.HOLY_LEAVES.get(),
                createLeavesDrops(ModBlocks.HOLY_LEAVES.get(), ModBlocks.HOLY_SAPLING.get(),NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(ModBlocks.HOLY_PLANKS.get());
        dropSelf(ModBlocks.HOLY_SAPLING.get());
        dropSelf(ModBlocks.CORRUPT_HOLY_LOG.get());
        add(ModBlocks.CORRUPT_HOLY_LEAVES.get(),
                createLeavesDrops(ModBlocks.CORRUPT_HOLY_LEAVES.get(),ModBlocks.CORRUPT_HOLY_SAPLING.get(),NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(ModBlocks.CORRUPT_HOLY_PLANKS.get());
        dropSelf(ModBlocks.CORRUPT_HOLY_SAPLING.get());
        this.add(ModBlocks.CORRUPT_DIRT.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.POLLUTANT.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))
                                .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE, 1))
                        )
                )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks(){
        return StreamSupport.stream(ModBlocks.BLOCKS.getEntries().spliterator(), false)
                .map(RegistryObject::get)::iterator;
    }
}