package com.Woshi68.TianjingFumie.world.pollution;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.damage.DamageHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID)
public class PollutionTickEvent {

    @SubscribeEvent
    public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        var server = event.getServer();
        var overworld = server.overworld();
        WorldPollutionData pollutionData = WorldPollutionData.get(overworld);
        if (pollutionData == null) return;

        if (!hasLivingBoss(server)) {
            pollutionData.tickDecay();
        }

        if (pollutionData.getPollutionValue() >= 200000) {
            overworld.getAllEntities().forEach(entity -> {
                if (!(entity instanceof LivingEntity living) || !living.isAlive()) {
                    return;
                }

                boolean takeDamage = living instanceof Player
                        || living instanceof Animal
                        || living instanceof Villager
                        || living instanceof IronGolem
                        || living instanceof WanderingTrader;

                if (takeDamage && living.tickCount % 20 == 0) {
                    living.hurt(DamageHelper.pollutionDamage(living), 2.0F);
                }
            });
        }
    }

    private static boolean hasLivingBoss(net.minecraft.server.MinecraftServer server) {
        for (ServerLevel level : server.getAllLevels()) {
            for (Entity entity : level.getAllEntities()) {
                if (entity instanceof Mob mob && mob.isAlive()
                        && mob.getTags().contains("tianjing_boss")) {
                    return true;
                }
            }
        }
        return false;
    }
}