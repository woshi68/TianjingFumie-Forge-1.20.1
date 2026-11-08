package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.ImpossibleTrigger;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends ForgeAdvancementProvider {

    public ModAdvancementProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries,
                                  ExistingFileHelper existingFileHelper, List<AdvancementGenerator> pSubProviders) {
        super(pOutput, pRegistries, existingFileHelper, pSubProviders);
    }

    public static class AdvancementGen implements ForgeAdvancementProvider.AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<Advancement> writer,
                             ExistingFileHelper existingFileHelper) {
            String modId = TianjingFumieMod.MOD_ID;

            Advancement root = Advancement.Builder.advancement()
                    .display(
                            new ItemStack(ModItems.POLLUTANT.get()),
                            Component.translatable("adv.tianjingfumie.root.title"),
                            Component.translatable("adv.tianjingfumie.root.desc"),
                            ResourceLocation.fromNamespaceAndPath(
                                    "minecraft", "textures/gui/advancements/backgrounds/stone.png"),
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("get_pollutant", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.POLLUTANT.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "root"), existingFileHelper);

            Advancement getPollutant = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            new ItemStack(ModItems.POLLUTANT.get()),
                            Component.translatable("adv.tianjingfumie.get_pollutant.title"),
                            Component.translatable("adv.tianjingfumie.get_pollutant.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("poll", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.POLLUTANT.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "get_pollutant"), existingFileHelper);

            Advancement craftPollutionCore = Advancement.Builder.advancement()
                    .parent(getPollutant)
                    .display(
                            new ItemStack(ModBlocks.POLLUTION_CORE.get()),
                            Component.translatable("adv.tianjingfumie.craft_core.title"),
                            Component.translatable("adv.tianjingfumie.craft_core.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_core", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.POLLUTION_CORE.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "craft_pollution_core"), existingFileHelper);

            Advancement makeRadiationSource = Advancement.Builder.advancement()
                    .parent(craftPollutionCore)
                    .display(
                            new ItemStack(ModBlocks.RADIATION_POLLUTION_SOURCE.get()),
                            Component.translatable("adv.tianjingfumie.make_source.title"),
                            Component.translatable("adv.tianjingfumie.make_source.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_radiation", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.RADIATION_POLLUTION_SOURCE.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "make_radiation_source"), existingFileHelper);

            Advancement primaryArmor = Advancement.Builder.advancement()
                    .parent(makeRadiationSource)
                    .display(
                            new ItemStack(ModItems.PRIMARY_HOLY_HELMET.get()),
                            Component.translatable("adv.tianjingfumie.primary_armor.title"),
                            Component.translatable("adv.tianjingfumie.primary_armor.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_p_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PRIMARY_HOLY_HELMET.get()))
                    .addCriterion("has_p_chest", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PRIMARY_HOLY_CHESTPLATE.get()))
                    .addCriterion("has_p_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PRIMARY_HOLY_LEGGINGS.get()))
                    .addCriterion("has_p_boots", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PRIMARY_HOLY_BOOTS.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "craft_primary_armor"), existingFileHelper);

            Advancement advancedArmor = Advancement.Builder.advancement()
                    .parent(primaryArmor)
                    .display(
                            new ItemStack(ModItems.ADVANCED_HOLY_HELMET.get()),
                            Component.translatable("adv.tianjingfumie.advanced_armor.title"),
                            Component.translatable("adv.tianjingfumie.advanced_armor.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_a_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ADVANCED_HOLY_HELMET.get()))
                    .addCriterion("has_a_chest", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ADVANCED_HOLY_CHESTPLATE.get()))
                    .addCriterion("has_a_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ADVANCED_HOLY_LEGGINGS.get()))
                    .addCriterion("has_a_boots", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ADVANCED_HOLY_BOOTS.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "craft_advanced_armor"), existingFileHelper);


            Advancement baseArmor = Advancement.Builder.advancement()
                    .parent(advancedArmor)
                    .display(
                            new ItemStack(ModItems.BASIC_HOLY_HELMET.get()),
                            Component.translatable("adv.tianjingfumie.base_armor.title"),
                            Component.translatable("adv.tianjingfumie.base_armor.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BASIC_HOLY_HELMET.get()))
                    .addCriterion("has_chest", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BASIC_HOLY_CHESTPLATE.get()))
                    .addCriterion("has_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BASIC_HOLY_LEGGINGS.get()))
                    .addCriterion("has_boots", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BASIC_HOLY_BOOTS.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "craft_base_armor_set"), existingFileHelper);

            Advancement sublimeArmor  = Advancement.Builder.advancement()
                    .parent(baseArmor)
                    .display(
                            new ItemStack(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get()),
                            Component.translatable("adv.tianjingfumie.sublime_armor.title"),
                            Component.empty(),
                            null,
                            FrameType.CHALLENGE,
                            false,
                            false,
                            true
                    )
                    .addCriterion("s_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get()))
                    .addCriterion("s_chest", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get()))
                    .addCriterion("s_leg", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get()))
                    .addCriterion("s_boot", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "craft_sublime_armor"), existingFileHelper);

            Advancement buildAltar = Advancement.Builder.advancement()
                    .parent(makeRadiationSource)
                    .display(
                            new ItemStack(ModBlocks.HEAVEN_ALTAR.get()),
                            Component.translatable("adv.tianjingfumie.build_altar.title"),
                            Component.translatable("adv.tianjingfumie.build_altar.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("altar_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "build_altar"), existingFileHelper);

            Advancement forgeSword = Advancement.Builder.advancement()
                    .parent(buildAltar)
                    .display(
                            new ItemStack(ModItems.HOLY_SWORD_UNEVOLVED.get()),
                            Component.translatable("adv.tianjingfumie.forge_sword.title"),
                            Component.translatable("adv.tianjingfumie.forge_sword.desc"),
                            null,
                            FrameType.TASK,
                            true,
                            true,
                            false
                    )
                    .addCriterion("has_holy_sword", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HOLY_SWORD_UNEVOLVED.get()))
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "forge_holy_sword_unevolved"), existingFileHelper);

            Advancement seal1 = Advancement.Builder.advancement()
                    .parent(forgeSword)
                    .display(
                            new ItemStack(Items.DIAMOND_BLOCK),
                            Component.translatable("adv.tianjingfumie.seal1.title"),
                            Component.translatable("adv.tianjingfumie.seal1.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("seal1_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "seal_1"), existingFileHelper);

            Advancement killDevourer = Advancement.Builder.advancement()
                    .parent(seal1)
                    .display(
                            new ItemStack(ModItems.HOLY_SWORD_EVOLVED.get()),
                            Component.translatable("adv.tianjingfumie.kill_devourer.title"),
                            Component.translatable("adv.tianjingfumie.kill_devourer.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("kill_dev", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "kill_devourer"), existingFileHelper);

            Advancement seal2 = Advancement.Builder.advancement()
                    .parent(killDevourer)
                    .display(
                            new ItemStack(Items.NETHER_STAR),
                            Component.translatable("adv.tianjingfumie.seal2.title"),
                            Component.translatable("adv.tianjingfumie.seal2.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("seal2_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "seal_2"), existingFileHelper);

            Advancement killPriest = Advancement.Builder.advancement()
                    .parent(seal2)
                    .display(
                            new ItemStack(ModItems.HOLY_SWORD_UNEVOLVED.get()),
                            Component.translatable("adv.tianjingfumie.kill_priest.title"),
                            Component.translatable("adv.tianjingfumie.kill_priest.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("kill_priest_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "kill_priest"), existingFileHelper);

            Advancement seal3 = Advancement.Builder.advancement()
                    .parent(killPriest)
                    .display(
                            new ItemStack(Items.DRAGON_EGG),
                            Component.translatable("adv.tianjingfumie.seal3.title"),
                            Component.translatable("adv.tianjingfumie.seal3.desc"),
                            null,
                            FrameType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .addCriterion("seal3_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "seal_3"), existingFileHelper);

            Advancement killMessenger = Advancement.Builder.advancement()
                    .parent(seal3)
                    .display(
                            new ItemStack(ModBlocks.CORRUPT_HOLY_SAPLING.get()),
                            Component.translatable("adv.tianjingfumie.kill_messenger.title"),
                            Component.translatable("adv.tianjingfumie.kill_messenger.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("kill_messenger_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "kill_messenger"), existingFileHelper);

            Advancement enterHeaven = Advancement.Builder.advancement()
                    .parent(killMessenger)
                    .display(
                            new ItemStack(ModBlocks.PORTAL_BASE_ON.get()),
                            Component.translatable("adv.tianjingfumie.enter_heaven.title"),
                            Component.translatable("adv.tianjingfumie.enter_heaven.desc"),
                            null,
                            FrameType.GOAL,
                            true,
                            true,
                            false
                    )
                    .addCriterion("enter_heaven_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "enter_heaven"), existingFileHelper);

            Advancement killGod = Advancement.Builder.advancement()
                    .parent(enterHeaven)
                    .display(
                            new ItemStack(Items.COMMAND_BLOCK),
                            Component.translatable("adv.tianjingfumie.kill_god.title"),
                            Component.translatable("adv.tianjingfumie.kill_god.desc"),
                            null,
                            FrameType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .addCriterion("kill_god_trigger", new ImpossibleTrigger.TriggerInstance())
                    .save(writer, ResourceLocation.fromNamespaceAndPath(modId, "kill_evil_god"), existingFileHelper);
        }
    }
}