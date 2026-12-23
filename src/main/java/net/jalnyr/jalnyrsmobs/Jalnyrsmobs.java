package net.jalnyr.jalnyrsmobs;

import com.mojang.logging.LogUtils;
import net.jalnyr.jalnyrsmobs.blocks.ModBlocks;
import net.jalnyr.jalnyrsmobs.blocks.entity.ModBlockEntities;
import net.jalnyr.jalnyrsmobs.entity.ModEntities;
import net.jalnyr.jalnyrsmobs.entity.client.*;
import net.jalnyr.jalnyrsmobs.entity.custom.DrugdBruteEntity;
import net.jalnyr.jalnyrsmobs.item.ModCreativeModeTabs;
import net.jalnyr.jalnyrsmobs.item.ModItems;
import net.jalnyr.jalnyrsmobs.message.MessageMusic;
import net.jalnyr.jalnyrsmobs.sound.ModSounds;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.DeferredRegister;
import org.slf4j.Logger;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(Jalnyrsmobs.MOD_ID)
public class Jalnyrsmobs
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "jalnyrsmobs";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final SimpleChannel NETWORK_WRAPPER;
    private static final String PROTOCOL_VERSION = Integer.toString(1);
    private static int packetsRegistered;
    static {
        NetworkRegistry.ChannelBuilder channel = NetworkRegistry.ChannelBuilder.named(new ResourceLocation(MOD_ID, "main_channel"));
        String version = PROTOCOL_VERSION;
        version.getClass();
        channel = channel.clientAcceptedVersions(version::equals);
        version = PROTOCOL_VERSION;
        version.getClass();
        NETWORK_WRAPPER = channel.serverAcceptedVersions(version::equals).networkProtocolVersion(() -> {
            return PROTOCOL_VERSION;
        }).simpleChannel();
    }

    public Jalnyrsmobs(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::setup);
        ModBlockEntities.register(modEventBus);
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
        ModEntities.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModSounds.register(modEventBus);
        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            EntityRenderers.register(ModEntities.CORRUPTED_GUARD.get(), CorruptedGuardRenderer::new);
            EntityRenderers.register(ModEntities.DRUGD.get(), DrugdRenderer::new);
            EntityRenderers.register(ModEntities.DRUGD_BRUTE.get(), DrugdBruteRenderer::new);
            EntityRenderers.register(ModEntities.DRUGD_MAGICAN.get(), DrugdMagicanRenderer::new);
            EntityRenderers.register(ModEntities.DRUGD_MASTER.get(), DrugdMasterRenderer::new);
            EntityRenderers.register(ModEntities.FALLEN_EYE.get(), FallenEyeRenderer::new);
        }
    }
    private void setup(final FMLCommonSetupEvent event) {
        NETWORK_WRAPPER.registerMessage(packetsRegistered++, MessageMusic.class, MessageMusic::write, MessageMusic::read, MessageMusic.Handler::onMessage);
    }


}
