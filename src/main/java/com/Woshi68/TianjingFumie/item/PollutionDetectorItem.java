package com.Woshi68.TianjingFumie.item;

import com.Woshi68.TianjingFumie.world.pollution.WorldPollutionData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PollutionDetectorItem extends Item {
    public PollutionDetectorItem(Item.Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            WorldPollutionData data = WorldPollutionData.get(level);
            if (data == null) {
                player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.pollution_null"));
                return InteractionResultHolder.pass(player.getItemInHand(hand));
            }
            int poll = data.getPollutionValue();
            String tipKey;
            if(poll < 5000){
                tipKey = "tooltip.tianjingfumie_mod.pollution_clean";
            }else if(poll < 80000){
                tipKey = "tooltip.tianjingfumie_mod.pollution_light";
            }else if(poll < 200000){
                tipKey = "tooltip.tianjingfumie_mod.pollution_heavy";
            }else{
                tipKey = "tooltip.tianjingfumie_mod.pollution_disaster";
            }
            player.sendSystemMessage(Component.translatable(tipKey, poll));
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }
}