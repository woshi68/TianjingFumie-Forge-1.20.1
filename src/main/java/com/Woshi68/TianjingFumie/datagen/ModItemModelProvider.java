package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.mojang.blaze3d.pipeline.MainTarget;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TianjingFumieMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(ModItems.POLLUTER_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.PROTECTOR_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.TURID_SPIRIT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));

        basicItem(ModItems.PRIMARY_HOLY_HELMET.get());
        basicItem(ModItems.PRIMARY_HOLY_CHESTPLATE.get());
        basicItem(ModItems.PRIMARY_HOLY_HELMET.get());
        basicItem(ModItems.PRIMARY_HOLY_BOOTS.get());
        basicItem(ModItems.ADVANCED_HOLY_HELMET.get());
        basicItem(ModItems.ADVANCED_HOLY_CHESTPLATE.get());
        basicItem(ModItems.ADVANCED_HOLY_LEGGINGS.get());
        basicItem(ModItems.ADVANCED_HOLY_BOOTS.get());
        basicItem(ModItems.BASIC_HOLY_BOOTS.get());
        basicItem(ModItems.BASIC_HOLY_LEGGINGS.get());
        basicItem(ModItems.BASIC_HOLY_CHESTPLATE.get());
        basicItem(ModItems.BASIC_HOLY_HELMET.get());
        basicItem(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get());
        basicItem(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get());
        basicItem(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get());
        basicItem(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get());
        basicItem(ModItems.HEAVEN_REALM_CORE.get());
        basicItem(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get());
        basicItem(ModItems.COMPRESSED_GOLD_INGOT.get());
        basicItem(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get());
        basicItem(ModItems.GOLD_PLATE.get());
        basicItem(ModItems.HEAVEN_REALM_FRAGMENT.get());
        basicItem(ModItems.HEAVEN_UPGRADE_TEMPLATE.get());
        basicItem(ModItems.POLLUTANT.get());
        basicItem(ModItems.SACRED_FEAST.get());
        basicItem(ModItems.SIMPLE_MEAL.get());
        basicItem(ModItems.DRIED_MEAL.get());
        basicItem(ModItems.SMELTING_HONEY_CAKE.get());
        basicItem(ModItems.DISTANT_ANCHOR_JELLY.get());
        basicItem(ModItems.ORE_SCOUT_STEAK.get());
        basicItem(ModItems.ANCHOR_SCROLL.get());
        basicItem(ModItems.POLLUTION_DETECTOR.get());
        simpleBlockItem(ModBlocks.HOLY_SAPLING);
        simpleBlockItem(ModBlocks.CORRUPT_HOLY_SAPLING);
        basicItem(ModItems.DEVOURER_REMAINS.get());
        basicItem(ModItems.DEVOURER_ESSENCE.get());
    }

private ItemModelBuilder simpleBlockItem(RegistryObject<Block> block){
        return withExistingParent(block.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID,"block/"+ block.getId().getPath()));
    }

private ItemModelBuilder vanillaItem(RegistryObject<net.minecraft.world.item.Item> item, String texture) {
    return withExistingParent(item.getId().getPath(), mcLoc("item/generated"))
            .texture("layer0", mcLoc("item/" + texture));
}

}
