package net.weirdninja9.neo_prism.event;

import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.entity.client.ModModelLayers;
import net.weirdninja9.neo_prism.entity.client.models.miniboss.ShardLizardCommanderModel;
import net.weirdninja9.neo_prism.entity.client.models.mobs.*;
import net.weirdninja9.neo_prism.entity.client.models.projectiles.ShardLizardTailSpikeModel;
import net.weirdninja9.neo_prism.entity.effects.CameraShakeEntity;
import net.weirdninja9.neo_prism.init.NeoPrismEffects;
import net.weirdninja9.neo_prism.init.NeoPrismParticles;
import net.weirdninja9.neo_prism.particle.FlameParticle;
import net.weirdninja9.neo_prism.particle.ShockwaveParticle;
import net.weirdninja9.neo_prism.particle.SoulFlameParticle;

import java.util.List;

public class ModClientEvents {
    private static final String PARALYSIS_LOCK_YAW_KEY = "neo_prism_paralysis_lock_yaw";
    private static final String PARALYSIS_LOCK_PITCH_KEY = "neo_prism_paralysis_lock_pitch";

    @Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBuss {

        @SubscribeEvent
        public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
            event.registerSpriteSet(NeoPrismParticles.FLAME.get(), FlameParticle.Provider::new);
            event.registerSpriteSet(NeoPrismParticles.SOUL_FLAME.get(), SoulFlameParticle.Provider::new);
            event.registerSpriteSet(NeoPrismParticles.SHOCKWAVE.get(), ShockwaveParticle.Provider::new);
        }

        @SubscribeEvent
        public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_SCOUT_LAYER, ShardLizardScoutModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_CHARGER_LAYER, ShardLizardChargerModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_SLASHER_LAYER, ShardLizardSlasherModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_THRASHER_LAYER, ShardLizardThrasherModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_SPIKE_THROWER_LAYER, ShardLizardSpikeThrowerModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_TAIL_SPIKE_LAYER, ShardLizardTailSpikeModel::createBodyLayer);
            event.registerLayerDefinition(ModModelLayers.SHARD_LIZARD_COMMANDER_LAYER, ShardLizardCommanderModel::createBodyLayer);
        }
    }

    @Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeBuss {
        @SubscribeEvent
        public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            if (player == null || mc.level == null || mc.isPaused()) return;

            float delta = (float) event.getPartialTick();
            float totalShake = 0.0f;

            // Find all active CameraShakeEntities near the player and sum their shake strength
            List<CameraShakeEntity> shakes = mc.level.getEntitiesOfClass(
                    CameraShakeEntity.class,
                    player.getBoundingBox().inflate(64.0d)
            );
            for (CameraShakeEntity shake : shakes) {
                totalShake += shake.getShakeAmount(player, delta);
            }

            if (totalShake > 0.001f) {
                // Cap max shake so overlapping shakes don't flip the camera upside down
                totalShake = Math.min(totalShake, 4.0f);
                float ticks = player.tickCount + delta;

                // Smooth high-frequency camera tremor across Pitch, Yaw, and Roll
                event.setPitch(event.getPitch() + totalShake * Mth.cos(ticks * 3.1f) * 1.5f);
                event.setYaw(event.getYaw() + totalShake * Mth.sin(ticks * 2.7f) * 1.5f);
                event.setRoll(event.getRoll() + totalShake * Mth.cos(ticks * 3.5f) * 2.0f);
            }
        }

        @SubscribeEvent
        public static void applyParalysisFovModifier(ViewportEvent.ComputeFov event) {
            Player player = Minecraft.getInstance().player;
            if (player != null && player.hasEffect(NeoPrismEffects.PARALYSIS.get())) {
                event.setFOV(event.getFOV() * 0.85D);
            }
        }

        @SubscribeEvent
        public static void lockParalysisCamera(ViewportEvent.ComputeCameraAngles event) {
            Player player = Minecraft.getInstance().player;
            if (player == null || !player.hasEffect(NeoPrismEffects.PARALYSIS.get())) {
                return;
            }

            CompoundTag persistentData = player.getPersistentData();
            if (!persistentData.contains(PARALYSIS_LOCK_YAW_KEY) || !persistentData.contains(PARALYSIS_LOCK_PITCH_KEY)) {
                return;
            }

            event.setYaw(persistentData.getFloat(PARALYSIS_LOCK_YAW_KEY));
            event.setPitch(persistentData.getFloat(PARALYSIS_LOCK_PITCH_KEY));
        }
    }
}
