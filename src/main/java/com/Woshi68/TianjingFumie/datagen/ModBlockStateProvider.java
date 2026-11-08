package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.block.RiteVaultBlock;
import com.Woshi68.TianjingFumie.block.PriestRitualBlock;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.fml.common.Mod;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TianjingFumieMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.CLOUD.get(),cubeAll(ModBlocks.CLOUD.get()));
        simpleBlockWithItem(ModBlocks.CORRUPT_CLOUD_BLOCK.get(),cubeAll(ModBlocks.CORRUPT_CLOUD_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.HOLY_LEAVES.get(),cubeAll(ModBlocks.HOLY_LEAVES.get()));
        simpleBlockWithItem(ModBlocks.CORRUPT_HOLY_LEAVES.get(),cubeAll(ModBlocks.CORRUPT_HOLY_LEAVES.get()));
        simpleBlockWithItem(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get(),cubeAll(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get()));
        simpleBlockWithItem(ModBlocks.POLLUTION_CORE.get(),cubeAll(ModBlocks.POLLUTION_CORE.get()));
        simpleBlockWithItem(ModBlocks.CORRUPT_DIRT.get(),cubeAll(ModBlocks.CORRUPT_DIRT.get()));
        simpleBlock(ModBlocks.HOLY_SAPLING.get(),models().cross("holy_sapling",modLoc("block/holy_sapling")).renderType("cutout"));
        simpleBlock(ModBlocks.CORRUPT_HOLY_SAPLING.get(),models().cross("corrupt_holy_sapling",modLoc("block/corrupt_holy_sapling")).renderType("cutout"));
        simpleBlockWithItem(ModBlocks.HOLY_PLANKS.get(),cubeAll(ModBlocks.HOLY_PLANKS.get()));
        simpleBlockWithItem(ModBlocks.CORRUPT_HOLY_PLANKS.get(),cubeAll(ModBlocks.CORRUPT_HOLY_PLANKS.get()));
        var vault = models().cubeBottomTop("rite_vault", modLoc("block/rite_vault_side"),
                modLoc("block/rite_vault_bottom"), modLoc("block/rite_vault_top"));
        var usedVault = models().cubeBottomTop("rite_vault_used", modLoc("block/rite_vault_used_side"),
                modLoc("block/rite_vault_bottom"), modLoc("block/rite_vault_used_top"));
        getVariantBuilder(ModBlocks.RITE_VAULT.get())
                .partialState().with(RiteVaultBlock.USED, false).modelForState().modelFile(vault).addModel()
                .partialState().with(RiteVaultBlock.USED, true).modelForState().modelFile(usedVault).addModel();
        itemModels().withExistingParent("rite_vault", modLoc("block/rite_vault"));
        var priestRitual = models().cubeBottomTop("priest_ritual", modLoc("block/priest_ritual_side"),
                modLoc("block/priest_ritual_bottom"), modLoc("block/priest_ritual_top"));
        var priestRitualActive = models().cubeBottomTop("priest_ritual_active",
                modLoc("block/priest_ritual_active_side"), modLoc("block/priest_ritual_bottom"),
                modLoc("block/priest_ritual_active_top"));
        getVariantBuilder(ModBlocks.PRIEST_RITUAL.get())
                .partialState().with(PriestRitualBlock.ACTIVE, false).modelForState().modelFile(priestRitual).addModel()
                .partialState().with(PriestRitualBlock.ACTIVE, true).modelForState().modelFile(priestRitualActive).addModel();
        itemModels().withExistingParent("priest_ritual", modLoc("block/priest_ritual"));
    }
}
