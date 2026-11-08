package com.Woshi68.TianjingFumie.entity.goal;

import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class PriestMagicAttackGoal extends Goal {
    private static final double MAX_RANGE_SQR = 784.0D;
    private static final double KEEP_DISTANCE_SQR = 256.0D;
    private static final int CAST_DURATION = 24;
    private static final int ATTACK_COOLDOWN = 140;
    private final CorruptPriest priest;
    private int attackTime = CAST_DURATION;

    public PriestMagicAttackGoal(CorruptPriest priest) {
        this.priest = priest;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.priest.getTarget();
        return this.priest.canUseMagicAttack() && isValidTarget(target);
    }

    @Override
    public boolean canContinueToUse() {
        return this.priest.canUseMagicAttack() && isValidTarget(this.priest.getTarget());
    }

    @Override
    public void start() {
        this.attackTime = CAST_DURATION;
    }

    @Override
    public void stop() {
        this.priest.setCastingMagic(false);
        this.priest.getNavigation().stop();
    }

    @Override
    public void tick() {
        LivingEntity target = this.priest.getTarget();
        if (!isValidTarget(target)) {
            this.priest.setCastingMagic(false);
            return;
        }

        this.priest.getLookControl().setLookAt(target, 30.0F, 30.0F);
        double distanceSqr = this.priest.distanceToSqr(target);
        if (this.priest.getCombatPhase() == CorruptPriest.PHASE_AIRBORNE) {
            this.priest.getNavigation().stop();
        } else if (distanceSqr > KEEP_DISTANCE_SQR) {
            this.priest.getNavigation().moveTo(target, 0.9D);
        } else {
            this.priest.getNavigation().stop();
        }

        if (distanceSqr > MAX_RANGE_SQR || !this.priest.getSensing().hasLineOfSight(target)) {
            this.priest.setCastingMagic(false);
            this.attackTime = CAST_DURATION;
            return;
        }

        if (this.attackTime > 0) {
            this.attackTime--;
            this.priest.setCastingMagic(this.attackTime <= CAST_DURATION);
            if (this.priest.level() instanceof ServerLevel serverLevel
                    && this.attackTime <= CAST_DURATION && this.attackTime % 4 == 0) {
                emitCastingParticles(serverLevel);
            }
            return;
        }

        castSpell(target);
        this.attackTime = ATTACK_COOLDOWN;
    }

    private boolean isValidTarget(LivingEntity target) {
        return target != null && target.isAlive() && this.priest.canAttack(target);
    }

    private void castSpell(LivingEntity target) {
        this.priest.setCastingMagic(false);
        if (!(this.priest.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Vec3 start = getSpellOrigin();
        Vec3 end = target.position().add(0.0D, target.getBbHeight() * 0.55D, 0.0D);
        Vec3 direction = end.subtract(start);
        for (int step = 0; step <= 12; step++) {
            Vec3 point = start.add(direction.scale(step / 12.0D));
            serverLevel.sendParticles(ParticleTypes.WITCH,
                    point.x, point.y, point.z, 2, 0.04D, 0.04D, 0.04D, 0.01D);
            if (step % 3 == 0) {
                serverLevel.sendParticles(ParticleTypes.SOUL,
                        point.x, point.y, point.z, 1, 0.02D, 0.02D, 0.02D, 0.0D);
            }
        }
        serverLevel.sendParticles(ParticleTypes.PORTAL,
                end.x, end.y, end.z, 18, 0.35D, 0.45D, 0.35D, 0.08D);
        serverLevel.sendParticles(ParticleTypes.ENCHANT,
                end.x, end.y, end.z, 14, 0.3D, 0.35D, 0.3D, 0.5D);

        if (this.priest.hasLineOfSight(target) && this.priest.distanceToSqr(target) <= MAX_RANGE_SQR
                && target.hurt(this.priest.damageSources().magic(), 24.0F)) {
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0));
        }
        this.priest.onMagicAttackPerformed();
    }

    private void emitCastingParticles(ServerLevel serverLevel) {
        Vec3 origin = getSpellOrigin();
        serverLevel.sendParticles(ParticleTypes.WITCH,
                origin.x, origin.y, origin.z, 5, 0.18D, 0.18D, 0.18D, 0.02D);
        serverLevel.sendParticles(ParticleTypes.SOUL,
                origin.x, origin.y, origin.z, 2, 0.1D, 0.12D, 0.1D, 0.01D);
    }

    private Vec3 getSpellOrigin() {
        double yaw = Math.toRadians(this.priest.getYRot());
        double forwardX = -Math.sin(yaw);
        double forwardZ = Math.cos(yaw);
        return this.priest.position().add(forwardX * 0.55D, 1.45D, forwardZ * 0.55D);
    }
}
