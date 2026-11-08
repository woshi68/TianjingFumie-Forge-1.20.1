package com.Woshi68.TianjingFumie.entity.boss;

import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.BossSummonHelper;
import com.Woshi68.TianjingFumie.entity.BossMinionHelper;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PriestMeleeAttackGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PriestMagicAttackGoal;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import com.Woshi68.TianjingFumie.world.pollution.BossPollutionHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;

import java.util.List;

public class CorruptPriest extends PathfinderMob {
    private static final EntityDataAccessor<Boolean> CASTING_MAGIC =
            SynchedEntityData.defineId(CorruptPriest.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> COMBAT_PHASE =
            SynchedEntityData.defineId(CorruptPriest.class, EntityDataSerializers.INT);
    public static final int PHASE_RANGED = 0;
    public static final int PHASE_ASCENDING = 1;
    public static final int PHASE_AIRBORNE = 2;
    public static final int PHASE_DESCENDING = 3;
    public static final int PHASE_MELEE = 4;
    private static final int SPELLS_PER_PHASE = 5;
    private static final int MELEE_PHASE_DURATION = 100;
    private static final float MELEE_DAMAGE_THRESHOLD = 150.0F;
    private static final int UTILITY_SKILL_SHARED_COOLDOWN = 400;
    private static final int STUN_COOLDOWN = 240;
    private static final int FLOAT_COOLDOWN = 300;
    private static final int MINION_COOLDOWN = 600;
    private static final int RITUAL_COOLDOWN = 1200;

    private int stunCooldown;
    private int floatCooldown;
    private int minionCooldown;
    private int ritualCooldown;
    private boolean rageActivated;
    private boolean eliteSummoned;
    private int phaseSpellCount;
    private int phaseTimer;
    private float meleeDamageTaken;
    private float hoverHeight;
    private float flightOrbitAngle;
    private int flightParticleTick;
    private int utilitySkillCooldown;
    private int enhancedAttackCount;

    public CorruptPriest(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_boss");
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.is(DamageTypes.FALL) || super.isInvulnerableTo(source);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        GroundPathNavigation navigation = new GroundPathNavigation(this, level);
        navigation.setCanFloat(true);
        return navigation;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 500D)
                .add(Attributes.MOVEMENT_SPEED, 0.24D)
                .add(Attributes.ATTACK_DAMAGE, 24D)
                .add(Attributes.FOLLOW_RANGE, 35D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PriestMagicAttackGoal(this));
        this.goalSelector.addGoal(2, new PriestMeleeAttackGoal(this));
        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CASTING_MAGIC, false);
        this.entityData.define(COMBAT_PHASE, PHASE_RANGED);
    }

    public void setCastingMagic(boolean casting) {
        this.entityData.set(CASTING_MAGIC, casting);
    }

    public boolean isCastingMagic() {
        return this.entityData.get(CASTING_MAGIC);
    }

    public int getCombatPhase() {
        return this.entityData.get(COMBAT_PHASE);
    }

    public boolean canUseMagicAttack() {
        int phase = getCombatPhase();
        return phase == PHASE_RANGED || phase == PHASE_AIRBORNE;
    }

    public boolean isInMeleePhase() {
        return getCombatPhase() == PHASE_MELEE;
    }

    public boolean isFlying() {
        int phase = getCombatPhase();
        return phase == PHASE_ASCENDING || phase == PHASE_AIRBORNE || phase == PHASE_DESCENDING;
    }

    public void onMagicAttackPerformed() {
        if (!canUseMagicAttack()) {
            return;
        }
        phaseSpellCount++;
        if (phaseSpellCount >= SPELLS_PER_PHASE) {
            if (getCombatPhase() == PHASE_RANGED) {
                beginFlightPhase();
            } else {
                beginDescent();
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        BossPollutionHelper.tickOutOfCombat(this, 140);
        if(!level().isClientSide){
            tickCombatPhase();
            tickFlightParticles();
            if (utilitySkillCooldown > 0) {
                utilitySkillCooldown--;
            }
            tickAbilityHook();
        }
    }

    private void tickFlightParticles() {
        if (!isFlying() || !(level() instanceof ServerLevel serverLevel) || ++flightParticleTick % 4 != 0) {
            return;
        }
        Vec3 movement = getDeltaMovement();
        double x = getX() - movement.x * 1.8D;
        double y = getY() + getBbHeight() * 0.45D;
        double z = getZ() - movement.z * 1.8D;
        serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL, x, y, z,
                3, 0.18D, 0.2D, 0.18D, 0.01D);
        serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL, x, y, z,
                2, 0.12D, 0.15D, 0.12D, 0.04D);
    }

    private void tickCombatPhase() {
        int phase = getCombatPhase();
        LivingEntity target = getTarget();
        if (phase == PHASE_RANGED) {
            if (target != null && target.isAlive()) {
                beginFlightPhase();
            } else {
                phaseSpellCount = 0;
            }
            return;
        }

        if (phase == PHASE_ASCENDING) {
            phaseTimer++;
            setNoGravity(true);
            setDeltaMovement(getDeltaMovement().x * 0.8D, 0.55D, getDeltaMovement().z * 0.8D);
            if (getY() >= hoverHeight || phaseTimer >= 40) {
                setDeltaMovement(getDeltaMovement().x, 0.0D, getDeltaMovement().z);
                setCombatPhase(PHASE_AIRBORNE);
            }
            return;
        }

        if (phase == PHASE_AIRBORNE) {
            phaseTimer++;
            if (target == null || !target.isAlive()) {
                beginDescent();
                return;
            }
            flightOrbitAngle += 0.065F;
            double orbitRadius = 5.5D + Math.sin(phaseTimer * 0.045D);
            double desiredX = target.getX() + Math.cos(flightOrbitAngle) * orbitRadius;
            double desiredZ = target.getZ() + Math.sin(flightOrbitAngle) * orbitRadius;
            double dx = desiredX - getX();
            double dz = desiredZ - getZ();
            double horizontalLength = Math.sqrt(dx * dx + dz * dz);
            double horizontalSpeed = phaseTimer % 100 < 16 ? 0.52D : 0.34D;
            double bobbingHeight = Math.sin(phaseTimer * 0.09D) * 0.7D;
            double desiredHeight = hoverHeight + bobbingHeight;
            double verticalSpeed = Mth.clamp((desiredHeight - getY()) * 0.12D, -0.24D, 0.24D);
            double velocityX = horizontalLength > 0.4D ? dx / horizontalLength * horizontalSpeed : 0.0D;
            double velocityZ = horizontalLength > 0.4D ? dz / horizontalLength * horizontalSpeed : 0.0D;
            setNoGravity(true);
            Vec3 currentMovement = getDeltaMovement();
            setDeltaMovement(currentMovement.x + (velocityX - currentMovement.x) * 0.28D,
                    verticalSpeed, currentMovement.z + (velocityZ - currentMovement.z) * 0.28D);
            getLookControl().setLookAt(target, 30.0F, 30.0F);
            return;
        }

        if (phase == PHASE_DESCENDING) {
            phaseTimer++;
            setNoGravity(false);
            if (target != null && target.isAlive()) {
                getNavigation().moveTo(target, 1.0D);
            }
            if (onGround() && phaseTimer > 5) {
                setDeltaMovement(getDeltaMovement().x, 0.0D, getDeltaMovement().z);
                phaseTimer = 0;
                setCombatPhase(PHASE_MELEE);
            }
            return;
        }

        if (phase == PHASE_MELEE) {
            phaseTimer++;
            if (target == null || !target.isAlive()) {
                setCombatPhase(PHASE_RANGED);
                return;
            }
            if (phaseTimer >= MELEE_PHASE_DURATION) {
                beginFlightPhase();
                return;
            }
        }

        setNoGravity(false);
    }

    private void beginFlightPhase() {
        phaseSpellCount = 0;
        phaseTimer = 0;
        double targetHeight = getTarget() != null ? getTarget().getY() + 6.0D : getY() + 7.0D;
        hoverHeight = (float) Math.min(Math.max(getY() + 7.0D, targetHeight), level().getMaxBuildHeight() - 3.0D);
        flightOrbitAngle = random.nextFloat() * Mth.TWO_PI;
        setCombatPhase(PHASE_ASCENDING);
        setCastingMagic(false);
        getNavigation().stop();
        setNoGravity(true);
    }

    private void knockBackPlayersAndTakeOff() {
        List<Player> players = level().getEntitiesOfClass(Player.class,
                getBoundingBox().inflate(8.0D),
                player -> player.isAlive() && !player.isSpectator() && !player.isCreative());
        for (Player player : players) {
            double dx = player.getX() - getX();
            double dz = player.getZ() - getZ();
            player.knockback(2.0D, -dx, -dz);
        }
        meleeDamageTaken = 0.0F;
        beginFlightPhase();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        float healthBeforeHit = getHealth();
        boolean damaged = super.hurt(source, amount);
        int phase = getCombatPhase();
        if (damaged && isAlive() && !level().isClientSide
                && (phase == PHASE_RANGED || phase == PHASE_MELEE)) {
            meleeDamageTaken += healthBeforeHit - getHealth();
            if (meleeDamageTaken >= MELEE_DAMAGE_THRESHOLD) {
                knockBackPlayersAndTakeOff();
            }
        }
        return damaged;
    }

    private void beginDescent() {
        phaseTimer = 0;
        setCombatPhase(PHASE_DESCENDING);
        setCastingMagic(false);
        setNoGravity(false);
    }

    private void setCombatPhase(int phase) {
        this.entityData.set(COMBAT_PHASE, phase);
    }

    protected void tickAbilityHook(){
        if (stunCooldown > 0) stunCooldown--;
        if (floatCooldown > 0) floatCooldown--;
        if (minionCooldown > 0) minionCooldown--;
        if (ritualCooldown > 0) ritualCooldown--;

        if (utilitySkillCooldown == 0 && !isCastingMagic() && !isFlying()) {
            if (doStunPlayerAbility() || doFloatAbility()) {
                utilitySkillCooldown = UTILITY_SKILL_SHARED_COOLDOWN;
            }
        }
        doRageAbility();
        summonMinions();
        summonEliteCompanion();
        ritualSummon();
    }

    protected boolean doStunPlayerAbility(){
        LivingEntity target = this.getTarget();
        if (stunCooldown > 0 || target == null || !target.isAlive()
                || this.distanceToSqr(target) > 64.0D) {
            return false;
        }

        List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(6.0D),
                this::canAffectHostile);
        for (LivingEntity entity : targets) {
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 127));
            entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0));
            entity.setDeltaMovement(Vec3.ZERO);
        }
        if (!targets.isEmpty()) {
            stunCooldown = STUN_COOLDOWN;
            return true;
        }
        return false;
    }

    protected boolean doFloatAbility(){
        LivingEntity target = this.getTarget();
        if (floatCooldown > 0 || target == null || !target.isAlive()
                || this.distanceToSqr(target) > 100.0D) {
            return false;
        }

        List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(8.0D),
                this::canAffectHostile);
        for (LivingEntity entity : targets) {
            entity.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 50, 0));
        }
        if (!targets.isEmpty()) {
            floatCooldown = FLOAT_COOLDOWN;
            return true;
        }
        return false;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!(target instanceof LivingEntity livingTarget) || !canAttack(livingTarget)) {
            return false;
        }
        if (!super.doHurtTarget(target)) {
            return false;
        }

        enhancedAttackCount++;
        if (enhancedAttackCount >= 3 && !level().isClientSide) {
            enhancedAttackCount = 0;
            livingTarget.hurt(damageSources().magic(), 10.0F);
            livingTarget.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
            livingTarget.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
            if (level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL,
                        livingTarget.getX(), livingTarget.getY() + livingTarget.getBbHeight() * 0.5D,
                        livingTarget.getZ(), 16, 0.35D, 0.45D, 0.35D, 0.05D);
                serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.CRIT,
                        livingTarget.getX(), livingTarget.getY() + 0.8D, livingTarget.getZ(),
                        10, 0.3D, 0.3D, 0.3D, 0.1D);
            }
        }
        return true;
    }

    private boolean canAffectHostile(LivingEntity entity) {
        return entity != this && entity.isAlive()
                && !entity.getTags().contains("tianjing_corrupt")
                && !this.isAlliedTo(entity)
                && this.canAttack(entity);
    }

    protected void doRageAbility(){
        if (!rageActivated && this.getHealth() <= this.getMaxHealth() * 0.5F) {
            this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 1));
            this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0));
            rageActivated = true;
        }
    }

    protected void summonMinions(){
        if (minionCooldown > 0 || this.getTarget() == null
                || !(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        int count = BossSummonHelper.getMinionBatchSize(this, 2);
        for (int i = 0; i < count; i++) {
            spawnMinion(serverLevel, i == 0
                    ? ModEntities.POLLUTER.get()
                    : ModEntities.TURID_SPIRIT.get());
        }
        if (count > 0) {
            minionCooldown = MINION_COOLDOWN;
        }
    }

    protected void summonEliteCompanion(){
        if (eliteSummoned || this.getHealth() > this.getMaxHealth() * 0.5F
                || !BossSummonHelper.canSummonElite(this)
                || !(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Mob elite = ModEntities.MING.get().create(serverLevel);
        if (elite != null) {
            elite.moveTo(this.getX() + 2.0D, this.getY(), this.getZ() + 2.0D,
                    this.random.nextFloat() * 360.0F, 0.0F);
            elite.setTarget(this.getTarget());
            BossMinionHelper.bindToBoss(elite, this);
            eliteSummoned = serverLevel.addFreshEntity(elite);
            if (eliteSummoned) {
                BossSummonHelper.playSummonEffect(serverLevel, elite);
            }
        }
    }

    protected void ritualSummon(){
        if (ritualCooldown > 0 || this.getTarget() == null
                || !(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        int count = BossSummonHelper.getMinionBatchSize(this, 3);
        for (int i = 0; i < count; i++) {
            spawnMinion(serverLevel, i == 1
                    ? ModEntities.PROTECTOR.get()
                    : ModEntities.POLLUTER.get());
        }
        if (count > 0) {
            ritualCooldown = RITUAL_COOLDOWN;
        }
    }

    private void spawnMinion(ServerLevel serverLevel, EntityType<? extends Mob> type) {
        Mob minion = type.create(serverLevel);
        if (minion == null) {
            return;
        }

        double angle = this.random.nextDouble() * Math.PI * 2.0D;
        double radius = 3.0D + this.random.nextDouble() * 2.0D;
        minion.moveTo(
                this.getX() + Math.cos(angle) * radius,
                this.getY(),
                this.getZ() + Math.sin(angle) * radius,
                this.random.nextFloat() * 360.0F,
                0.0F
        );
        minion.setTarget(this.getTarget());
        BossMinionHelper.bindToBoss(minion, this);
        if (serverLevel.addFreshEntity(minion)) {
            BossSummonHelper.playSummonEffect(serverLevel, minion);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("PriestRageActivated", rageActivated);
        tag.putBoolean("PriestEliteSummoned", eliteSummoned);
        tag.putInt("PriestCombatPhase", getCombatPhase());
        tag.putInt("PriestPhaseSpellCount", phaseSpellCount);
        tag.putInt("PriestPhaseTimer", phaseTimer);
        tag.putFloat("PriestHoverHeight", hoverHeight);
        tag.putFloat("PriestMeleeDamageTaken", meleeDamageTaken);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        rageActivated = tag.getBoolean("PriestRageActivated");
        eliteSummoned = tag.getBoolean("PriestEliteSummoned");
        int phase = tag.getInt("PriestCombatPhase");
        setCombatPhase(phase >= PHASE_RANGED && phase <= PHASE_MELEE ? phase : PHASE_RANGED);
        phaseSpellCount = tag.getInt("PriestPhaseSpellCount");
        phaseTimer = tag.getInt("PriestPhaseTimer");
        hoverHeight = tag.getFloat("PriestHoverHeight");
        meleeDamageTaken = tag.getFloat("PriestMeleeDamageTaken");
        setNoGravity(phase == PHASE_ASCENDING || phase == PHASE_AIRBORNE);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!level().isClientSide() && level() instanceof ServerLevel sl) {
            List<ServerPlayer> nearbyPlayers = sl.getPlayers(p ->
                    !p.isSpectator() && p.isAlive() && this.distanceToSqr(p) <= 10000
            );
            for(ServerPlayer sp : nearbyPlayers){
                PlayerSealData.setKilledPriest(sp,true);
                PlayerSealData.grantAdvancement(sp, "kill_priest", "kill_priest_trigger");
            }
        }
    }

    @Override
    public boolean startRiding(Entity entity, boolean force) {
        return false;
    }
}