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
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ThiefEntity extends PathfinderMob {
    private static final EntityDataAccessor<Integer> STEAL_ANIMATION_START_TICK =
            SynchedEntityData.defineId(ThiefEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> COMBAT_ATTACK_START_TICK =
            SynchedEntityData.defineId(ThiefEntity.class, EntityDataSerializers.INT);
    private int stealTimer;
    private static final int STEAL_INTERVAL = 200;
    private static final int STEAL_ANIMATION_DURATION = 24;
    private static final int COMBAT_ATTACK_DURATION = 12;
    private final Random rand = new Random();

    public ThiefEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_elite");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60D)
                .add(Attributes.MOVEMENT_SPEED, 0.40D)
                .add(Attributes.ATTACK_DAMAGE, 6D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(STEAL_ANIMATION_START_TICK, -100000);
        this.entityData.define(COMBAT_ATTACK_START_TICK, -100000);
    }

    public float getStealAnimationProgress(float partialTick) {
        float elapsed = this.tickCount + partialTick - this.entityData.get(STEAL_ANIMATION_START_TICK);
        return elapsed >= 0.0F && elapsed < STEAL_ANIMATION_DURATION ? elapsed : -1.0F;
    }

    private void startStealAnimation() {
        this.entityData.set(STEAL_ANIMATION_START_TICK, this.tickCount);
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
        }
        return hit;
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
        stealTimer++;
        if(stealTimer >= STEAL_INTERVAL){
            stealTimer = 0;
            AABB box = this.getBoundingBox().inflate(16);
            List<Player> players = this.level().getEntitiesOfClass(Player.class, box);
            for(Player player : players){
                List<Integer> validSlots = new ArrayList<>();
                for(int i = 0; i < player.getInventory().getContainerSize(); i++){
                    if(!player.getInventory().getItem(i).isEmpty()){
                        validSlots.add(i);
                    }
                }
                if(validSlots.isEmpty()) continue;
                int slotId = validSlots.get(rand.nextInt(validSlots.size()));
                ItemStack stack = player.getInventory().removeItemNoUpdate(slotId);
                if(!stack.isEmpty()){
                    this.startStealAnimation();
                    player.getInventory().setChanged();
                    ItemEntity itemEntity = new ItemEntity(
                            player.level(), this.getX(), this.getY() + 1.0D, this.getZ(), stack);
                    Vec3 throwDirection = new Vec3(
                            player.getX() - this.getX(), 0.0D, player.getZ() - this.getZ());
                    if (throwDirection.lengthSqr() < 1.0E-6D) {
                        throwDirection = new Vec3(this.rand.nextDouble() - 0.5D, 0.0D,
                                this.rand.nextDouble() - 0.5D);
                    }
                    throwDirection = throwDirection.normalize().add(
                            (this.rand.nextDouble() - 0.5D) * 0.2D, 0.0D,
                            (this.rand.nextDouble() - 0.5D) * 0.2D).normalize();
                    itemEntity.setDeltaMovement(throwDirection.scale(0.35D)
                            .add(0.0D, 0.18D + this.rand.nextDouble() * 0.08D, 0.0D));
                    itemEntity.setPickUpDelay(20);
                    player.level().addFreshEntity(itemEntity);
                }
                break;
            }
        }
    }
}
