package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TianjingFumieMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class HolySwordTooltipEvents {
    @SubscribeEvent
    public static void addHolySwordCombatTag(ItemTooltipEvent event) {
        if (!event.getItemStack().is(ModItems.HOLY_SWORD_EVOLVED.get())) {
            return;
        }

        event.getToolTip().add(Math.min(1, event.getToolTip().size()),
                Component.translatable("tooltip.tianjingfumie_mod.critical_lifesteal")
                        .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
    }
}
