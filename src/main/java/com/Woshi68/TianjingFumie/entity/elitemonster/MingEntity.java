package com.Woshi68.TianjingFumie.entity.elitemonster;

import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class MingEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> ATTACK_START_TICK =
            SynchedEntityData.defineId(MingEntity.class, EntityDataSerializers.INT);
    public static final int ATTACK_ANIMATION_TICKS = 16;

    public MingEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_elite");
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACK_START_TICK, -100000);
    }

    public float getAttackProgress(float partialTick) {
        float elapsed = this.tickCount + partialTick - this.entityData.get(ATTACK_START_TICK);
        return elapsed >= 0.0F && elapsed < ATTACK_ANIMATION_TICKS ? elapsed : -1.0F;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 32D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2D, false) {
            @Override
            protected int getAttackInterval() {
                return 100;
            }
        });
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!this.level().isClientSide) {
            this.entityData.set(ATTACK_START_TICK, this.tickCount);
        }
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof Player player && !player.hasEffect(ModEffects.SILENCE_DEATH.get())) {
            player.addEffect(new MobEffectInstance(ModEffects.SILENCE_DEATH.get(), 1200, 0, false, true, true));
        }
        if (hit && this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.WITCH,
                    target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(),
                    24, 0.45D, 0.55D, 0.45D, 0.08D);
            serverLevel.sendParticles(ParticleTypes.SOUL,
                    target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(),
                    8, 0.3D, 0.4D, 0.3D, 0.02D);
        }
        return hit;
    }
}
