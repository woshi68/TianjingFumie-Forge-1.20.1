package com.Woshi68.TianjingFumie.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class SilenceDeathEffect extends MobEffect {
    public SilenceDeathEffect() {
        super(MobEffectCategory.HARMFUL, 0x11081a);
    }

    @Override
    public void applyEffectTick(LivingEntity living, int amplifier) {
        if(living instanceof Player player && !player.level().isClientSide){
            player.hurt(player.damageSources().magic(), Float.MAX_VALUE);
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration <= 1;
    }
}
