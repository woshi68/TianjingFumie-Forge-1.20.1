package com.Woshi68.TianjingFumie.world.pollution;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;

public class WorldPollutionData extends SavedData {
    public int totalPollution = 0;
    private static final int DECAY_PER_TICK = 1;
    private static final int MAX_POLLUTION = 200000;


    public int getPollutionValue() {
        return totalPollution;
    }

    public void setPollutionValue(int value) {
        this.totalPollution = Math.max(0, value);
        this.setDirty();
    }

    public static WorldPollutionData get(Level level) {
        if (level.isClientSide()) return null;
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                WorldPollutionData::load,
                WorldPollutionData::new,
                "world_pollution_data"
        );
    }

    public static WorldPollutionData load(CompoundTag tag) {
        WorldPollutionData data = new WorldPollutionData();
        data.totalPollution = tag.getInt("total_pollution");
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putInt("total_pollution", totalPollution);
        return tag;
    }

    public void addPollution(int value) {
        totalPollution = Math.min(totalPollution + value, MAX_POLLUTION);
        this.setDirty();
    }

    public void tickDecay() {
        if (totalPollution > 0) {
            totalPollution = Math.max(0, totalPollution - DECAY_PER_TICK);
            this.setDirty();
        }
    }

    public PollutionTier getPollutionTier() {
        if (totalPollution < 2000) return PollutionTier.CLEAN;
        if (totalPollution < 10000) return PollutionTier.LIGHT;
        if (totalPollution < 50000) return PollutionTier.MEDIUM;
        if (totalPollution < 100000) return PollutionTier.HEAVY;
        return PollutionTier.DISASTER;
    }
}