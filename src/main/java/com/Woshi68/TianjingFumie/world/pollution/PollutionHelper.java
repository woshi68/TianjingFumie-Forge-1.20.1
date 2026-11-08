package com.Woshi68.TianjingFumie.world.pollution;
import net.minecraft.world.level.Level;

public class PollutionHelper {
    public static void addDevourerPollution(Level level) {
        WorldPollutionData data = WorldPollutionData.get(level);
        if(data != null) data.addPollution(120);
    }
    public static void addPriestPollution(Level level) {
        WorldPollutionData data = WorldPollutionData.get(level);
        if(data != null) data.addPollution(140);
    }
    public static void addMessengerPollution(Level level) {
        WorldPollutionData data = WorldPollutionData.get(level);
    }
}