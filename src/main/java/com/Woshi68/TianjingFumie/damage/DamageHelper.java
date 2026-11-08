package com.Woshi68.TianjingFumie.damage;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;

public class DamageHelper {
    public static DamageSource pollutionDamage(Entity entity) {
        return new DamageSource(entity.level().registryAccess()
                .registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE)
                .getHolderOrThrow(DamageTypes.GENERIC)){
            @Override
            public String getMsgId() {
                return "tianjingfumie_mod.pollution";
            }
        };
    }
}