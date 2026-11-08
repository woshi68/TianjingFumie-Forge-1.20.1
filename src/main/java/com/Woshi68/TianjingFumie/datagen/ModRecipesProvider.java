package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipesProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipesProvider(PackOutput pOutput) {
        super(pOutput);
    }


    public static final List<ItemLike> HEAVEN_REALM_FRAGMENTS = List.of(ModItems.HEAVEN_REALM_FRAGMENT.get(), ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get());

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> pWriter) {

        //熔炉
        oreSmelting(pWriter,HEAVEN_REALM_FRAGMENTS, RecipeCategory.MISC,ModItems.HEAVEN_REALM_FRAGMENT.get(),1F,200,"heaven_realm_fragment");

        //高炉
        oreBlasting(pWriter,HEAVEN_REALM_FRAGMENTS, RecipeCategory.MISC,ModItems.HEAVEN_REALM_FRAGMENT.get(),1F,100,"heaven_realm_fragment");

        //锻造
        HeavenUpSmithing(pWriter,ModItems.BASIC_HOLY_BOOTS.get(), ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get());
        HeavenUpSmithing(pWriter,ModItems.BASIC_HOLY_LEGGINGS.get(),ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get());
        HeavenUpSmithing(pWriter,ModItems.BASIC_HOLY_CHESTPLATE.get(),ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get());
        HeavenUpSmithing(pWriter,ModItems.BASIC_HOLY_HELMET.get(),ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get());
        HeavenUpSmithing(pWriter,ModItems.HOLY_SWORD_UNEVOLVED.get(),ModItems.HOLY_SWORD_EVOLVED.get());
        HeavenUpSmithing(pWriter,Items.NETHERITE_AXE,ModItems.HOLY_AXE.get());
        HeavenUpSmithing(pWriter,Items.NETHERITE_PICKAXE,ModItems.HOLY_PICKAXE.get());

        //有序
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.HEAVEN_REALM_CORE.get())
                .pattern("HH")
                .pattern("HH")
                .define('H', ModItems.HEAVEN_REALM_CORE_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_CORE.get()),has(ModItems.HEAVEN_REALM_CORE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD,ModItems.SACRED_FEAST.get())
                .pattern("WWW")
                .pattern("CGC")
                .pattern("WWW")
                .define('W',Items.WHEAT).define('C',ModItems.COMPRESSED_GOLD_INGOT.get()).define('G',Items.GOLDEN_APPLE)
                .unlockedBy(getHasName(Items.GOLDEN_APPLE),has(Items.GOLDEN_APPLE))
                .unlockedBy(getHasName(Items.WHEAT),has(Items.WHEAT))
                .unlockedBy(getHasName(ModItems.COMPRESSED_GOLD_INGOT.get()),has(ModItems.COMPRESSED_GOLD_INGOT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD,ModItems.SIMPLE_MEAL.get())
                .pattern("PA")
                .pattern("AP")
                .define('P',Items.BAKED_POTATO).define('A',Items.APPLE)
                .unlockedBy(getHasName(Items.APPLE),has(Items.APPLE))
                .unlockedBy(getHasName(Items.BAKED_POTATO),has(Items.BAKED_POTATO))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.BASIC_HOLY_BOOTS.get())
                .pattern("HAH")
                .pattern("G G")
                .define('H',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('G',ModItems.GOLD_PLATE.get()).define('A',ModItems.ADVANCED_HOLY_BOOTS.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.GOLD_PLATE.get()),has(ModItems.GOLD_PLATE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.BASIC_HOLY_LEGGINGS.get())
                .pattern("GgG")
                .pattern("H H")
                .pattern("H H")
                .define('H',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('g',ModItems.ADVANCED_HOLY_LEGGINGS.get()).define('G',ModItems.GOLD_PLATE.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.ADVANCED_HOLY_LEGGINGS.get()),has(ModItems.ADVANCED_HOLY_LEGGINGS.get()))
                .unlockedBy(getHasName(ModItems.GOLD_PLATE.get()),has(ModItems.GOLD_PLATE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.BASIC_HOLY_CHESTPLATE.get())
                .pattern("C C")
                .pattern("ADA")
                .pattern("ABA")
                .define('A',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('B',ModItems.GOLD_PLATE.get()).define('C',ModItems.COMPRESSED_GOLD_INGOT.get()).define('D',ModItems.ADVANCED_HOLY_CHESTPLATE.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_GOLD_INGOT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.GOLD_PLATE.get()),has(ModItems.GOLD_PLATE.get()))
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.BASIC_HOLY_HELMET.get())
                .pattern("GBG")
                .pattern("A A")
                .define('A',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('B',ModItems.ADVANCED_HOLY_HELMET.get()).define('G',ModItems.COMPRESSED_GOLD_INGOT.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_GOLD_INGOT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.ADVANCED_HOLY_HELMET.get()),has(ModItems.ADVANCED_HOLY_HELMET.get()))
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.COMPRESSED_GOLD_INGOT.get())
                .pattern("GG")
                .pattern("GG")
                .define('G',Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT),has(Items.GOLD_INGOT))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .pattern("AA")
                .pattern("AA")
                .define('A',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.GOLD_PLATE.get())
                .pattern("GG")
                .define('G',Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT),has(Items.GOLD_INGOT))
                .unlockedBy(getHasName(ModItems.GOLD_PLATE.get()),has(ModItems.GOLD_PLATE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModBlocks.HEAVEN_ALTAR.get())
                .pattern("EAB")
                .pattern("DCD")
                .pattern("BAE")
                .define('A', Blocks.GOLD_BLOCK).define('B', Blocks.DIAMOND_BLOCK).define('C', ModItems.HEAVEN_REALM_CORE.get()).define('D',Blocks.EMERALD_BLOCK).define('E',Blocks.REDSTONE_BLOCK)
                .unlockedBy(getHasName(Blocks.IRON_BLOCK),has(Blocks.IRON_BLOCK))
                .unlockedBy(getHasName(Blocks.DIAMOND_BLOCK),has(Blocks.DIAMOND_BLOCK))
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_CORE.get()),has(ModItems.HEAVEN_REALM_CORE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.HEAVEN_REALM_CORE_FRAGMENT.get())
                .pattern("AA")
                .pattern("AA")
                .define('A', ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.HOLY_SWORD_UNEVOLVED.get())
                .pattern("A")
                .pattern("B")
                .pattern("#")
                .define('A', ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('B',ModItems.COMPRESSED_GOLD_INGOT.get()).define('#',Items.NETHERITE_SWORD)
                .unlockedBy(getHasName(ModItems.COMPRESSED_GOLD_INGOT.get()),has(ModItems.COMPRESSED_GOLD_INGOT.get()))
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModBlocks.POLLUTION_CORE.get())
                .pattern(" A ")
                .pattern("ABA")
                .pattern(" A ")
                .define('A', ModItems.POLLUTANT.get())
                .define('B', Items.WATER_BUCKET)
                .unlockedBy(getHasName(ModItems.POLLUTANT.get()),has(ModItems.POLLUTANT.get()))
                .unlockedBy(getHasName(Items.WATER_BUCKET),has(Items.WATER_BUCKET))
                .save(pWriter);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModBlocks.PORTAL_BASE_OFF.get())
                .pattern("ABA")
                .pattern("BCB")
                .pattern("ABA")
                .define('A', ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()).define('B', ModItems.GOLD_PLATE.get()).define('C', Items.NETHER_STAR)
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .unlockedBy(getHasName(ModItems.GOLD_PLATE.get()),has(ModItems.GOLD_PLATE.get()))
                .unlockedBy(getHasName(Items.NETHER_STAR),has(Items.NETHER_STAR))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModBlocks.RADIATION_POLLUTION_SOURCE.get())
                .pattern("GPG")
                .pattern("PSP")
                .pattern("GPG")
                .define('G', Blocks.GOLD_BLOCK).define('P', ModItems.POLLUTANT.get()).define('S', Items.DIAMOND_BLOCK)
                .unlockedBy(getHasName(Blocks.GOLD_BLOCK),has(Blocks.GOLD_BLOCK))
                .unlockedBy(getHasName(ModItems.POLLUTANT.get()),has(ModItems.POLLUTANT.get()))
                .unlockedBy(getHasName(Items.DIAMOND_BLOCK),has(Items.DIAMOND_BLOCK))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.POLLUTION_DETECTOR.get())
                .pattern("PPP")
                .pattern("PCP")
                .pattern("PPP")
                .define('C', Items.COMPASS)
                .define('P', ModItems.POLLUTANT.get())
                .unlockedBy(getHasName(ModItems.POLLUTANT.get()),has(ModItems.POLLUTANT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.POLLUTANT.get(), 2)
                .pattern("SR")
                .pattern("WN")
                .define('S', Items.SOUL_SAND)
                .define('R', Items.ROTTEN_FLESH)
                .define('W', Items.BONE_MEAL)
                .define('N', Items.NETHER_WART)
                .unlockedBy(getHasName(ModItems.POLLUTANT.get()),has(ModItems.POLLUTANT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.STICK,4)
                .pattern("S")
                .pattern("S")
                .define('S', ModBlocks.HOLY_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+":"+"stick_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.STICK,4)
                .pattern("S")
                .pattern("S")
                .define('S', ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+":"+"stick_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_PICKAXE)
                .pattern("WWW")
                .pattern(" S ")
                .pattern(" S ")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_pickaxe_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_PICKAXE)
                .pattern("WWW")
                .pattern(" S ")
                .pattern(" S ")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_pickaxe_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_AXE)
                .pattern("WW ")
                .pattern("WS ")
                .pattern(" S ")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_axe_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_AXE)
                .pattern("WW ")
                .pattern("WS ")
                .pattern(" S ")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_axe_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_SWORD)
                .pattern("W")
                .pattern("W")
                .pattern("S")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_sword_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_SWORD)
                .pattern("W")
                .pattern("W")
                .pattern("S")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_sword_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_HOE)
                .pattern("WW ")
                .pattern(" S ")
                .pattern(" S ")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_hoe_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_HOE)
                .pattern("WW ")
                .pattern(" S ")
                .pattern(" S ")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_hoe_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_SHOVEL)
                .pattern("W")
                .pattern("S")
                .pattern("S")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_shovel_holy");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.WOODEN_SHOVEL)
                .pattern("W")
                .pattern("S")
                .pattern("S")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .define('S',Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "wooden_shovel_corrupt");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.CRAFTING_TABLE)
                .pattern("WW")
                .pattern("WW")
                .define('W',ModBlocks.HOLY_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.HOLY_PLANKS.get()),has(ModBlocks.HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "holy_crafting_table");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,Items.CRAFTING_TABLE)
                .pattern("WW")
                .pattern("WW")
                .define('W',ModBlocks.CORRUPT_HOLY_PLANKS.get())
                .unlockedBy(getHasName(ModBlocks.CORRUPT_HOLY_PLANKS.get()),has(ModBlocks.CORRUPT_HOLY_PLANKS.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+ ":" + "corrupt_crafting_table");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.HEAVEN_UPGRADE_TEMPLATE.get())
                .pattern("121")
                .pattern("131")
                .pattern("454")
                .define('1',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .define('2',ModItems.HEAVEN_REALM_CORE.get())
                .define('3',Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
                .define('4',Blocks.GLOWSTONE)
                .define('5',Items.NETHER_STAR)
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_CORE.get()),has(ModItems.HEAVEN_REALM_CORE.get()))
                .save(pWriter, TianjingFumieMod.MOD_ID + ":heaven_upgrade_template_from_fragments");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC,ModItems.HEAVEN_UPGRADE_TEMPLATE.get(),2)
                .pattern("111")
                .pattern("121")
                .pattern("131")
                .define('1',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .define('2',ModItems.HEAVEN_UPGRADE_TEMPLATE.get())
                .define('3',Items.NETHER_STAR)
                .unlockedBy(getHasName(ModItems.HEAVEN_UPGRADE_TEMPLATE.get()),has(ModItems.HEAVEN_UPGRADE_TEMPLATE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.PRIMARY_HOLY_HELMET.get())
                .pattern("111")
                .pattern("1 1")
                .define('1',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.PRIMARY_HOLY_CHESTPLATE.get())
                .pattern("1 1")
                .pattern("111")
                .pattern("111")
                .define('1',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.PRIMARY_HOLY_LEGGINGS.get())
                .pattern("111")
                .pattern("1 1")
                .pattern("1 1")
                .define('1',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.PRIMARY_HOLY_BOOTS.get())
                .pattern("1 1")
                .pattern("1 1")
                .define('1',ModItems.HEAVEN_REALM_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.HEAVEN_REALM_FRAGMENT.get()),has(ModItems.HEAVEN_REALM_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.ADVANCED_HOLY_HELMET.get())
                .pattern("212")
                .pattern("2 2")
                .define('1',ModItems.PRIMARY_HOLY_HELMET.get())
                .define('2',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.ADVANCED_HOLY_CHESTPLATE.get())
                .pattern("2 2")
                .pattern("212")
                .pattern("222")
                .define('1',ModItems.PRIMARY_HOLY_CHESTPLATE.get())
                .define('2',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.ADVANCED_HOLY_LEGGINGS.get())
                .pattern("212")
                .pattern("2 2")
                .pattern("2 2")
                .define('1',ModItems.PRIMARY_HOLY_LEGGINGS.get())
                .define('2',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT,ModItems.ADVANCED_HOLY_BOOTS.get())
                .pattern("121")
                .pattern("1 1")
                .define('1',ModItems.COMPRESSED_HEAVEN_FRAGMENT.get())
                .define('2',ModItems.PRIMARY_HOLY_BOOTS.get())
                .unlockedBy(getHasName(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()),has(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get()))
                .save(pWriter);
        //无序
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.DRIED_MEAL.get())
                .requires(Items.BREAD,2)
                .unlockedBy(getHasName(Items.BREAD),has(Items.BREAD))
                .unlockedBy(getHasName(ModItems.DRIED_MEAL.get()),has(ModItems.DRIED_MEAL.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.SMELTING_HONEY_CAKE.get())
                .requires(Items.BLAZE_POWDER)
                .requires(Items.HONEY_BOTTLE)
                .requires(Items.BAKED_POTATO)
                .unlockedBy("has_honey_bottle", has(Items.HONEY_BOTTLE))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModItems.ORE_SCOUT_STEAK.get())
                .pattern("GIG")
                .pattern("ISI")
                .pattern("GIG")
                .define('G', Items.GOLD_INGOT)
                .define('I', Items.IRON_INGOT)
                .define('S', Items.COOKED_BEEF)
                .unlockedBy("has_cooked_beef", has(Items.COOKED_BEEF))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC,Items.GOLD_INGOT,4)
                .requires(ModItems.COMPRESSED_GOLD_INGOT.get())
                .unlockedBy(getHasName(Items.GOLD_INGOT),has(Items.GOLD_INGOT))
                .unlockedBy(getHasName(ModItems.COMPRESSED_GOLD_INGOT.get()),has(ModItems.COMPRESSED_GOLD_INGOT.get()))
                .save(pWriter,TianjingFumieMod.MOD_ID+":"+"gold_ingots");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CORRUPT_HOLY_PLANKS.get(),4)
                .requires(ModBlocks.CORRUPT_HOLY_LOG.get())
                .unlockedBy("has_corrupt_holy_log", has(ModBlocks.CORRUPT_HOLY_LOG.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HOLY_PLANKS.get(),4)
                .requires(ModBlocks.HOLY_LOG.get())
                .unlockedBy("has_holy_log", has(ModBlocks.HOLY_LOG.get()))
                .save(pWriter);



    }

    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer, TianjingFumieMod.MOD_ID+ ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }

    }

    protected static void HeavenUpSmithing(Consumer<FinishedRecipe> pFinishedRecipeConsumer, Item pIngredientItem, Item pResultItem) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.HEAVEN_UPGRADE_TEMPLATE.get()),
                        Ingredient.of(pIngredientItem),
                        Ingredient.of(ModItems.HEAVEN_REALM_CORE.get()),
                        RecipeCategory.MISC,
                        pResultItem
                )
                .unlocks("has_heaven_realm_core", has(ModItems.HEAVEN_REALM_CORE.get()))
                .save(pFinishedRecipeConsumer,
                        TianjingFumieMod.MOD_ID + ":" + getItemName(pResultItem) + "_" + getItemName(pIngredientItem));    }
}
