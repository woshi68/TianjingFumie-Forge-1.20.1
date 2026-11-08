package com.Woshi68.TianjingFumie.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SacredFeastItem extends Item {
    public SacredFeastItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public boolean isEdible() {
        return true;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {
        ItemStack result = super.finishUsingItem(stack, level, consumer);
        if (!level.isClientSide) {
            List<MobEffect> harmfulEffects = consumer.getActiveEffects().stream()
                    .map(effect -> effect.getEffect())
                    .filter(effect -> effect.getCategory() == MobEffectCategory.HARMFUL)
                    .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
            harmfulEffects.forEach(consumer::removeEffect);
        }
        return result;
    }

    @SuppressWarnings("ParameterNotNullable")
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltips, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltips, flag);
        tooltips.add(Component.translatable("tooltip.tianjingfumie_mod.sacred_feast")
                .withStyle(ChatFormatting.GOLD));
    }
}