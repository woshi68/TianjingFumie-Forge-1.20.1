package com.Woshi68.TianjingFumie.entity.goal;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.player.Player;

import java.util.Comparator;
import java.util.EnumSet;

public class PlayerPriorityTargetGoal extends TargetGoal {
    private Player target;

    public PlayerPriorityTargetGoal(Mob mob) {
        super(mob, true);
        this.setFlags(EnumSet.of(Goal.Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (this.mob.getTarget() instanceof Player player && this.isValidTarget(player)) {
            return false;
        }

        double range = this.mob.getAttributeValue(Attributes.FOLLOW_RANGE);
        this.target = this.mob.level().getEntitiesOfClass(
                        Player.class,
                        this.mob.getBoundingBox().inflate(range),
                        this::isValidTarget
                ).stream()
                .min(Comparator.comparingDouble(this.mob::distanceToSqr))
                .orElse(null);
        return this.target != null;
    }

    @Override
    public boolean canContinueToUse() {
        return this.target != null && this.isValidTarget(this.target)
                && this.mob.getTarget() == this.target;
    }

    @Override
    public void start() {
        this.mob.setTarget(this.target);
        super.start();
    }

    @Override
    public void stop() {
        if (this.mob.getTarget() == this.target) {
            this.mob.setTarget(null);
        }
        this.target = null;
        super.stop();
    }

    private boolean isValidTarget(Player player) {
        return player.isAlive() && !player.isSpectator()
                && this.mob.canAttack(player)
                && this.mob.getSensing().hasLineOfSight(player);
    }
}
