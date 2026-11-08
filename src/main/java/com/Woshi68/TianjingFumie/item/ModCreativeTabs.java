package com.Woshi68.TianjingFumie.item;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.datagen.ModBlockLootTablesProvider;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TIANJINGFUMIE_TOOL_AND_MATERIAL =
            CREATIVE_MODE_TABS.register("tianjingfumie_tool_and_material",()->CreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.HOLY_AXE.get()))
                    .title(Component.translatable("itemGroup.tianjingfumie_tool_and_material"))
                    .displayItems(((pParameters, pOutput) -> {
                        pOutput.accept(new ItemStack(ModItems.HEAVEN_REALM_CORE.get()));
                        pOutput.accept(new ItemStack(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get()));
                        pOutput.accept(new ItemStack(ModItems.HEAVEN_REALM_FRAGMENT.get()));
                        pOutput.accept(new ItemStack(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()));
                        pOutput.accept(new ItemStack(ModItems.COMPRESSED_GOLD_INGOT.get()));
                        pOutput.accept(new ItemStack(ModItems.HEAVEN_UPGRADE_TEMPLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.GOLD_PLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_AXE.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_PICKAXE.get()));
                        pOutput.accept(new ItemStack(ModItems.POLLUTANT.get()));
                        pOutput.accept(new ItemStack(ModItems.POLLUTION_DETECTOR.get()));
                        pOutput.accept(new ItemStack(ModItems.DEVOURER_REMAINS.get()));
                        pOutput.accept(new ItemStack(ModItems.DEVOURER_ESSENCE.get()));
                        pOutput.accept(new ItemStack(ModItems.MIRE_SEAL_FRAGMENT.get()));
                        pOutput.accept(new ItemStack(ModItems.BONE_CORRODED_CRYSTAL.get()));
                        pOutput.accept(new ItemStack(ModItems.TAINTED_SCROLL.get()));
                    })).build());

    public static final RegistryObject<CreativeModeTab> TIANJINGFUMIE_COMBAT =
            CREATIVE_MODE_TABS.register("tianjingfumie_combat",()->CreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get()))
                    .title(Component.translatable("itemGroup.tianjingfumie_combat"))
                    .displayItems(((pParameters, pOutput) -> {
                        pOutput.accept(new ItemStack(ModItems.PRIMARY_HOLY_HELMET.get()));
                        pOutput.accept(new ItemStack(ModItems.PRIMARY_HOLY_CHESTPLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.PRIMARY_HOLY_LEGGINGS.get()));
                        pOutput.accept(new ItemStack(ModItems.PRIMARY_HOLY_BOOTS.get()));
                        pOutput.accept(new ItemStack(ModItems.ADVANCED_HOLY_HELMET.get()));
                        pOutput.accept(new ItemStack(ModItems.ADVANCED_HOLY_CHESTPLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.ADVANCED_HOLY_LEGGINGS.get()));
                        pOutput.accept(new ItemStack(ModItems.ADVANCED_HOLY_BOOTS.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_SWORD_UNEVOLVED.get()));
                        pOutput.accept(new ItemStack(ModItems.POLLUTER_SPAWN_EGG.get()));
                        pOutput.accept(new ItemStack(ModItems.PROTECTOR_SPAWN_EGG.get()));
                        pOutput.accept(new ItemStack(ModItems.TURID_SPIRIT_SPAWN_EGG.get()));
                        pOutput.accept(new ItemStack(ModItems.BASIC_HOLY_HELMET.get()));
                        pOutput.accept(new ItemStack(ModItems.BASIC_HOLY_CHESTPLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.BASIC_HOLY_LEGGINGS.get()));
                        pOutput.accept(new ItemStack(ModItems.BASIC_HOLY_BOOTS.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_SWORD_EVOLVED.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get()));
                        pOutput.accept(new ItemStack(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get()));
                    })).withTabsBefore(TIANJINGFUMIE_TOOL_AND_MATERIAL.getKey())
                    .build());

    public static final RegistryObject<CreativeModeTab> TIANJINGFUMIE_ENVIRONMENT =
            CREATIVE_MODE_TABS.register("tianjingfumie_environment",()->CreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.HEAVEN_REALM_CORE.get()))
                    .title(Component.translatable("itemGroup.tianjingfumie_environment"))
                    .displayItems(((pParameters, pOutput) -> {
                        pOutput.accept(new ItemStack(ModBlocks.CLOUD.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_CLOUD_BLOCK.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HOLY_LEAVES.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HOLY_LOG.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HOLY_PLANKS.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HOLY_SAPLING.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_HOLY_LEAVES.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_HOLY_LOG.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_HOLY_PLANKS.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_HOLY_SAPLING.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get()));
                        pOutput.accept(new ItemStack(ModBlocks.PORTAL_BASE_OFF.get()));
                        pOutput.accept(new ItemStack(ModBlocks.PORTAL_BASE_ON.get()));
                        pOutput.accept(new ItemStack(ModBlocks.HEAVEN_ALTAR.get()));
                        pOutput.accept(new ItemStack(ModBlocks.RADIATION_POLLUTION_SOURCE.get()));
                        pOutput.accept(new ItemStack(ModBlocks.POLLUTION_CORE.get()));
                        pOutput.accept(new ItemStack(ModBlocks.CORRUPT_DIRT.get()));
                        pOutput.accept(new ItemStack(ModBlocks.RITE_VAULT.get()));
                        pOutput.accept(new ItemStack(ModBlocks.PRIEST_RITUAL.get()));
                    })).build());

    public static final RegistryObject<CreativeModeTab> TIANJINGFUMIE_FOODS =
            CREATIVE_MODE_TABS.register("tianjingfumie_foods",()->CreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.SACRED_FEAST.get()))
                    .title(Component.translatable("itemGroup.tianjingfumie_foods"))
                    .displayItems(((pParameters, pOutput) -> {
                        pOutput.accept(new ItemStack(ModItems.DRIED_MEAL.get()));
                        pOutput.accept(new ItemStack(ModItems.SIMPLE_MEAL.get()));
                        pOutput.accept(new ItemStack(ModItems.SACRED_FEAST.get()));
                        pOutput.accept(new ItemStack(ModItems.SMELTING_HONEY_CAKE.get()));
                        pOutput.accept(new ItemStack(ModItems.DISTANT_ANCHOR_JELLY.get()));
                        pOutput.accept(new ItemStack(ModItems.ORE_SCOUT_STEAK.get()));
                        pOutput.accept(new ItemStack(ModItems.ANCHOR_SCROLL.get()));
                    })).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}