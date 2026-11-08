package com.Woshi68.TianjingFumie.datagen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.enchantment.ModEnchants;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, TianjingFumieMod.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {

        // 装备
        add(ModItems.PRIMARY_HOLY_HELMET.get(), "凝素之戴");
        add(ModItems.PRIMARY_HOLY_CHESTPLATE.get(), "融纹战铠");
        add(ModItems.PRIMARY_HOLY_LEGGINGS.get(), "衍晶护胫");
        add(ModItems.PRIMARY_HOLY_BOOTS.get(), "流砾行靴");

        add(ModItems.ADVANCED_HOLY_HELMET.get(), "绯痕之冠");
        add(ModItems.ADVANCED_HOLY_CHESTPLATE.get(), "赤漫战铠");
        add(ModItems.ADVANCED_HOLY_LEGGINGS.get(), "血纹护胫");
        add(ModItems.ADVANCED_HOLY_BOOTS.get(), "殷染行履");

        add(ModItems.BASIC_HOLY_BOOTS.get(), "污浊圣靴");
        add(ModItems.BASIC_HOLY_CHESTPLATE.get(), "污浊圣铠");
        add(ModItems.BASIC_HOLY_HELMET.get(), "污浊顶戴");
        add(ModItems.BASIC_HOLY_LEGGINGS.get(), "污浊护腿");

        add(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get(), "敕御红金冠");
        add(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get(), "庇体黄金甲");
        add(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get(), "伏魔降妖腿");
        add(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get(), "金焱步云履");

        add(ModItems.COMPRESSED_GOLD_INGOT.get(), "压缩金锭");
        add(ModItems.COMPRESSED_HEAVEN_FRAGMENT.get(), "压缩天境碎片");
        add(ModItems.DRIED_MEAL.get(), "干粮");
        add(ModItems.SIMPLE_MEAL.get(), "简餐");
        add(ModItems.SACRED_FEAST.get(), "圣膳");
        add(ModItems.SMELTING_HONEY_CAKE.get(), "熔掘蜜糕");
        add(ModItems.DISTANT_ANCHOR_JELLY.get(), "远迁锚冻");
        add(ModItems.ORE_SCOUT_STEAK.get(), "矿探炙排");
        add(ModItems.ANCHOR_SCROLL.get(), "锚定卷轴");
        add("effect.tianjingfumie_mod.ore_survey", "矿脉探测");
        add("message.tianjingfumie.anchor_recorded", "§6锚点已记录");
        add("message.tianjingfumie.anchor_missing", "§c请先潜行右键记录锚点");
        add("message.tianjingfumie.anchor_interrupted", "§c传送吟唱被打断");
        add("message.tianjingfumie.anchor_arrived", "§a已抵达锚点");
        add(ModItems.GOLD_PLATE.get(), "金板");
        add(ModItems.HEAVEN_REALM_CORE.get(), "天境核心");
        add(ModItems.HEAVEN_REALM_CORE_FRAGMENT.get(), "天境核心碎片");
        add(ModItems.HEAVEN_REALM_FRAGMENT.get(), "天境碎片");
        add("item.tianjingfumie_mod.heaven_upgrade_smithing_template", "天境升华锻造模板");
        add(ModItems.MIRE_SEAL_FRAGMENT.get(),"沉秽碎印");
        add(ModItems.BONE_CORRODED_CRYSTAL.get(),"蚀骨晶核");
        add(ModItems.TAINTED_SCROLL.get(),"污血帛卷");


        add(ModItems.HOLY_AXE.get(), "创世神斧");
        add(ModItems.HOLY_PICKAXE.get(), "千斤镐");
        add(ModItems.HOLY_SWORD_EVOLVED.get(), "圣剑(进化)");
        add(ModItems.HOLY_SWORD_UNEVOLVED.get(), "圣剑(未进化)");

        add(ModItems.POLLUTANT.get(), "污染物");
        add(ModItems.POLLUTION_DETECTOR.get(), "污染探测器");
        add(ModItems.DEVOURER_REMAINS.get(), "吞噬者残骸");
        add(ModItems.DEVOURER_ESSENCE.get(), "吞噬本源");
        add(ModItems.POLLUTER_SPAWN_EGG.get(), "污染者刷怪蛋");
        add(ModItems.PROTECTOR_SPAWN_EGG.get(), "庇护者刷怪蛋");
        add(ModItems.TURID_SPIRIT_SPAWN_EGG.get(), "浊灵刷怪蛋");

        // 方块
        add(ModBlocks.CLOUD.get(), "云");
        add(ModBlocks.CORRUPT_CLOUD_BLOCK.get(), "腐化云");
        add(ModBlocks.CORRUPT_DIRT.get(), "腐化泥土");
        add(ModBlocks.CORRUPT_HOLY_LEAVES.get(), "腐化神圣树叶");
        add(ModBlocks.CORRUPT_HOLY_LOG.get(), "腐化神圣木");
        add(ModBlocks.CORRUPT_HOLY_PLANKS.get(), "腐化神圣木板");
        add(ModBlocks.CORRUPT_HOLY_SAPLING.get(), "腐化神圣树苗");
        add(ModBlocks.HEAVEN_ALTAR.get(), "神之祭坛");
        add(ModBlocks.HEAVEN_PORTAL.get(), "天境传送门");
        add("block.tianjingfumie_mod.portal_base", "天境传送底座");
        add(ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get(), "污染的天境碎片矿石");
        add(ModBlocks.HOLY_LEAVES.get(), "神圣树叶");
        add(ModBlocks.HOLY_LOG.get(), "神圣木");
        add(ModBlocks.HOLY_PLANKS.get(), "神圣木板");
        add(ModBlocks.HOLY_SAPLING.get(), "神圣树苗");
        add(ModBlocks.POLLUTION_CORE.get(), "污染核心");
        add(ModBlocks.PORTAL_BASE_OFF.get(), "未激活的传送核心");
        add(ModBlocks.PORTAL_BASE_ON.get(), "激活的传送核心");
        add(ModBlocks.RADIATION_POLLUTION_SOURCE.get(), "放射污染源");
        add("item.tianjingfumie_mod.rite_vault", "祭仪宝库");
        add("hint.tianjingfumie.need_heaven_realm_core", "§6需要手持天境核心开启祭仪宝库");
        add(ModBlocks.RITE_VAULT.get(), "祭仪宝库");
        add(ModBlocks.PRIEST_RITUAL.get(), "召唤祭坛");
        add("hint.tianjingfumie.priest_ritual_in_progress", "§6仪式正在进行 或大祭司已经被召唤");
        add("hint.tianjingfumie.priest_ritual_locked", "§c先解除第二道封印 才能开启大祭司召唤仪式");
        add("hint.tianjingfumie.priest_ritual_need_item", "§6仪式仍缺少祭品: %s");
        add("hint.tianjingfumie.priest_ritual_started", "§5祭品已齐 召唤仪式开始");
        add("hint.tianjingfumie.priest_ritual_duplicate", "§6这件祭品已经放入仪式");
        add("hint.tianjingfumie.priest_ritual_boss_alive", "§6附近已有大祭司 不可重复召唤");
        add("hint.tianjingfumie.priest_ritual_progress", "§6祭品已放入: %1$s/%2$s");
        add("block.tianjingfumie.rite_vault.used","已耗尽的祭仪宝库");

        // 附魔、效果、实体
        add(ModEnchants.HEAVEN_ATTACK.get(), "会心一击");
        add(ModEnchants.HEAVEN_PROTECTION.get(), "天境庇护");
        add(ModEnchants.FLESH_ARMOR.get(), "机械苦弱");
        add(ModEnchants.FLESH_WEAPON.get(), "血肉飞升");

        add(ModEffects.FLESH_ARMOR_HP.get(), "堕入邪恶");
        add(ModEffects.CORROSION.get(), "腐败");
        add(ModEffects.SILENCE_DEATH.get(), "寂灭");

        add(ModEntities.DEVOURER_BOSS.get(), "吞噬者");
        add(ModEntities.CORRUPT_PRIEST.get(),"大祭司");
        add(ModEntities.HEAVEN_MESSENGER.get(),"使者");
        add(ModEntities.EVIL_GOD.get(),"邪神");

        add(ModEntities.POLLUTER.get(),"污祟");
        add(ModEntities.PROTECTOR.get(),"御厄");
        add(ModEntities.TURID_SPIRIT.get(),"浊灵");

        add(ModEntities.THIEF.get(),"窃贼");
        add(ModEntities.PHANTOM_TWIST.get(), "幻畸");
        add(ModEntities.BERSERKER.get(),"狂战士");
        add(ModEntities.MING.get(), "冥");

        // 创造栏
        add("itemGroup.tianjingfumie_tool_and_material", "天境覆灭_工具和材料");
        add("itemGroup.tianjingfumie_combat", "天境覆灭_战斗用品");
        add("itemGroup.tianjingfumie_environment", "天境覆灭_环境类");
        add("itemGroup.tianjingfumie_foods", "天境覆灭_食物");

        // Tooltip
        add("tooltip.tianjingfumie_mod.all_seal_unlock", "你的全部封印已经解除");
        add("tooltip.tianjingfumie_mod.altar_cooling", "祭坛仪式冷却中");

        add("tooltip.tianjingfumie_mod.need_kill_devourer", "必须先击败吞噬者 才能开启第二重封印仪式");
        add("tooltip.tianjingfumie_mod.devourer_already_active", "吞噬者已经存在 本次不会重复召唤");
        add("tooltip.tianjingfumie_mod.need_kill_priest", "必须先击败大祭司 才能开启第三重封印仪式");

        add("tooltip.tianjingfumie_mod.pollution_clean", "当前污染值:%d —— 空气清新");
        add("tooltip.tianjingfumie_mod.pollution_disaster", "当前污染值:%d —— 灾厄污染 生物持续受伤");
        add("tooltip.tianjingfumie_mod.pollution_heavy", "当前污染值:%d —— 重度污染");
        add("tooltip.tianjingfumie_mod.pollution_light", "当前污染值:%d —— 轻度污染");
        add("tooltip.tianjingfumie_mod.pollution_null", "无法读取此维度的污染数据");

        add("tooltip.tianjingfumie_mod.portal_base.1", "请放在平整地面上 并在上方留出三格空间");
        add("tooltip.tianjingfumie_mod.portal_base.2", "解除全部封印后 手持天境核心使用底座 即可生成传送通道");

        add("tooltip.tianjingfumie_mod.ritual_layer1_tip", "在黄色投影位置摆放4块金块 完成第一道封印仪式");
        add("tooltip.tianjingfumie_mod.ritual_layer2_tip", "在黄色投影位置摆放6块金块 完成第二道封印仪式");
        add("tooltip.tianjingfumie_mod.ritual_layer3_tip", "在黄色投影位置摆放8块金块 完成第三道封印仪式");
        add("tooltip.tianjingfumie_mod.ritual_wrong_item", "阵型正确 请手持本阶段所需的祭品 再次使用祭坛");
        add("tooltip.tianjingfumie_mod.sacred_feast", "蕴含纯粹的天境能量 食用后可清除负面效果 并获得生命恢复 伤害吸收与抗性提升");
        add("tooltip.tianjingfumie_mod.priest_summon_tip", "§6仪式完成 大祭司即将苏醒");

        // 锻造台
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.applies_to", "天境基础装备");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.ingredients", "天境核心");
        add("upgrade.tianjingfumie_mod.heaven_upgrade", "升华");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.base_slot", "放入基础神圣装备");
        add("item.tianjingfumie_mod.smithing_template.heaven_upgrade.addition_slot", "放入天境核心");
        add("tooltip.tianjingfumie_mod.critical_lifesteal", "✦暴击吸血✦");

        add("death.attack.tianjing_fumie_devour", "你被吞噬殆尽了");
        add("death.attack.tianjing_fumie_devour.player", "%1$s被吞噬殆尽了");
        add("effect.tianjingfumie_mod.creative_flight", "飞行");
        add("effect.tianjingfumie_mod.refined_creative_flight", "飞行");
        add("item.minecraft.potion.effect.creative_flight", "粗制飞行药水");
        add("item.minecraft.potion.effect.long_creative_flight", "精酿飞行药水");
        add("item.minecraft.splash_potion.effect.creative_flight", "喷溅型粗制飞行药水");
        add("item.minecraft.splash_potion.effect.long_creative_flight", "喷溅型精酿飞行药水");
        add("item.minecraft.lingering_potion.effect.creative_flight", "滞留型粗制飞行药水");
        add("item.minecraft.lingering_potion.effect.long_creative_flight", "滞留型精酿飞行药水");

        add("death.attack.tianjingfumie_mod.pollution", "%s 被致命污染侵蚀而亡");
        add("message.tianjingfumie.seal_not_enough", "封印层数不足 无法穿戴这件装备");
        add("enchantment.tianjingfumie_mod.heaven_attack.desc", "进化神圣剑可用 每层大幅提升近战伤害 最高10级");

        // 进度
        add("adv.tianjingfumie.base_armor.desc", "集齐一整套基础神圣装备");
        add("adv.tianjingfumie.base_armor.title", "全套基础防具");
        add("adv.tianjingfumie.build_altar.desc", "放置天境祭坛");
        add("adv.tianjingfumie.build_altar.title", "古老祭坛");
        add("adv.tianjingfumie.craft_core.desc", "合成一枚污染核心");
        add("adv.tianjingfumie.craft_core.title", "污染核心");
        add("adv.tianjingfumie.enter_heaven.desc", "进入天境维度");
        add("adv.tianjingfumie.enter_heaven.title", "踏入天境");
        add("adv.tianjingfumie.forge_sword.desc", "锻造未进化圣剑");
        add("adv.tianjingfumie.forge_sword.title", "圣剑出世");
        add("adv.tianjingfumie.get_fragment.desc", "获取天境碎片");
        add("adv.tianjingfumie.get_fragment.title", "天境的残片");
        add("adv.tianjingfumie.get_pollutant.desc", "获取第一件污染物");
        add("adv.tianjingfumie.get_pollutant.title", "污染伊始");
        add("adv.tianjingfumie.kill_devourer.desc", "击败吞噬者");
        add("adv.tianjingfumie.kill_devourer.title", "吞噬者陨落");
        add("adv.tianjingfumie.kill_god.desc", "终结一切污染的源头");
        add("adv.tianjingfumie.kill_god.title", "邪神终结");
        add("adv.tianjingfumie.kill_messenger.desc", "击败降临的使者");
        add("adv.tianjingfumie.kill_messenger.title", "使者消亡");
        add("adv.tianjingfumie.kill_priest.desc", "击败大祭司");
        add("adv.tianjingfumie.kill_priest.title", "大祭司陨落");
        add("adv.tianjingfumie.make_source.desc", "制造放射污染源 小心它的力量");
        add("adv.tianjingfumie.make_source.title", "放射污染源");
        add("adv.tianjingfumie.root.desc", "旧神的残魂在此苏醒");
        add("adv.tianjingfumie.root.title", "天境覆灭");
        add("adv.tianjingfumie.seal1.desc", "打破第一道枷锁");
        add("adv.tianjingfumie.seal1.title", "第一封印解除");
        add("adv.tianjingfumie.seal2.desc", "冲破第二层束缚");
        add("adv.tianjingfumie.seal2.title", "第二封印解除");
        add("adv.tianjingfumie.seal3.desc", "冲破第三层封印");
        add("adv.tianjingfumie.seal3.title", "第三封印解除");
        add("adv.tianjingfumie.sublime_armor.desc", "集齐升华全套装备【隐藏】");
        add("adv.tianjingfumie.sublime_armor.title", "升华之躯");
        add("adv.tianjingfumie.advanced_armor.title", "绯痕甲胄");
        add("adv.tianjingfumie.advanced_armor.desc", "集齐全套绯痕装备");
        add("adv.tianjingfumie.primary_armor.title", "神装初始");
        add("adv.tianjingfumie.primary_armor.desc", "集齐整套凝素护甲");

        //剧情
        add("story.tianjingfumie.seal_1", "§5第一道封印碎裂 远方传来吞噬者的低吼……");
        add("story.tianjingfumie.seal_2", "§5第二道封印崩解 腐败的低语汇聚成大祭司的呼唤……");
        add("story.tianjingfumie.seal_3", "§5最后的封印已破 旧神苏醒 使者即将降临……");

    }
}
