package com.Woshi68.TianjingFumie.item;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.item.Tiers.ModArmorMaterials;
import com.Woshi68.TianjingFumie.item.Tiers.ModItemTiers;
import com.Woshi68.TianjingFumie.item.armor.AdvancedHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.BasicHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.EvolvedHolyArmorItem;
import com.Woshi68.TianjingFumie.item.armor.PrimaryHolyArmorItem;
import com.Woshi68.TianjingFumie.item.tool.EvolvedHolySword;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.List;

@SuppressWarnings("removal")
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TianjingFumieMod.MOD_ID);
    // 材料
    public static final RegistryObject<Item> HEAVEN_REALM_FRAGMENT =
            ITEMS.register("heaven_realm_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HEAVEN_REALM_CORE_FRAGMENT =
            ITEMS.register("heaven_realm_core_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HEAVEN_REALM_CORE =
            ITEMS.register("heaven_realm_core", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COMPRESSED_HEAVEN_FRAGMENT =
            ITEMS.register("compressed_heaven_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COMPRESSED_GOLD_INGOT =
            ITEMS.register("compressed_gold_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GOLD_PLATE =
            ITEMS.register("gold_plate", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> POLLUTANT =
            ITEMS.register("pollutant", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEVOURER_REMAINS =
            ITEMS.register("devourer_remains", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEVOURER_ESSENCE =
            ITEMS.register("devourer_essence", () -> new Item(new Item.Properties().stacksTo(16)));
    // 刷怪蛋
    public static final RegistryObject<ForgeSpawnEggItem> POLLUTER_SPAWN_EGG =
            ITEMS.register("polluter_spawn_egg", () ->
                    new ForgeSpawnEggItem(ModEntities.POLLUTER, 0x594A32, 0x8FA64A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> PROTECTOR_SPAWN_EGG =
            ITEMS.register("protector_spawn_egg", () ->
                    new ForgeSpawnEggItem(ModEntities.PROTECTOR, 0x397F78, 0xD8C875, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> TURID_SPIRIT_SPAWN_EGG =
            ITEMS.register("turid_spirit_spawn_egg", () ->
                    new ForgeSpawnEggItem(ModEntities.TURID_SPIRIT, 0x55416F, 0xB4A6C8, new Item.Properties()));
    // 装备
    public static final RegistryObject<Item> HOLY_SWORD_UNEVOLVED =
            ITEMS.register("holy_sword_unevolved", () -> new SwordItem(ModItemTiers.HEAVEN_MATERIAL_NORMAL, 3, -2.4F, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_SWORD_EVOLVED =
            ITEMS.register("holy_sword_evolved", () -> new EvolvedHolySword(ModItemTiers.HEAVEN_MATERIAL, 4, -2.8F, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_AXE =
            ITEMS.register("holy_axe", () -> new AxeItem(ModItemTiers.HEAVEN_MATERIAL, 5, -3.1F, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_PICKAXE =
            ITEMS.register("holy_pickaxe", () -> new PickaxeItem(ModItemTiers.HEAVEN_MATERIAL, 1, -2.8F, new Item.Properties().defaultDurability(99999)) {
                @SuppressWarnings({"deprecation", "NullableProblems"})
                @Override
                @Deprecated
                public boolean isCorrectToolForDrops(BlockState state) {
                    return state.is(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get()) || super.isCorrectToolForDrops(state);
                }
            });
    public static final RegistryObject<Item> PRIMARY_HOLY_HELMET =
            ITEMS.register("primary_holy_helmet",()-> new PrimaryHolyArmorItem(ModArmorMaterials.PRIMARY_HOLY_ARMOR,Type.HELMET, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> PRIMARY_HOLY_CHESTPLATE =
            ITEMS.register("primary_holy_chestplate", () -> new PrimaryHolyArmorItem(ModArmorMaterials.PRIMARY_HOLY_ARMOR, Type.CHESTPLATE, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> PRIMARY_HOLY_LEGGINGS =
            ITEMS.register("primary_holy_leggings", () -> new PrimaryHolyArmorItem(ModArmorMaterials.PRIMARY_HOLY_ARMOR, Type.LEGGINGS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> PRIMARY_HOLY_BOOTS =
            ITEMS.register("primary_holy_boots", () -> new PrimaryHolyArmorItem(ModArmorMaterials.PRIMARY_HOLY_ARMOR, Type.BOOTS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> ADVANCED_HOLY_HELMET =
            ITEMS.register("advanced_holy_helmet",()-> new AdvancedHolyArmorItem(ModArmorMaterials.ADVANCED_HOLY_ARMOR,Type.HELMET, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> ADVANCED_HOLY_CHESTPLATE =
            ITEMS.register("advanced_holy_chestplate", () -> new AdvancedHolyArmorItem(ModArmorMaterials.ADVANCED_HOLY_ARMOR, Type.CHESTPLATE, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> ADVANCED_HOLY_LEGGINGS =
            ITEMS.register("advanced_holy_leggings", () -> new AdvancedHolyArmorItem(ModArmorMaterials.ADVANCED_HOLY_ARMOR, Type.LEGGINGS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> ADVANCED_HOLY_BOOTS =
            ITEMS.register("advanced_holy_boots", () -> new AdvancedHolyArmorItem(ModArmorMaterials.ADVANCED_HOLY_ARMOR, Type.BOOTS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> BASIC_HOLY_HELMET =
            ITEMS.register("basic_holy_helmet", () -> new BasicHolyArmorItem(ModArmorMaterials.BASIC_HOLY_ARMOR, Type.HELMET, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> BASIC_HOLY_CHESTPLATE =
            ITEMS.register("basic_holy_chestplate", () -> new BasicHolyArmorItem(ModArmorMaterials.BASIC_HOLY_ARMOR, Type.CHESTPLATE, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> BASIC_HOLY_LEGGINGS =
            ITEMS.register("basic_holy_leggings", () -> new BasicHolyArmorItem(ModArmorMaterials.BASIC_HOLY_ARMOR, Type.LEGGINGS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> BASIC_HOLY_BOOTS =
            ITEMS.register("basic_holy_boots", () -> new BasicHolyArmorItem(ModArmorMaterials.BASIC_HOLY_ARMOR, Type.BOOTS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_IMPERIAL_RED_AND_GOLD_HELMET =
            ITEMS.register("holy_imperial_red_and_gold_helmet", () -> new EvolvedHolyArmorItem(ModArmorMaterials.HOLY_ARMOR, Type.HELMET, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_IMPERIAL_GOLDEN_CHESTPLATE =
            ITEMS.register("holy_imperial_golden_chestplate", () -> new EvolvedHolyArmorItem(ModArmorMaterials.HOLY_ARMOR, Type.CHESTPLATE, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_DEMON_SUBDUING_LEGGINGS =
            ITEMS.register("holy_demon_subduing_leggings", () -> new EvolvedHolyArmorItem(ModArmorMaterials.HOLY_ARMOR, Type.LEGGINGS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS =
            ITEMS.register("holy_divine_sky_cloud_walking_boots", () -> new EvolvedHolyArmorItem(ModArmorMaterials.HOLY_ARMOR, Type.BOOTS, new Item.Properties().defaultDurability(99999)));
    public static final RegistryObject<Item> POLLUTION_DETECTOR =
            ITEMS.register("pollution_detector", () -> new PollutionDetectorItem(new Item.Properties().stacksTo(1)));

    // 食物
    public static final RegistryObject<Item> DRIED_MEAL =
            ITEMS.register("dried_meal", () -> new Item(new Item.Properties().food(ModFoods.DRIED_MEAL)));
    public static final RegistryObject<Item> SIMPLE_MEAL =
            ITEMS.register("simple_meal", () -> new Item(new Item.Properties().food(ModFoods.SIMPLE_MEAL)));
    public static final RegistryObject<Item> SACRED_FEAST =
            ITEMS.register("sacred_feast", () -> new SacredFeastItem(new Item.Properties().food(ModFoods.SACRED_FEAST)));
    public static final RegistryObject<Item> SMELTING_HONEY_CAKE =
            ITEMS.register("smelting_honey_cake", () -> new Item(new Item.Properties().food(ModFoods.SMELTING_HONEY_CAKE)));
    public static final RegistryObject<Item> DISTANT_ANCHOR_JELLY =
            ITEMS.register("distant_anchor_jelly", () -> new AnchorMealItem(new Item.Properties().food(ModFoods.DISTANT_ANCHOR_JELLY)));
    public static final RegistryObject<Item> ORE_SCOUT_STEAK =
            ITEMS.register("ore_scout_steak", () -> new Item(new Item.Properties().food(ModFoods.ORE_SCOUT_STEAK)));
    public static final RegistryObject<Item> ANCHOR_SCROLL =
            ITEMS.register("anchor_scroll", () -> new AnchorScrollItem(new Item.Properties().stacksTo(1)));
    // 其他
    public static final RegistryObject<Item> HEAVEN_UPGRADE_TEMPLATE =
            ITEMS.register("heaven_upgrade_smithing_template", () -> {
                String modId = TianjingFumieMod.MOD_ID;
                MutableComponent appliesTo = Component.translatable(Util.makeDescriptionId("item",
                        ResourceLocation.fromNamespaceAndPath(modId, "smithing_template.heaven_upgrade.applies_to")));
                MutableComponent ingredients = Component.translatable(Util.makeDescriptionId("item",
                        ResourceLocation.fromNamespaceAndPath(modId, "smithing_template.heaven_upgrade.ingredients")));
                MutableComponent itemDisplayName = Component.translatable(Util.makeDescriptionId("item",
                        ResourceLocation.fromNamespaceAndPath(modId, "heaven_upgrade_smithing_template")));
                MutableComponent baseDesc = Component.translatable(Util.makeDescriptionId("item",
                        ResourceLocation.fromNamespaceAndPath(modId, "smithing_template.heaven_upgrade.base_slot")));
                MutableComponent addDesc = Component.translatable(Util.makeDescriptionId("item",
                        ResourceLocation.fromNamespaceAndPath(modId, "smithing_template.heaven_upgrade.addition_slot")));
                List<ResourceLocation> emptyIcons = List.of();
                return new SmithingTemplateItem(appliesTo, ingredients, itemDisplayName,
                        baseDesc, addDesc, emptyIcons, emptyIcons);
            });

    public static final RegistryObject<Item> BONE_CORRODED_CRYSTAL =
            ITEMS.register("bone_corroded_crystal", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TAINTED_SCROLL =
            ITEMS.register("tainted_scroll", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MIRE_SEAL_FRAGMENT =
            ITEMS.register("mire_seal_fragment", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}