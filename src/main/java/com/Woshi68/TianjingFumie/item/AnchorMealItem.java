package com.Woshi68.TianjingFumie.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class AnchorMealItem extends Item {
    public AnchorMealItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {
        ItemStack result = super.finishUsingItem(stack, level, consumer);
        if (!level.isClientSide && consumer instanceof Player player) {
            ItemStack bucket = new ItemStack(net.minecraft.world.item.Items.BUCKET);
            if (!player.getInventory().add(bucket)) {
                player.drop(bucket, false);
            }
            ItemStack scroll = new ItemStack(ModItems.ANCHOR_SCROLL.get());
            if (!player.getInventory().add(scroll)) {
                player.drop(scroll, false);
            }
        }
        return result;
    }
}
