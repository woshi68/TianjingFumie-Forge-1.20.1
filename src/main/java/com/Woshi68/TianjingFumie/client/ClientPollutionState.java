package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.world.pollution.PollutionTier;

public final class ClientPollutionState {
    private static PollutionTier tier = PollutionTier.CLEAN;

    private ClientPollutionState() {
    }

    public static PollutionTier getTier() {
        return tier;
    }

    public static void setTier(PollutionTier newTier) {
        tier = newTier;
    }
}
