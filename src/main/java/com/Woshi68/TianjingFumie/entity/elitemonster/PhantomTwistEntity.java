package com.Woshi68.TianjingFumie.entity.elitemonster;

import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;
import java.util.Random;

public class PhantomTwistEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> COMBAT_ATTACK_START_TICK =
            SynchedEntityData.defineId(PhantomTwistEntity.class, EntityDataSerializers.INT);
    private static final int COMBAT_ATTACK_DURATION = 12;
    private int twistTimer;
    private static final int TWIST_INTERVAL = 200;
    private final Random rand = new Random();

    public PhantomTwistEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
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
        this.entityData.set(COMBAT_ATTACK_START_TICK, this.tickCount);
        return super.doHurtTarget(target);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.ATTACK_DAMAGE, 6D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if(this.level().isClientSide) return;
        twistTimer++;
        if(twistTimer >= TWIST_INTERVAL){
            twistTimer = 0;
            AABB box = this.getBoundingBox().inflate(16);
            List<Player> players = this.level().getEntitiesOfClass(Player.class, box);
            for(Player player : players){
                if (player instanceof ServerPlayer serverPlayer) {
                    float newYaw = rand.nextFloat() * 360F;
                    float newPitch = (rand.nextFloat() - 0.5F) * 90F;
                    serverPlayer.connection.teleport(serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
                            newYaw, newPitch);
                }
            }
        }
    }
}
