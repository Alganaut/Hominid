package com.alganaut.hominid.network.serverbound;

import com.alganaut.hominid.Hominid;
import com.alganaut.hominid.registry.HominidAttachmentTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Arrays;
import java.util.UUID;

public record ServerCapePacket(boolean shouldHaveCape) implements CustomPacketPayload {
    public final static UUID[] CONTRIBUTORS = new UUID[]{
            UUID.fromString("ee94b4c9-2220-44d6-9384-92886a88003b"), //tunefulturnip
            UUID.fromString("03ee2ab2-7ef5-4234-9747-1856742dae3a"), //Alganaut
            UUID.fromString("c0678788-c88a-43b5-93d2-985dfaf45da3"), //FishStacks
            UUID.fromString("d44f4c22-d19f-4402-ab94-18798ec4aa44"), //darksonic300
            UUID.fromString("f8efc0cc-3f30-45b1-96c7-cf2880992e8e"), //TheFluffyCart55
            UUID.fromString("f7ae9188-bbb1-4595-827c-fefd3a12da9a"), //Drodi
            UUID.fromString("2cb92e6d-1927-4ca6-84d4-d46f693a7b39"), //Slime
            UUID.fromString("452d1e5d-f1ad-4c69-82f3-d9c29299ab19"), //Cassidy
    };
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
        if (playerEntity.getServer() != null && Arrays.asList(CONTRIBUTORS).contains(playerEntity.getUUID())) {
            playerEntity.setData(HominidAttachmentTypes.HAS_CONTRIBUTOR_CAPE, payload.shouldHaveCape);
        }
        else {
            playerEntity.setData(HominidAttachmentTypes.HAS_CONTRIBUTOR_CAPE, false);
        }
    }
}
