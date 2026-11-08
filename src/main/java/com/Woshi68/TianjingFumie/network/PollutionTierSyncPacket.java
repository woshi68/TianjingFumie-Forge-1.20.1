package com.Woshi68.TianjingFumie.network;

import com.Woshi68.TianjingFumie.world.pollution.PollutionTier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class PollutionTierSyncPacket {
    private final PollutionTier tier;

    public PollutionTierSyncPacket(PollutionTier tier) {
        this.tier = tier;
    }

    public static void encode(PollutionTierSyncPacket packet, FriendlyByteBuf buffer) {
        buffer.writeEnum(packet.tier);
    }

    public static PollutionTierSyncPacket decode(FriendlyByteBuf buffer) {
        return new PollutionTierSyncPacket(buffer.readEnum(PollutionTier.class));
    }

    public static void handle(PollutionTierSyncPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(
                Dist.CLIENT,
                () -> () -> com.Woshi68.TianjingFumie.client.ClientPollutionState.setTier(packet.tier)
        ));
        context.setPacketHandled(true);
    }
}
