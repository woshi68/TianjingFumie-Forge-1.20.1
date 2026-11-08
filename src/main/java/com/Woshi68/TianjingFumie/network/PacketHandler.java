package com.Woshi68.TianjingFumie.network;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class PacketHandler {
    private static final String PROTOCOL_VER = "1";
    public static final SimpleChannel NETWORK = NetworkRegistry.ChannelBuilder
            .named(ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "main_channel"))
            .networkProtocolVersion(() -> PROTOCOL_VER)
            .clientAcceptedVersions(PROTOCOL_VER::equals)
            .serverAcceptedVersions(PROTOCOL_VER::equals)
            .simpleChannel();

    public static void registerPackets() {
        NETWORK.registerMessage(0,
                PlayerEatenPacket.class,
                PlayerEatenPacket::encode,
                PlayerEatenPacket::decode,
                PlayerEatenPacket::handle);

        NETWORK.registerMessage(1,
                BossHeartBeatPacket.class,
                BossHeartBeatPacket::encode,
                BossHeartBeatPacket::decode,
                BossHeartBeatPacket::handle);

        NETWORK.registerMessage(2,
                PollutionTierSyncPacket.class,
                PollutionTierSyncPacket::encode,
                PollutionTierSyncPacket::decode,
                PollutionTierSyncPacket::handle);

        NETWORK.registerMessage(3,
                SealReleaseShakePacket.class,
                SealReleaseShakePacket::encode,
                SealReleaseShakePacket::decode,
                SealReleaseShakePacket::handle);
    }

    public static void sendToPlayer(Player player, Object packet) {
        if(player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            NETWORK.send(PacketDistributor.PLAYER.with(() -> serverPlayer), packet);
        }
    }
}