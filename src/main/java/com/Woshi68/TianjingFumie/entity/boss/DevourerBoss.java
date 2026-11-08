package com.Woshi68.TianjingFumie.entity.boss;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.BossMinionHelper;
import com.Woshi68.TianjingFumie.entity.BossSummonHelper;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.particle.ModParticles;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import com.Woshi68.TianjingFumie.world.pollution.BossPollutionHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.world.ForgeChunkManager;
import net.minecraftforge.data.loading.DatagenModLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DevourerBoss extends PathfinderMob {
    private static final String CORRUPT_FACTION_TAG = "tianjing_corrupt";
    private static final double OVERHEAD_GRAB_HEIGHT = 3.0D;
    private static final double OVERHEAD_GRAB_RANGE = 8.0D;
    private static final double ARENA_BOUNDARY_RADIUS = 20.0D;
    private BlockPos arenaCenter;
    private ChunkPos forcedChunkCenter;

    private int roarSkillCdTick = 0;
    private static final int ROAR_CD_NORMAL = 240;
    private int retaliateCd;
    private static final int RETALIATE_CD = 40;

    public static final float GRAB_HEALTH_THRESHOLD = 8.0F;
    public static final double GRAB_CHANCE = 0.6D;
    public static final int EAT_DURATION = 60;
    public static final float ADD_MAX_HEALTH_PER_EAT = 4.0F;
    private static final int MELEE_ATTACK_INTERVAL = 30;
    public static final float OUT_OF_COMBAT_HEAL_PER_SEC = 5.0F;
    public static final int SLOW_EFFECT_LEVEL = 10;
    public static final int COMBAT_LEAVE_DELAY = 100;
    public static final float KILL_HEAL_AMOUNT = 6.0F;

    public int dashTick;
    public boolean isDashing;

    public boolean isEatingPlayer;
    public Entity eatingTarget;
    public int eatTick;

    private int auraParticleTick = 0;
    public int spawnInvincibleTick = 60;
    private boolean triggerRoarParticle;
    private int outOfCombatTick = 0;
    private LivingEntity killedTargetCache;
    private boolean consumeKillCache;
    private boolean eatingTargetInvulnerable;
    private boolean spawnedMinions;
    private boolean spawnedElite;

    public DevourerBoss(EntityType<? extends PathfinderMob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.addTag(CORRUPT_FACTION_TAG);
        this.addTag("tianjing_boss");
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        GroundPathNavigation navigation = new GroundPathNavigation(this, level);
        navigation.setCanFloat(true);
        return navigation;
    }

    public void setArenaCenter(BlockPos center) {
        this.arenaCenter = center.immutable();
    }

    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.level().isClientSide() && this.forcedChunkCenter == null
                && this.level() instanceof ServerLevel serverLevel) {
            this.forcedChunkCenter = new ChunkPos(this.blockPosition());
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    ForgeChunkManager.forceChunk(serverLevel, TianjingFumieMod.MOD_ID, this,
                            this.forcedChunkCenter.x + dx, this.forcedChunkCenter.z + dz, true, true);
                }
            }
            if (!this.spawnedMinions) {
                this.spawnedMinions = this.spawnMinions(serverLevel);
            }
        }
    }

    public static boolean hasLivingDevourer(ServerLevel level) {
        for (Entity entity : level.getAllEntities()) {
            if (entity instanceof DevourerBoss boss && boss.isAlive()) {
                return true;
            }
        }
        return false;
    }

    private boolean spawnMinions(ServerLevel level) {
        int count = BossSummonHelper.getMinionBatchSize(this, 2 + this.random.nextInt(3));
        boolean spawned = false;
        for (int i = 0; i < count; i++) {
            Mob minion = switch (this.random.nextInt(3)) {
                case 0 -> ModEntities.POLLUTER.get().create(level);
                case 1 -> ModEntities.PROTECTOR.get().create(level);
                default -> ModEntities.TURID_SPIRIT.get().create(level);
            };
            if (minion == null) {
                continue;
            }

            double angle = this.random.nextDouble() * Math.PI * 2.0D;
            double radius = 4.0D + this.random.nextDouble() * 4.0D;
            minion.moveTo(
                    this.getX() + Math.cos(angle) * radius,
                    this.getY(),
                    this.getZ() + Math.sin(angle) * radius,
                    this.random.nextFloat() * 360.0F,
                    0.0F
            );
            minion.setTarget(this.getTarget());
            BossMinionHelper.bindToBoss(minion, this);
            boolean added = level.addFreshEntity(minion);
            spawned |= added;
            if (added) {
                BossSummonHelper.playSummonEffect(level, minion);
            }
        }
        return spawned;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SpawnedMinions", this.spawnedMinions);
        tag.putBoolean("SpawnedElite", this.spawnedElite);
        if (this.arenaCenter != null) {
            tag.putLong("ArenaCenter", this.arenaCenter.asLong());
        }

        tag.putInt("RoarCd", roarSkillCdTick);
        tag.putInt("RetaliateCd", retaliateCd);

        tag.putBoolean("IsEating", this.isEatingPlayer);
        if(this.isEatingPlayer && this.eatingTarget != null){
            tag.putUUID("EatingTargetUuid", this.eatingTarget.getUUID());
            tag.putInt("EatTick", this.eatTick);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.spawnedMinions = tag.getBoolean("SpawnedMinions");
        this.spawnedElite = tag.getBoolean("SpawnedElite");
        this.arenaCenter = tag.contains("ArenaCenter")
                ? BlockPos.of(tag.getLong("ArenaCenter"))
                : this.blockPosition();

        this.roarSkillCdTick = tag.getInt("RoarCd");
        this.retaliateCd = tag.getInt("RetaliateCd");

        boolean wasEating = tag.getBoolean("IsEating");
        if(wasEating && tag.hasUUID("EatingTargetUuid") && this.level() instanceof ServerLevel sl){
            UUID targetUuid = tag.getUUID("EatingTargetUuid");
            Entity loadedEntity = sl.getEntity(targetUuid);
            if(loadedEntity instanceof LivingEntity living){
                this.isEatingPlayer = true;
                this.eatingTarget = living;
                this.eatTick = tag.getInt("EatTick");
                this.eatingTargetInvulnerable = living.getPersistentData().getBoolean("devour_protected");
            }else{
                resetEatState();
            }
        }else{
            resetEatState();
        }
    }

    private void releaseForcedChunks() {
        if (this.forcedChunkCenter == null || !(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                ForgeChunkManager.forceChunk(serverLevel, TianjingFumieMod.MOD_ID, this,
                        this.forcedChunkCenter.x + dx, this.forcedChunkCenter.z + dz, false, true);
            }
        }
        this.forcedChunkCenter = null;
    }

    private DamageSource getDevourDamage() {
        if (DatagenModLoader.isRunningDataGen()) {
            return this.level().damageSources().magic();
        }
        RegistryAccess access = this.level().registryAccess();
        var lookup = access.lookupOrThrow(Registries.DAMAGE_TYPE);
        Holder<DamageType> magicHolder = lookup.get(DamageTypes.MAGIC).orElseThrow();
        DamageSource source = new DamageSource(magicHolder, this);
        try {
            java.lang.reflect.Field msgField = DamageSource.class.getDeclaredField("msgId");
            msgField.setAccessible(true);
            msgField.set(source, "tianjing_fumie_devour");
        } catch (Exception ignored) {
        }
        return source;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D)
                .add(Attributes.ATTACK_DAMAGE, 24.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new FactionTargetGoal(this));

        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1D, false) {
            @Override
            protected int getAttackInterval() {
                return MELEE_ATTACK_INTERVAL;
            }
        });
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 16F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    private void resetEatState() {
        if(this.eatingTarget instanceof LivingEntity living) {
            if(living.isAlive()){
                living.setInvulnerable(false);
                CompoundTag tag = living.getPersistentData();
                tag.remove("devour_protected");
            }
        }
        this.isEatingPlayer = false;
        this.eatingTarget = null;
        this.eatTick = 0;
        this.eatingTargetInvulnerable = false;
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.30D);
    }

    // 回退：移除血量上限，恢复原始逻辑，仅修复setHealth double→float编译错误
    private void applyEatBonus() {
        if (this.getAttribute(Attributes.MAX_HEALTH) == null) return;
        double newMax = this.getAttribute(Attributes.MAX_HEALTH).getBaseValue() + ADD_MAX_HEALTH_PER_EAT;
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(newMax);
        this.setHealth((float)(this.getHealth() + ADD_MAX_HEALTH_PER_EAT));
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        if (target instanceof DevourerBoss
                || target instanceof Mob mob && mob.getTags().contains(CORRUPT_FACTION_TAG)
                || this.isAlliedTo(target)) {
            return false;
        }
        if (this.arenaCenter != null && !isInsideArenaBoundary(target.getX(), target.getZ())) {
            return false;
        }
        if (this.isEatingPlayer) return false;
        return super.canAttack(target);
    }

    private boolean isInsideArenaBoundary(double x, double z) {
        if (this.arenaCenter == null) {
            return true;
        }
        double dx = x - (this.arenaCenter.getX() + 0.5D);
        double dz = z - (this.arenaCenter.getZ() + 0.5D);
        return dx * dx + dz * dz <= ARENA_BOUNDARY_RADIUS * ARENA_BOUNDARY_RADIUS;
    }

    private void enforceArenaBoundary() {
        if (this.arenaCenter == null) {
            return;
        }
        double centerX = this.arenaCenter.getX() + 0.5D;
        double centerZ = this.arenaCenter.getZ() + 0.5D;
        double dx = this.getX() - centerX;
        double dz = this.getZ() - centerZ;
        double distanceSquared = dx * dx + dz * dz;
        double boundaryRadius = ARENA_BOUNDARY_RADIUS - 0.5D;
        if (distanceSquared <= boundaryRadius * boundaryRadius) {
            return;
        }

        double distance = Math.sqrt(distanceSquared);
        double scale = boundaryRadius / distance;
        this.setPos(centerX + dx * scale, this.getY(), centerZ + dz * scale);
        this.setDeltaMovement(0.0D, this.getDeltaMovement().y, 0.0D);
        this.getNavigation().stop();
        this.isDashing = false;
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL) || source.is(DamageTypes.DRY_OUT) || source.is(DamageTypes.FELL_OUT_OF_WORLD)) {
            return true;
        }
        if (spawnInvincibleTick > 0) {
            return true;
        }
        return super.isInvulnerableTo(source);
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_PROJECTILE)
                || source.getDirectEntity() instanceof Projectile
                || this.isInvulnerableTo(source) || this.isEatingPlayer) {
            return false;
        }
        boolean hit = super.hurt(source, amount);
        Entity attacker = source.getEntity();
        if (hit && attacker instanceof LivingEntity livingAttacker
                && this.canAttack(livingAttacker) && retaliateCd <= 0) {
            this.setTarget(livingAttacker);
            retaliateCd = RETALIATE_CD;
        }
        return hit;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        resetEatState();
        Level level = this.level();
        if (!level.isClientSide()) {
            releaseForcedChunks();
        }

        if (!level.isClientSide()) {
            ServerLevel sl = (ServerLevel) level;
            Entity killer = this.getKillCredit();

            ItemStack dropRemain = new ItemStack(ModItems.DEVOURER_REMAINS.get());
            this.spawnAtLocation(dropRemain, 0.0F);

            ItemStack crystalDrop = new ItemStack(ModItems.DEVOURER_ESSENCE.get(), 3);
            this.spawnAtLocation(crystalDrop, 0.0F);

            double range = 100.0D;
            sl.players().forEach(player -> {
                double dist = player.distanceToSqr(this);
                if (dist <= range * range) {
                    ServerPlayer spAll = (ServerPlayer) player;
                    PlayerSealData.setKilledDevourer(spAll, true);
                    PlayerSealData.grantAdvancement(spAll, "kill_devourer", "kill_dev");
                }
            });
            if (killer instanceof ServerPlayer sp) {
                PlayerSealData.grantAdvancement(sp, "kill_devourer", "kill_dev");
            }
        }

        if (level.isClientSide()) {
            for (int i = 0; i < 24; i++) {
                double offX = (this.random.nextDouble() - 0.5D) * 2.5D;
                double offY = this.random.nextDouble() * 3D;
                double offZ = (this.random.nextDouble() - 0.5D) * 2.5D;
                level.addParticle(ModParticles.POLLUTION_ENCHANT.get(),
                        this.getX() + offX, this.getY() + offY, this.getZ() + offZ,
                        0, -0.08D, 0);
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        Level level = this.level();
        Vec3 pos = this.position();

        if (!level.isClientSide()) {
            //修复击杀回血
            if(killedTargetCache != null && consumeKillCache){
                if(killedTargetCache.isDeadOrDying()){
                    this.heal(KILL_HEAL_AMOUNT);
                }
                killedTargetCache = null;
                consumeKillCache = false;
            }else if(killedTargetCache != null){
                consumeKillCache = true;
            }

            if (level instanceof ServerLevel serverLevel && !this.spawnedMinions) {
                this.spawnedMinions = this.spawnMinions(serverLevel);
            }
            if (!this.isEatingPlayer) {
                BossPollutionHelper.tickOutOfCombat(this, 120);
            }
            enforceArenaBoundary();
            if (this.getTarget() != null && !this.canAttack(this.getTarget())) {
                this.setTarget(null);
            }
            if (!this.isEatingPlayer) {
                grabNearbyOverheadPlayer();
            }
            if (this.getY() < -60) {
                this.setPos(this.getX(), 64, this.getZ());
            }
            if (level instanceof ServerLevel serverLevel && !this.spawnedElite
                    && this.getTarget() != null
                    && this.getHealth() <= this.getMaxHealth() * 0.5F
                    && BossSummonHelper.canSummonElite(this)) {
                Mob elite = ModEntities.MING.get().create(serverLevel);
                if (elite != null) {
                    elite.moveTo(this.getX() + 3.0D, this.getY(), this.getZ(),
                            this.random.nextFloat() * 360.0F, 0.0F);
                    elite.setTarget(this.getTarget());
                    BossMinionHelper.bindToBoss(elite, this);
                    this.spawnedElite = serverLevel.addFreshEntity(elite);
                    if (this.spawnedElite) {
                        BossSummonHelper.playSummonEffect(serverLevel, elite);
                    }
                }
            }
        }

        if (level.isClientSide() && triggerRoarParticle) {
            triggerRoarParticle = false;
            for (int i = 0; i < 12; i++) {
                double ang = this.random.nextDouble() * Math.PI * 2;
                double speed = 0.12D + this.random.nextDouble() * 0.08D;
                double vx = Math.cos(ang) * speed;
                double vz = Math.sin(ang) * speed;
                level.addParticle(ModParticles.POLLUTION_ROAR_BURST.get(),
                        this.getX(), this.getY() + 1.2D, this.getZ(),
                        vx, 0.02D, vz);
            }
        }

        if (retaliateCd > 0) {
            retaliateCd--;
        }

        if (!level.isClientSide() && spawnInvincibleTick > 0) {
            spawnInvincibleTick--;
        }

        if (level.isClientSide() && spawnInvincibleTick > 0) {
            if (this.tickCount % 5 == 0) {
                for (int i = 0; i < 6; i++) {
                    double ox = (this.random.nextDouble() - 0.5D) * 3D;
                    double oz = (this.random.nextDouble() - 0.5D) * 3D;
                    level.addParticle(ModParticles.POLLUTION_SMOKE.get(), pos.x + ox, pos.y + this.random.nextDouble() * 2, pos.z + oz, 0, 0.01D, 0);
                }
            }
        }

        if (!level.isClientSide()) {
            if (this.getTarget() == null) {
                outOfCombatTick++;
                if (outOfCombatTick >= COMBAT_LEAVE_DELAY && this.getHealth() < this.getMaxHealth() && this.tickCount % 20 == 0) {
                    this.heal(OUT_OF_COMBAT_HEAL_PER_SEC);
                }
            } else {
                outOfCombatTick = 0;
            }
        }

        if (this.isEatingPlayer && this.eatingTarget != null) {
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.40D);
            if (!this.eatingTarget.isAlive() || this.eatingTarget.level() != level) {
                resetEatState();
            } else {
                eatTick++;
                this.lookAt(this.eatingTarget, 45, 45);
                this.setDeltaMovement(Vec3.ZERO);

                if (!level.isClientSide()) {
                    LivingEntity livingTarget = (LivingEntity) this.eatingTarget;
                    if (eatTick == 1) {
                        List<MobEffect> toRemove = new ArrayList<>();
                        for (var eff : livingTarget.getActiveEffects()) {
                            if (eff.getEffect() != net.minecraft.world.effect.MobEffects.BLINDNESS) {
                                toRemove.add(eff.getEffect());
                            }
                        }
                        for (var effType : toRemove) {
                            livingTarget.removeEffect(effType);
                        }
                        if (!livingTarget.hasEffect(net.minecraft.world.effect.MobEffects.BLINDNESS)) {
                            livingTarget.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                                    net.minecraft.world.effect.MobEffects.BLINDNESS,
                                    EAT_DURATION + 10,
                                    0,
                                    false,
                                    false
                            ));
                        }
                        livingTarget.setInvulnerable(true);
                        CompoundTag tag = livingTarget.getPersistentData();
                        tag.putBoolean("devour_protected", true);
                        eatingTargetInvulnerable = true;
                    }
                    double dx = this.getX() - this.eatingTarget.getX();
                    double dz = this.getZ() - this.eatingTarget.getZ();
                    double pullSpeed = 0.04D;
                    Vec3 pullVec = new Vec3(dx * pullSpeed, 0, dz * pullSpeed);
                    this.eatingTarget.setDeltaMovement(pullVec);

                    livingTarget.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 20, SLOW_EFFECT_LEVEL, false, false));
                }

                if (eatTick >= EAT_DURATION) {
                    if (!level.isClientSide() && this.eatingTarget instanceof LivingEntity living) {
                        living.setInvulnerable(false);
                        eatingTargetInvulnerable = false;
                        living.hurt(getDevourDamage(), living.getMaxHealth() * 2F);
                        applyEatBonus();
                    }
                    resetEatState();
                }
            }
        }

        auraParticleTick++;
        int auraInterval = 7;
        if (auraParticleTick >= auraInterval && level.isClientSide()) {
            auraParticleTick = 0;
            for (int i = 0; i < 2; i++) {
                double radius = this.random.nextDouble() * 2.2D;
                double angle = this.random.nextDouble() * Math.PI * 2;
                double px = pos.x + Math.cos(angle) * radius;
                double pz = pos.z + Math.sin(angle) * radius;
                double py = pos.y + this.random.nextDouble() * this.getBbHeight();
                level.addParticle(ModParticles.POLLUTION_SOUL.get(), px, py, pz, 0, -0.05D, 0);
            }
        }

        if (!level.isClientSide()) {
            roarSkillCdTick--;
            if (roarSkillCdTick <= 0 && !this.isEatingPlayer) {
                AABB roarRange = this.getBoundingBox().inflate(14);
                boolean found = false;
                for (Entity e : level.getEntities(this, roarRange)) {
                    if (e instanceof Player player) {
                        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.BLINDNESS, 120, 0, false, false));
                        found = true;
                    }
                }
                if (found) {
                    roarSkillCdTick = ROAR_CD_NORMAL;
                    triggerRoarParticle = true;
                }
            }
        }

        if (this.isDashing) {
            dashTick--;
            if (dashTick <= 0) {
                this.isDashing = false;
                this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.30D);
            }
        }
    }

    private void grabNearbyOverheadPlayer() {
        AABB grabRange = this.getBoundingBox().inflate(
                OVERHEAD_GRAB_RANGE, OVERHEAD_GRAB_HEIGHT + 1.0D, OVERHEAD_GRAB_RANGE);
        Player closestPlayer = null;
        double closestDistance = Double.MAX_VALUE;
        for (Player player : this.level().getEntitiesOfClass(Player.class, grabRange,
                candidate -> candidate.isAlive() && !candidate.isSpectator()
                        && this.canAttack(candidate) && this.getSensing().hasLineOfSight(candidate)
                        && candidate.getY() - this.getY() >= OVERHEAD_GRAB_HEIGHT)) {
            double distance = this.distanceToSqr(player);
            if (distance < closestDistance) {
                closestPlayer = player;
                closestDistance = distance;
            }
        }
        if (closestPlayer != null) {
            this.isEatingPlayer = true;
            this.eatingTarget = closestPlayer;
            this.eatTick = 0;
            this.setTarget(null);
            this.getNavigation().stop();
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (this.isEatingPlayer || target instanceof LivingEntity livingTarget && !this.canAttack(livingTarget)) {
            return false;
        }
        boolean hit = super.doHurtTarget(target);
        if (hit && !this.level().isClientSide() && !this.isEatingPlayer) {
            if (target instanceof Player player) {
                if (ModEffects.CORROSION != null) {
                    player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.CORROSION.get(), 100, 0, false, false));
                }
            }

            float targetHp;
            if (target instanceof LivingEntity livingEntity) {
                targetHp = livingEntity.getHealth();
            } else {
                targetHp = 0;
            }
            boolean valid = target instanceof Player || target instanceof Mob;
            if (valid && targetHp <= GRAB_HEALTH_THRESHOLD && this.random.nextDouble() < GRAB_CHANCE) {
                this.isEatingPlayer = true;
                this.eatingTarget = target;
                this.eatTick = 0;
                this.setTarget(null);
            }

            if (target instanceof LivingEntity living && living.isDeadOrDying()) {
                killedTargetCache = living;
            }
        }
        return hit;
    }

    @Override
    public boolean startRiding(Entity entity, boolean force) {
        return false;
    }
}
