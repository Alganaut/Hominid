package com.alganaut.hominid;

import com.alganaut.hominid.network.serverbound.ServerCapePacket;
import com.alganaut.hominid.registry.*;
import com.alganaut.hominid.registry.event.HominidClientEvents;
import com.alganaut.hominid.registry.item.HominidItems;
import com.alganaut.hominid.registry.misc.HominidCreativeModeTab;
import com.mojang.logging.LogUtils;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.slf4j.Logger;

@Mod(Hominid.MODID)
public class Hominid {
    public static final String MODID = "hominid";

    private static final ResourceKey<CreativeModeTab> NO_DEFAULT_CREATIVE_TAB = null;

    public static final NonNullSupplier<Registrate> REGISTRATE = NonNullSupplier.lazy(
            () -> Registrate.create(MODID).defaultCreativeTab(NO_DEFAULT_CREATIVE_TAB));

    public static final Logger LOGGER = LogUtils.getLogger();

    public Hominid(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Elk_Hastiness");

        HominidBlocks.register();
        HominidItems.register(modEventBus);
        HominidEffects.register();
        HominidSounds.register();
        HominidEntityCreator.register();
        HominidClientEvents.register();
        HominidCreativeModeTab.register(modEventBus);
        HominidAttachmentTypes.register(modEventBus);

        modEventBus.addListener(this::registerPackets);
        modEventBus.addListener(this::onConfigReloaded);

        NeoForge.EVENT_BUS.addListener(this::onClientJoin);


        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.Common.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.Client.SPEC);

        if(FMLEnvironment.dist.isClient()) {
            registerMenus(modContainer);
        }
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public void registerPackets(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1.0.0").optional();

        registrar.playToServer(ServerCapePacket.TYPE, ServerCapePacket.STREAM_CODEC, ServerCapePacket::execute);
    }

    //We always want to sync the clients cape configuration to the server
    public void onClientJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        boolean capeConfig = Config.Client.CONTRIBUTOR_CAPE.get();
        PacketDistributor.sendToServer(new ServerCapePacket(capeConfig));
    }

    public void onConfigReloaded(ModConfigEvent.Reloading event) {
        if (event.getConfig().getModId().equals(MODID) && Minecraft.getInstance().level != null) {
            boolean capeConfig = Config.Client.CONTRIBUTOR_CAPE.get();
            PacketDistributor.sendToServer(new ServerCapePacket(capeConfig));
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void registerMenus(ModContainer modContainer) {
        // If we're on the Client, we register the NeoForge in-game configuration screen
        modContainer.registerExtensionPoint(IConfigScreenFactory.class,
                (mc, parent) -> new ConfigurationScreen(modContainer, parent));
    }
}
