package com.Woshi68.TianjingFumie.datagen;
import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.enchantment.ModEnchants;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, TianjingFumieMod.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // 装备
        add(ModItems.PRIMARY_HOLY_HELMET.get(), "Primary Holy Helmet");
        add(ModItems.PRIMARY_HOLY_CHESTPLATE.get(), "Primary Holy Chestplate");
        add(ModItems.PRIMARY_HOLY_LEGGINGS.get(), "Primary Holy Leggings");
        add(ModItems.PRIMARY_HOLY_BOOTS.get(), "Primary Holy Boots");
        add(ModItems.ADVANCED_HOLY_HELMET.get(), "Advanced Holy Helmet");
        add(ModItems.ADVANCED_HOLY_CHESTPLATE.get(), "Advanced Holy Chestplate");
        add(ModItems.ADVANCED_HOLY_LEGGINGS.get(), "Advanced Holy Leggings");
        add(ModItems.ADVANCED_HOLY_BOOTS.get(), "Advanced Holy Boots");
        add(ModItems.BASIC_HOLY_BOOTS.get(), "Basic Holy Boots");
        add(ModItems.BASIC_HOLY_CHESTPLATE.get(), "Basic Holy Chestplate");
        add(ModItems.BASIC_HOLY_HELMET.get(), "Basic Holy Helmet");
        add(ModItems.BASIC_HOLY_LEGGINGS.get(), "Basic Holy Leggings");
        add(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get(), "Holy Imperial Red and Gold Helmet");
        add(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get(), "Holy Imperial Golden Chestplate");
        add(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get(), "Holy Divine Sky Cloud Walking Boots");
        add(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get(), "Holy Demon Subduing Leggings");
        add(ModItems.COMPRESSED_GOLD_INGOT.get(), "Compressed Gold Ingot");
        add(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get(), "Compressed Heaven Fragment");
        add(ModItems.DRIED_MEAL.get(), "Dried Meal");
        add(ModItems.SIMPLE_MEAL.get(), "Simple Meal");
        add(ModItems.SACRED_FEAST.get(), "Sacred Feast");
        add(ModItems.SMELTING_HONEY_CAKE.get(), "Smelting Honey Cake");
        add(ModItems.DISTANT_ANCHOR_JELLY.get(), "Distant Anchor Jelly");
        add(ModItems.ORE_SCOUT_STEAK.get(), "Ore Scout Steak");
        add(ModItems.ANCHOR_SCROLL.get(), "Anchor Scroll");
        add("effect.tianjingfumie_mod.ore_survey", "Ore Survey");
        add("message.tianjingfumie.anchor_recorded", "§6Anchor recorded");
        add("message.tianjingfumie.anchor_missing", "§cCrouch and use the scroll to record an anchor first");
        add("message.tianjingfumie.anchor_interrupted", "§cTeleport channel interrupted");
        add("message.tianjingfumie.anchor_arrived", "§aArrived at anchor");
        add(ModItems.GOLD_PLATE.get(), "Gold Plate");
        add(ModItems.HEAVEN_REALM_CORE.get(), "Heaven Realm Core");
        add(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get(), "Heaven Realm Core Fragment");
        add(ModItems.HEAVEN_REALM_FRAGMENT.get(), "Heaven Realm Fragment");
        add("item.tianjingfumie_mod.heaven_upgrade_smithing_template", "Heaven Upgrade Smithing Template");
        add(ModItems.BONE_CORRODED_CRYSTAL.get(), "Bone-Corroded Crystal");
        add(ModItems.TAINTED_SCROLL.get(), "Tainted Blood Scroll");
        add(ModItems.MIRE_SEAL_FRAGMENT.get(), "Mire Seal Fragment");
        add(ModItems.HOLY_AXE.get(), "Holy Axe");
        add(ModItems.HOLY_PICKAXE.get(), "Holy Pickaxe");
        add(ModItems.HOLY_SWORD_EVOLVED.get(), "Holy Sword (Evolved)");
        add(ModItems.HOLY_SWORD_UNEVOLVED.get(), "Holy Sword (Unevolved)");
        add(ModItems.POLLUTANT.get(), "Pollutant");
        add(ModItems.POLLUTION_DETECTOR.get(), "Pollution Detector");
        add(ModItems.DEVOURER_REMAINS.get(), "Devourer Remains");
        add(ModItems.DEVOURER_ESSENCE.get(),"Devourer Essence");
        add(ModItems.POLLUTER_SPAWN_EGG.get(), "Polluter Spawn Egg");
        add(ModItems.PROTECTOR_SPAWN_EGG.get(), "Protector Spawn Egg");
        add(ModItems.TURID_SPIRIT_SPAWN_EGG.get(), "Turid Spirit Spawn Egg");

        // 方块
        add(ModBlocks.CLOUD.get(), "Cloud");
        add(ModBlocks.CORRUPT_CLOUD_BLOCK.get(), "Corrupt Cloud Block");
        add(ModBlocks.HOLY_LOG.get(), "Holy Log");
        add(ModBlocks.HOLY_LEAVES.get(), "Holy Leaves");
        add(ModBlocks.HOLY_PLANKS.get(), "Holy Planks");
        add(ModBlocks.HOLY_SAPLING.get(), "Holy Sapling");
        add(ModBlocks.CORRUPT_HOLY_LOG.get(), "Corrupt Holy Log");
        add(ModBlocks.CORRUPT_HOLY_LEAVES.get(), "Corrupt Holy Leaves");
        add(ModBlocks.CORRUPT_HOLY_PLANKS.get(), "Corrupt Holy Planks");
        add(ModBlocks.CORRUPT_HOLY_SAPLING.get(), "Corrupt Holy Sapling");
        add(ModBlocks.HEAVEN_ALTAR.get(), "Heaven Altar");
        add(ModBlocks.HEAVEN_PORTAL.get(), "Heaven Portal");
        add("block.tianjingfumie_mod.portal_base", "Heaven Portal Base");
        add(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get(), "Corrupt Heaven Realm Fragment Ore");
        add(ModBlocks.POLLUTION_CORE.get(), "Pollution Core");
        add(ModBlocks.PORTAL_BASE_OFF.get(), "Portal Base Off");
        add(ModBlocks.RADIATION_POLLUTION_SOURCE.get(), "Radiation Pollution Source");
        add("item.tianjingfumie_mod.rite_vault", "Rite Vault");
        add("hint.tianjingfumie.need_heaven_realm_core", "§6Hold a Heaven Realm Core to open the High Priest's Rite Vault");
        add(ModBlocks.RITE_VAULT.get(), "Rite Vault");
        add(ModBlocks.PRIEST_RITUAL.get(), "Summoning Altar");
        add("hint.tianjingfumie.priest_ritual_in_progress", "§6The ritual is in progress, or the High Priest has already been summoned");
        add("hint.tianjingfumie.priest_ritual_locked", "§cBreak the Second Seal before beginning the High Priest's summoning ritual");
        add("hint.tianjingfumie.priest_ritual_need_item", "§6Offering still needed: %s");
        add("hint.tianjingfumie.priest_ritual_started", "§5The offerings are complete. The summoning ritual begins!");
        add("hint.tianjingfumie.priest_ritual_duplicate", "§6This offering has already been placed");
        add("hint.tianjingfumie.priest_ritual_boss_alive", "§6A High Priest is already nearby and cannot be summoned again");
        add("hint.tianjingfumie.priest_ritual_progress", "Offerings placed: %1$s/%2$s");
        add(ModBlocks.PORTAL_BASE_ON.get(), "Portal Base On");
        add(ModBlocks.CORRUPT_DIRT.get(), "Corrupt Dirt");
        add("block.tianjingfumie.rite_vault.used","Spent Rite Vault");

        // 附魔、效果、实体
        add(ModEnchants.HEAVEN_ATTACK.get(), "Heavenly Onslaught");
        add(ModEnchants.HEAVEN_PROTECTION.get(), "Heaven Protection");
        add(ModEffects.CORROSION.get(), "Corrosion");
        add(ModEffects.FLESH_ARMOR_HP.get(),"Fallen into evil");
        add(ModEffects.SILENCE_DEATH.get(), "Oblivion");
        add(ModEntities.DEVOURER_BOSS.get(), "Devourer");
        add(ModEntities.CORRUPT_PRIEST.get(), "Corrupt Priest");
        add(ModEntities.HEAVEN_MESSENGER.get(), "Heaven Messenger");
        add(ModEntities.EVIL_GOD.get(), "Evil God");
        add(ModEntities.POLLUTER.get(), "Polluter");
        add(ModEntities.PROTECTOR.get(), "Protector");
        add(ModEntities.TURID_SPIRIT.get(), "Turid Spirit");
        add(ModEntities.THIEF.get(), "Thief");
        add(ModEntities.PHANTOM_TWIST.get(), "Phantom Twist");
        add(ModEntities.BERSERKER.get(), "Berserker");
        add(ModEntities.MING.get(), "Ming");
        add(ModEnchants.FLESH_ARMOR.get(), "Mechanical Frailty");
        add(ModEnchants.FLESH_WEAPON.get(), "Flesh Ascension");

        // 创造物品栏
        add("itemGroup.tianjingfumie_tool_and_material", "TianjinFumie Tool and Material");
        add("itemGroup.tianjingfumie_combat", "TianjingFumie Combat");
        add("itemGroup.tianjingfumie_environment", "TianjingFumie Environment");
        add("itemGroup.tianjingfumie_foods", "TianjingFumie Foods");

        add("tooltip.tianjingfumie_mod.critical_lifesteal", "✦Critical Lifesteal✦");
        add("tooltip.tianjingfumie_mod.sacred_feast", "Pure heavenly energy that removes harmful effects and grants regeneration, absorption and resistance when eaten");
        add("enchantment.tianjingfumie_mod.heaven_attack.desc", "Exclusive to Evolved Holy Sword, greatly boosts melee damage, max level 10");
        add("tooltip.tianjingfumie_mod.portal_base.1", "Place on level ground with three clear blocks above");
        add("tooltip.tianjingfumie_mod.portal_base.2", "After breaking every seal, use the base while holding a Heaven Realm Core to create the portal passage");
        //锻造台
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.applies_to", "Basic Holy Armor");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.ingredients", "Heaven Realm Core");
        add("upgrade.tianjingfumie_mod.heaven_upgrade", "Heaven Sublimate");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.base_slot", "put in basic holy armor");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.addition_slot", "put in heaven realm core");

        //祭坛
        add("tooltip.tianjingfumie_mod.altar_cooling", "The altar is cooling down!");
        add("tooltip.tianjingfumie_mod.all_seal_unlock", "All your seals have been lifted!");
        add("tooltip.tianjingfumie_mod.ritual_wrong_item", "The pattern is correct. Hold this ritual's required offering and use the altar again");
        add("tooltip.tianjingfumie_mod.ritual_layer1_tip", "Place 4 gold blocks on the yellow markers to perform the First Seal ritual");
        add("tooltip.tianjingfumie_mod.ritual_layer2_tip", "Place 6 gold blocks on the yellow markers to perform the Second Seal ritual");
        add("tooltip.tianjingfumie_mod.ritual_layer3_tip", "Place 8 gold blocks on the yellow markers to perform the Third Seal ritual");
        add("tooltip.tianjingfumie_mod.need_kill_devourer", "Defeat the Devourer before attempting the Second Seal ritual");
        add("tooltip.tianjingfumie_mod.devourer_already_active", "The Devourer is already present and will not be summoned again");
        add("tooltip.tianjingfumie_mod.need_kill_priest", "Defeat the High Priest before attempting the Third Seal ritual");
        add("tooltip.tianjingfumie_mod.priest_summon_tip", "§6Second ritual complete, the High Priest stirs awake");


        //探测器
        add("tooltip.tianjingfumie_mod.pollution_null", "Failed to read pollution data of this dimension");
        add("tooltip.tianjingfumie_mod.pollution_clean", "Current Pollution: %d — Clean Air");
        add("tooltip.tianjingfumie_mod.pollution_light", "Current Pollution: %d — Slight Pollution");
        add("tooltip.tianjingfumie_mod.pollution_heavy", "Current Pollution: %d — Severe Pollution");
        add("tooltip.tianjingfumie_mod.pollution_disaster", "Current Pollution: %d — Disaster Level, all friendly entities take continuous damage!");
        add("death.attack.tianjingfumie_mod.pollution", "%s Eroded to death by deadly pollution");
        add("message.tianjingfumie.seal_not_enough", "You haven't broken enough seals to equip this armor.");
        add("tooltip.tianjingfumie_mod.pollution_detector", "Check out the pollution in OverTheWorld");

        //进度
        add("adv.tianjingfumie.root.title", "Heaven Ruin");
        add("adv.tianjingfumie.root.desc", "The remnant souls of the old gods awaken here.");
        add("adv.tianjingfumie.get_pollutant.title", "The Start of Corruption");
        add("adv.tianjingfumie.get_pollutant.desc", "Obtain your first Pollutant.");
        add("adv.tianjingfumie.craft_core.title", "Corruption Core");
        add("adv.tianjingfumie.craft_core.desc", "Craft a Corruption Core.");
        add("adv.tianjingfumie.make_source.title", "Radiation Pollution Source");
        add("adv.tianjingfumie.make_source.desc", "Construct a radiation emitter, handle with caution.");
        add("adv.tianjingfumie.primary_armor.title", "The First Holy Armor");
        add("adv.tianjingfumie.primary_armor.desc", "Collect the complete set of primary holy armor.");
        add("adv.tianjingfumie.advanced_armor.title", "Crimson Armor");
        add("adv.tianjingfumie.advanced_armor.desc", "Collect the complete set of crimson armor.");
        add("adv.tianjingfumie.get_fragment.title", "Heaven Shard");
        add("adv.tianjingfumie.get_fragment.desc", "Acquire a fragment of the heaven realm.");
        add("adv.tianjingfumie.base_armor.title", "Basic Holy Armor Set");
        add("adv.tianjingfumie.base_armor.desc", "Collect a full set of basic holy gear.");
        add("adv.tianjingfumie.sublime_armor.title", "Transcendent Form");
        add("adv.tianjingfumie.sublime_armor.desc", "Gather the full advanced armor set [Hidden]");
        add("adv.tianjingfumie.build_altar.title", "Ancient Altar");
        add("adv.tianjingfumie.build_altar.desc", "Place the Heaven Altar.");
        add("adv.tianjingfumie.forge_sword.title", "Birth of the Holy Sword");
        add("adv.tianjingfumie.forge_sword.desc", "Forge the unevolved holy sword.");
        add("adv.tianjingfumie.seal1.title", "First Seal Broken");
        add("adv.tianjingfumie.seal1.desc", "Shatter the first shackle.");
        add("adv.tianjingfumie.kill_devourer.title", "The Devourer Falls");
        add("adv.tianjingfumie.kill_devourer.desc", "Defeat the Devourer boss.");
        add("adv.tianjingfumie.seal2.title", "Second Seal Broken");
        add("adv.tianjingfumie.seal2.desc", "Break the second restraint.");
        add("adv.tianjingfumie.seal3.title", "Third Seal Broken");
        add("adv.tianjingfumie.seal3.desc", "Break the third restraint.");
        add("adv.tianjingfumie.kill_priest.title", "The Priest Falls");
        add("adv.tianjingfumie.kill_priest.desc", "Defeat the High Priest.");
        add("adv.tianjingfumie.kill_messenger.title", "Messenger Vanished");
        add("adv.tianjingfumie.kill_messenger.desc", "Defeat the descending messenger.");
        add("adv.tianjingfumie.enter_heaven.title", "Enter The Heaven Realm");
        add("adv.tianjingfumie.enter_heaven.desc", "Travel to the heaven dimension.");
        add("adv.tianjingfumie.kill_god.title", "End of the Evil God");
        add("adv.tianjingfumie.kill_god.desc", "Destroy the source of all corruption.");

        add("death.attack.tianjing_fumie_devour", "You were devoured completely");
        add("death.attack.tianjing_fumie_devour.player", "%1$s was devoured completely");
        add("effect.tianjingfumie_mod.creative_flight", "Creative Flight");
        add("effect.tianjingfumie_mod.refined_creative_flight", "Refined Creative Flight");
        add("item.minecraft.potion.effect.creative_flight", "Flight Potion");
        add("item.minecraft.potion.effect.long_creative_flight", "Refined Flight Potion");
        add("item.minecraft.splash_potion.effect.creative_flight", "Splash Crude Flight Potion");
        add("item.minecraft.splash_potion.effect.long_creative_flight", "Splash Refined Flight Potion");
        add("item.minecraft.lingering_potion.effect.creative_flight", "Lingering Crude Flight Potion");
        add("item.minecraft.lingering_potion.effect.long_creative_flight", "Lingering Refined Flight Potion");

        //剧情
        add("story.tianjingfumie.seal_1", "§5The First Seal shatters. A distant growl heralds the Devourer...");
        add("story.tianjingfumie.seal_2", "§5The Second Seal breaks. Corrupt whispers gather into the High Priest's call...");
        add("story.tianjingfumie.seal_3", "§5The final seal is broken. The old god stirs, and its messenger descends...");
    }
}