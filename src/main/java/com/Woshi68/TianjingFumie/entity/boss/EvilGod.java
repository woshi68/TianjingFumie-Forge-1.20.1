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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class EvilGod extends PathfinderMob {
    private static final int FIRST_PHASE = 1;
    private static final int SECOND_PHASE = 2;
    private static final int BLIND_AURA_COOLDOWN = 200;
    private static final int HEAL_COOLDOWN = 600;
    private static final int EXECUTE_COOLDOWN = 100;
    private static final double EXECUTE_HEALTH_RATIO = 0.15D;
    private static final double EXECUTE_RANGE_SQR = 16.0D;

    private int phase;
    private int blindAuraCooldown;
    private int healCooldown;
    private int executeCooldown;

    public EvilGod(EntityType<? extends PathfinderMob> type, Level level) {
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
                .add(Attributes.MAX_HEALTH, 3000D)
                .add(Attributes.MOVEMENT_SPEED, 0.20D)
                .add(Attributes.ATTACK_DAMAGE, 32D)
                .add(Attributes.FOLLOW_RANGE, 50D);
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
        BossPollutionHelper.tickOutOfCombat(this, 0);
        if (!level().isClientSide) {
            tickAbilityHook();
        }
    }

    protected void tickAbilityHook() {
        if (blindAuraCooldown > 0) {
            blindAuraCooldown--;
        }
        if (healCooldown > 0) {
            healCooldown--;
        }
        if (executeCooldown > 0) {
            executeCooldown--;
        }

        phaseCheck();
        blindAura();
        healSelf();
        executeKill();
    }

    protected void phaseCheck() {
        float healthRatio = this.getHealth() / this.getMaxHealth();
        if (healthRatio <= 0.33F && phase < SECOND_PHASE) {
            phase = SECOND_PHASE;
            summonEliteOnPhase();
        } else if (healthRatio <= 0.66F && phase < FIRST_PHASE) {
            phase = FIRST_PHASE;
            summonEliteOnPhase();
        }
    }

    protected void summonEliteOnPhase() {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        summonMinionsOnPhase(serverLevel);
        if (!BossSummonHelper.canSummonElite(this)) {
            return;
        }

        int count = phase == SECOND_PHASE && BossSummonHelper.getNearbyPlayerCount(this) >= 3 ? 2 : 1;
        for (int i = 0; i < count; i++) {
            if (!BossSummonHelper.canSummonElite(this)) {
                break;
            }
            Mob elite = (phase == SECOND_PHASE && i == 1
                    ? ModEntities.MING.get()
                    : ModEntities.BERSERKER.get()).create(serverLevel);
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
            if (serverLevel.addFreshEntity(elite)) {
                BossSummonHelper.playSummonEffect(serverLevel, elite);
            }
        }
    }

    private void summonMinionsOnPhase(ServerLevel serverLevel) {
        int count = BossSummonHelper.getMinionBatchSize(this, phase == SECOND_PHASE ? 3 : 2);
        for (int i = 0; i < count; i++) {
            Mob minion = (i == 0
                    ? ModEntities.PROTECTOR.get()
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
    }

    protected void blindAura() {
        if (blindAuraCooldown > 0) {
            return;
        }

        AABB auraRange = this.getBoundingBox().inflate(12.0D);
        List<Player> players = level().getEntitiesOfClass(Player.class, auraRange,
                player -> player.isAlive() && !player.isSpectator());
        if (players.isEmpty()) {
            return;
        }

        for (Player player : players) {
            player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 0, false, false));
        }
        blindAuraCooldown = BLIND_AURA_COOLDOWN;
    }

    protected void healSelf() {
        if (healCooldown > 0 || this.getHealth() >= this.getMaxHealth() * 0.75F) {
            return;
        }

        this.heal(this.getMaxHealth() * 0.1F);
        healCooldown = HEAL_COOLDOWN;
    }

    protected void executeKill() {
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

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("EvilGodPhase", this.phase);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.phase = Math.max(0, Math.min(SECOND_PHASE, tag.getInt("EvilGodPhase")));
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!level().isClientSide() && level() instanceof ServerLevel sl) {
            sl.getPlayers(sp -> !sp.isSpectator() && sp.isAlive()
                    && this.distanceToSqr(sp) <= 10000)
                    .forEach(sp -> PlayerSealData.grantAdvancement(sp, "kill_evil_god", "kill_god_trigger"));
        }
    }

    @Override
    public boolean startRiding(Entity entity, boolean force) {
        return false;
    }
}