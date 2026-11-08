package com.Woshi68.TianjingFumie.entity.boss;

import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.BossSummonHelper;
import com.Woshi68.TianjingFumie.entity.BossMinionHelper;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import com.Woshi68.TianjingFumie.world.pollution.BossPollutionHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class HeavenMessenger extends PathfinderMob {
    private static final int FIRST_PHASE = 1;
    private static final int SECOND_PHASE = 2;
    private static final int EXECUTE_COOLDOWN = 100;
    private static final int DESCEND_COOLDOWN = 80;
    private static final double EXECUTE_HEALTH_RATIO = 0.12D;
    private static final double EXECUTE_RANGE_SQR = 12.25D;

    private int phase;
    private int executeCooldown;
    private int descendCooldown;
    private int minionCooldown;

    public HeavenMessenger(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_boss");
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        GroundPathNavigation navigation = new GroundPathNavigation(this, level);
        navigation.setCanFloat(true);
        return navigation;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1000D)
                .add(Attributes.MOVEMENT_SPEED, 0.26D)
                .add(Attributes.ATTACK_DAMAGE, 28D)
                .add(Attributes.FOLLOW_RANGE, 40D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, false));
        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        BossPollutionHelper.tickOutOfCombat(this, 160);
        if(!level().isClientSide){
            tickAbilityHook();
        }
    }

    protected void tickAbilityHook(){
        if (executeCooldown > 0) executeCooldown--;
        if (descendCooldown > 0) descendCooldown--;
        if (minionCooldown > 0) minionCooldown--;

        phaseCheck();
        executeExecuteKill();
        autoDescend();
        summonMinions();
    }

    protected void phaseCheck(){
        float healthRatio = this.getHealth() / this.getMaxHealth();
        if (healthRatio <= 0.66F && phase < FIRST_PHASE) {
            if (summonEliteCompanion(FIRST_PHASE)) {
                phase = FIRST_PHASE;
            }
        }
        if (healthRatio <= 0.33F && phase < SECOND_PHASE) {
            if (summonEliteCompanion(SECOND_PHASE)) {
                phase = SECOND_PHASE;
            }
        }
    }

    protected void executeExecuteKill(){
        LivingEntity target = this.getTarget();
        if (executeCooldown > 0 || target == null || !target.isAlive()
                || !this.canAttack(target)
                || this.distanceToSqr(target) > EXECUTE_RANGE_SQR
                || target.getHealth() > target.getMaxHealth() * EXECUTE_HEALTH_RATIO) {
            return;
        }

        target.hurt(this.damageSources().mobAttack(this), target.getMaxHealth() * 2.0F);
        executeCooldown = EXECUTE_COOLDOWN;
    }

    private boolean summonEliteCompanion(int summonPhase){
        if (!(level() instanceof ServerLevel serverLevel)) {
            return false;
        }

        int count = summonPhase == SECOND_PHASE && BossSummonHelper.getNearbyPlayerCount(this) >= 3 ? 2 : 1;
        boolean summoned = false;
        for (int i = 0; i < count; i++) {
            if (!BossSummonHelper.canSummonElite(this)) {
                break;
            }
            Mob elite = (summonPhase == FIRST_PHASE
                    ? ModEntities.MING.get()
                    : ModEntities.THIEF.get()).create(serverLevel);
            if (elite == null) {
                continue;
            }

            double angle = this.random.nextDouble() * Math.PI * 2.0D;
            double radius = 3.0D + this.random.nextDouble() * 2.0D;
            elite.moveTo(
                    this.getX() + Math.cos(angle) * radius,
                    this.getY(),
                    this.getZ() + Math.sin(angle) * radius,
                    this.random.nextFloat() * 360.0F,
                    0.0F
            );
            elite.setTarget(this.getTarget());
            BossMinionHelper.bindToBoss(elite, this);
            boolean added = serverLevel.addFreshEntity(elite);
            summoned |= added;
            if (added) {
                BossSummonHelper.playSummonEffect(serverLevel, elite);
            }
        }
        return summoned;
    }

    private void summonMinions() {
        if (minionCooldown > 0 || this.getTarget() == null
                || !(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        int count = BossSummonHelper.getMinionBatchSize(this, phase == SECOND_PHASE ? 3 : 2);
        for (int i = 0; i < count; i++) {
            Mob minion = (i == 0
                    ? ModEntities.TURID_SPIRIT.get()
                    : ModEntities.POLLUTER.get()).create(serverLevel);
            if (minion == null) {
                continue;
            }

            double angle = this.random.nextDouble() * Math.PI * 2.0D;
            double radius = 3.0D + this.random.nextDouble() * 2.0D;
            minion.moveTo(this.getX() + Math.cos(angle) * radius, this.getY(),
                    this.getZ() + Math.sin(angle) * radius,
                    this.random.nextFloat() * 360.0F, 0.0F);
            minion.setTarget(this.getTarget());
            BossMinionHelper.bindToBoss(minion, this);
            if (serverLevel.addFreshEntity(minion)) {
                BossSummonHelper.playSummonEffect(serverLevel, minion);
            }
        }
        if (count > 0) {
            minionCooldown = 600;
        }
    }

    protected void autoDescend(){
        LivingEntity target = this.getTarget();
        if (descendCooldown > 0 || target == null || !target.isAlive()
                || this.getY() - target.getY() < 4.0D) {
            return;
        }

        Vec3 movement = this.getDeltaMovement();
        this.setDeltaMovement(movement.x, Math.min(movement.y, -0.55D), movement.z);
        this.hasImpulse = true;
        descendCooldown = DESCEND_COOLDOWN;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MessengerPhase", phase);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        phase = Math.max(0, Math.min(SECOND_PHASE, tag.getInt("MessengerPhase")));
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!level().isClientSide() && level() instanceof ServerLevel sl) {
            List<ServerPlayer> nearbyPlayers = sl.getPlayers(p ->
                    !p.isSpectator() && p.isAlive() && this.distanceToSqr(p) <= 10000
            );
            for(ServerPlayer sp : nearbyPlayers){
                PlayerSealData.setKilledMessenger(sp,true);
                PlayerSealData.grantAdvancement(sp, "kill_messenger", "kill_messenger_trigger");
            }
        }
    }

    @Override
    public boolean startRiding(Entity entity, boolean force) {
        return false;
    }
}