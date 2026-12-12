package com.alganaut.hominid.registry;

import com.alganaut.hominid.Hominid;
import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class HominidAttachmentAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Hominid.MODID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> HAS_CONTRIBUTOR_CAPE = ATTACHMENT_TYPES.register("has_contributor_cape", () -> AttachmentType.builder(()->false).sync(ByteBufCodecs.BOOL).serialize(Codec.BOOL).copyOnDeath().build());

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
