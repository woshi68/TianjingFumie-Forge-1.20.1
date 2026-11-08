package com.Woshi68.TianjingFumie.entity.minion;

import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import com.Woshi68.TianjingFumie.entity.goal.FactionTargetGoal;
import com.Woshi68.TianjingFumie.entity.goal.PlayerPriorityTargetGoal;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.EnumSet;

public class TuridSpiritEntity extends FlyingMob {
    private int buffTimer;
    private static final int BUFF_INTERVAL = 80;

    public TuridSpiritEntity(EntityType<? extends FlyingMob> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_minion");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return FlyingMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 1.0D)
                .add(Attributes.FLYING_SPEED, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new FlyingPathNavigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(1, new FloatTowardPlayerGoal());
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new PlayerPriorityTargetGoal(this));
        this.targetSelector.addGoal(1, new FactionTargetGoal(this));
    }

    private class FloatTowardPlayerGoal extends Goal {
        private FloatTowardPlayerGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return TuridSpiritEntity.this.getTarget() != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.canUse();
        }

        @Override
        public void tick() {
            LivingEntity target = TuridSpiritEntity.this.getTarget();
            if (target == null) {
                return;
            }
            TuridSpiritEntity.this.getNavigation().stop();
            double dx = TuridSpiritEntity.this.getX() - target.getX();
            double dz = TuridSpiritEntity.this.getZ() - target.getZ();
            double distance = Math.sqrt(dx * dx + dz * dz);
            if (distance < 1.0E-4D) {
                dx = 1.0D;
                distance = 1.0D;
            }
            double wantedY = target.getY() + target.getBbHeight() + 1.0D
                    - TuridSpiritEntity.this.getBbHeight() * 0.5D;
            TuridSpiritEntity.this.getMoveControl().setWantedPosition(
                    target.getX() + dx / distance * 0.55D,
                    wantedY,
                    target.getZ() + dz / distance * 0.55D,
                    1.0D);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if(level().isClientSide) return;
        buffTimer++;
        if(buffTimer >= BUFF_INTERVAL){
            buffTimer = 0;
            AABB range = this.getBoundingBox().inflate(4D);
            level().getEntitiesOfClass(Player.class, range).forEach(player -> {
                player.addEffect(new MobEffectInstance(ModEffects.CORROSION.get(), 120, 0, false, true));
            });
        }
    }
}
