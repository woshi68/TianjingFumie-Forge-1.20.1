package com.Woshi68.TianjingFumie.damage;

import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

public class PollutionDamageSource extends DamageSource {
    public static final String DEATH_MSG_KEY = "tianjingfumie_mod.pollution";

    public PollutionDamageSource(Holder<DamageType> damageTypeHolder) {
        super(damageTypeHolder);
    }

    @Override
    public String getMsgId() {
        return DEATH_MSG_KEY;
    }
}