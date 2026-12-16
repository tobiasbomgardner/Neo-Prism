package net.weirdninja9.neo_prism;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.weirdninja9.neo_prism.config.ModConfigHandler;
import net.weirdninja9.neo_prism.entity.client.renders.projectiles.ShardLizardTailSpikeRenderer;
import net.weirdninja9.neo_prism.init.*;
import net.weirdninja9.neo_prism.entity.client.renders.effect_renders.FallingBlockRenderer;
import net.weirdninja9.neo_prism.entity.client.renders.mobs.*;
import net.weirdninja9.neo_prism.entity.client.renders.miniboss.ShardLizardCommanderRenderer;
import org.slf4j.Logger;

@Mod(NeoPrism.MOD_ID)
public class NeoPrism {
    public static final String MOD_ID = "neo_prism";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NeoPrism(FMLJavaModLoadingContext context) {
        final IEventBus bus = context.getModEventBus();
        NeoPrismEntities.register(bus);
        NeoPrismSpawnEggs.register(bus);
        NeoPrismItems.register(bus);
        NeoPrismInventoryTabs.register(bus);
        NeoPrismEffects.register(bus);
        NeoPrismSounds.register(bus);
        NeoPrismBlocks.register(bus);
        NeoPrismParticles.register(bus);
        NeoPrismProcessors.register(bus);
//        ModBlockEntities.register(bus);
//        ModStructures.register(bus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ModConfigHandler.CLIENT_SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ModConfigHandler.COMMON_SPEC);
        bus.addListener(this::setUp);
        bus.addListener(this::clientSetup);
        bus.addListener(this::complete);
        bus.addListener(this::onModConfigInit);
    }

    private void setUp(final FMLCommonSetupEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
        ItemProperties.register(
                NeoPrismItems.ALL.get("scale_plated_buckler").get(),
                new ResourceLocation("minecraft", "blocking"),
                (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
        );
    });}

    private void complete(final FMLLoadCompleteEvent event) {}

    private void onModConfigInit(final ModConfigEvent event) {
        ModConfig config = event.getConfig();
        if (config.getSpec() == ModConfigHandler.COMMON_SPEC) {
            ModConfigHandler.Common.Item item = ModConfigHandler.COMMON.items;
            updateItem(item);
        }
    }

    private void updateItem(ModConfigHandler.Common.Item itemConfig) {
        itemConfig.pLDurability = itemConfig.pLMaxDurability.get();
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_SCOUT.get(), ShardLizardScoutRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_CHARGER.get(), ShardLizardChargerRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_SLASHER.get(), ShardLizardSlasherRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_THRASHER.get(), ShardLizardThrasherRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_SPIKE_THROWER.get(), ShardLizardSpikeThrowerRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_TAIL_SPIKE.get(), ShardLizardTailSpikeRenderer::new);
            EntityRenderers.register(NeoPrismEntities.SHARD_LIZARD_COMMANDER.get(), ShardLizardCommanderRenderer::new);
            EntityRenderers.register(NeoPrismEntities.CAMERA_SHAKE_ENTITY.get(), NoopRenderer::new);
            EntityRenderers.register(NeoPrismEntities.FALLING_BLOCK_ENTITY.get(), FallingBlockRenderer::new);
        }
    }
}
