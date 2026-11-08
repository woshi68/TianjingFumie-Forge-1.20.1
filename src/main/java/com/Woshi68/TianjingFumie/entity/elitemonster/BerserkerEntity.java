package com.Woshi68.TianjingFumie.entity.elitemonster;

import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BerserkerEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> COMBAT_ATTACK_START_TICK =
            SynchedEntityData.defineId(BerserkerEntity.class, EntityDataSerializers.INT);
    private static final int COMBAT_ATTACK_DURATION = 14;
    private int dashCooldown;
    private static final int DASH_COOLDOWN = 60;
    private static final int DASH_DURATION = 8;
    private static final double DASH_MIN_DISTANCE_SQR = 4.0D;
    private static final double DASH_MAX_DISTANCE_SQR = 100.0D;
    private static final double DASH_SPEED = 1.15D;
    private int dashDuration;
    private boolean isDashing;

    public BerserkerEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_elite");
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(COMBAT_ATTACK_START_TICK, -100000);
    }

    public float getCombatAttackProgress(float partialTick) {
        float elapsed = this.tickCount + partialTick - this.entityData.get(COMBAT_ATTACK_START_TICK);
        return elapsed >= 0.0F && elapsed < COMBAT_ATTACK_DURATION ? elapsed : -1.0F;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            this.entityData.set(COMBAT_ATTACK_START_TICK, this.tickCount);
            this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
        }
        return hit;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 180D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D)
                .add(Attributes.ATTACK_DAMAGE, 16D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.dashCooldown > 0) this.dashCooldown--;

        if (this.isDashing) {
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()
                    || this.distanceToSqr(target) <= DASH_MIN_DISTANCE_SQR
                    || this.dashDuration <= 0) {
                this.isDashing = false;
                this.dashDuration = 0;
            } else {
                this.getNavigation().stop();
                this.applyDashVelocity(target);
                this.dashDuration--;
                return;
            }
        }

        LivingEntity target = this.getTarget();
        if (this.dashCooldown <= 0 && target != null) {
            double distanceSqr = this.distanceToSqr(target);
            if (distanceSqr > DASH_MIN_DISTANCE_SQR && distanceSqr <= DASH_MAX_DISTANCE_SQR) {
                this.isDashing = true;
                this.dashDuration = DASH_DURATION;
                this.dashCooldown = DASH_COOLDOWN;
                this.getNavigation().stop();
                this.applyDashVelocity(target);
                this.dashDuration--;
            }
        }
    }

    private void applyDashVelocity(LivingEntity target) {
        Vec3 direction = new Vec3(target.getX() - this.getX(), 0.0D, target.getZ() - this.getZ());
        if (direction.lengthSqr() < 1.0E-6D) return;

        direction = direction.normalize();
        this.setYRot((float) (Math.atan2(direction.z, direction.x) * (180.0D / Math.PI)) - 90.0F);
        this.yRotO = this.getYRot();
        this.setDeltaMovement(direction.scale(DASH_SPEED).add(0.0D, this.getDeltaMovement().y, 0.0D));
        this.hasImpulse = true;
    }
}
