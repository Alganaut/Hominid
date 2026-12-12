package com.alganaut.hominid.network.serverbound;

import com.alganaut.hominid.Hominid;
import com.alganaut.hominid.registry.HominidAttachmentAttachmentTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ServerCapePacket(boolean shouldHaveCape) implements CustomPacketPayload {
    public static final Type<ServerCapePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Hominid.MODID, "client_cape_configuration"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ServerCapePacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            ServerCapePacket::shouldHaveCape,
            ServerCapePacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    // This is executed on the server. The player attachment is automatically synced to all clients when setData is called on the server.
    public static void execute(ServerCapePacket payload, IPayloadContext context) {
        Player playerEntity = context.player();

        //todo check if player is eligible for cape
        if (playerEntity.getServer() != null /*&& check if player is eligible for cape here!*/) {
            playerEntity.setData(HominidAttachmentAttachmentTypes.HAS_CONTRIBUTOR_CAPE, payload.shouldHaveCape);
        }
    }
}
