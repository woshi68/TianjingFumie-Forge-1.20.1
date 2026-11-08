package com.Woshi68.TianjingFumie.entity.minion;

import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import com.Woshi68.TianjingFumie.particle.ModParticles;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class PolluterEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> ATTACK_START_TICK =
            SynchedEntityData.defineId(PolluterEntity.class, EntityDataSerializers.INT);
    public static final int ATTACK_ANIMATION_TICKS = 12;
    public PolluterEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_minion");
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACK_START_TICK, -100000);
    }

    public float getCombatAttackProgress(float partialTick) {
        float elapsed = this.tickCount + partialTick - this.entityData.get(ATTACK_START_TICK);
        return elapsed >= 0.0F && elapsed < ATTACK_ANIMATION_TICKS ? elapsed : -1.0F;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            this.entityData.set(ATTACK_START_TICK, this.tickCount);
        }
        return hit;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new FactionTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            if (this.tickCount % 10 == 0) {
                level().addParticle(ModParticles.POLLUTION_SMOKE.get(),
                        this.getX(), this.getY() + 0.7D, this.getZ(),
                        0.0D, 0.025D, 0.0D);
            }
            return;
        }

    }
}
