package com.Woshi68.TianjingFumie.entity.minion;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import com.Woshi68.TianjingFumie.entity.goal.BossLeashGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.Comparator;

public class ProtectorEntity extends PathfinderMob {
    private int healTimer;
    private static final int HEAL_INTERVAL = 100;

    public ProtectorEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.addTag("tianjing_corrupt");
        this.addTag("tianjing_minion");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new BossLeashGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 8.0F, 1.2D, 1.4D));
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if(this.level().isClientSide) return;
        healTimer++;
        if(healTimer >= HEAL_INTERVAL){
            healTimer = 0;
            AABB box = this.getBoundingBox().inflate(12);
            this.level().getEntitiesOfClass(PathfinderMob.class, box,
                            mob -> mob != this && mob.isAlive()
                                    && mob.getTags().contains("tianjing_corrupt")
                                    && mob.getHealth() < mob.getMaxHealth())
                    .stream()
                    .min(Comparator
                            .comparingInt((PathfinderMob mob) -> mob.getTags().contains("tianjing_boss") ? 0
                                    : mob.getTags().contains("tianjing_elite") ? 1 : 2)
                            .thenComparingDouble(mob -> mob.getHealth() / mob.getMaxHealth()))
                    .ifPresent(mob -> mob.heal(Math.max(2.0F, mob.getMaxHealth() * 0.02F)));
        }
    }
}
