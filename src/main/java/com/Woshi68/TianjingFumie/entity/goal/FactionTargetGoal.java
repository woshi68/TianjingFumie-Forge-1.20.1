package com.Woshi68.TianjingFumie.entity.goal;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class FactionTargetGoal extends NearestAttackableTargetGoal<LivingEntity> {
    public FactionTargetGoal(Mob mob) {
        super(mob, LivingEntity.class, 10, true, false,
                target -> !(target instanceof Player)
                        && !target.getTags().contains("tianjing_corrupt"));
    }
}
