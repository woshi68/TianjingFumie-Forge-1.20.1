package com.Woshi68.TianjingFumie.entity.goal;

import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class PriestMeleeAttackGoal extends MeleeAttackGoal {
    private final CorruptPriest priest;

    public PriestMeleeAttackGoal(CorruptPriest priest) {
        super(priest, 1.15D, false);
        this.priest = priest;
    }

    @Override
    public boolean canUse() {
        return this.priest.isInMeleePhase() && isValidTarget() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return this.priest.isInMeleePhase() && isValidTarget() && super.canContinueToUse();
    }

    private boolean isValidTarget() {
        LivingEntity target = this.priest.getTarget();
        return target != null && target.isAlive() && this.priest.canAttack(target);
    }

    @Override
    protected int getAttackInterval() {
        return 14;
    }
}
