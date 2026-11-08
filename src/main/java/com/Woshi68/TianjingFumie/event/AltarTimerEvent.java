package com.Woshi68.TianjingFumie.event;

import com.Woshi68.TianjingFumie.block.HeavenAltarBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = "tianjingfumie_mod")
public class AltarTimerEvent {
    private static final Map<ResourceKey<Level>, Map<BlockPos, Integer>> ALTAR_TIMERS = new HashMap<>();

    public static void registerAltar(ResourceKey<Level> dim, BlockPos pos, int tickCount) {
        ALTAR_TIMERS.computeIfAbsent(dim, k -> new HashMap<>()).put(pos, tickCount);
    }

    @SubscribeEvent
    public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Level overworld = event.getServer().overworld();

        var dimIter = ALTAR_TIMERS.entrySet().iterator();
        while (dimIter.hasNext()) {
            var dimEntry = dimIter.next();
            ResourceKey<Level> dimKey = dimEntry.getKey();
            Map<BlockPos, Integer> posMap = dimEntry.getValue();
            Level targetLevel = overworld.getServer().getLevel(dimKey);
            if (targetLevel == null) {
                dimIter.remove();
                continue;
            }

            var posIter = posMap.entrySet().iterator();
            while (posIter.hasNext()) {
                var posEntry = posIter.next();
                BlockPos altarPos = posEntry.getKey();
                int remain = posEntry.getValue() - 1;

                if (remain <= 0) {
                    BlockState state = targetLevel.getBlockState(altarPos);
                    if (state.getBlock() instanceof HeavenAltarBlock) {
                        targetLevel.setBlock(altarPos, state.setValue(HeavenAltarBlock.ACTIVATED, false), 3);
                    }
                    posIter.remove();
                } else {
                    posEntry.setValue(remain);
                }
            }
            if (posMap.isEmpty()) dimIter.remove();
        }
    }
}