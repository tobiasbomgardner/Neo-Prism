package net.weirdninja9.neo_prism.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.particle.options.ShockwaveParticleOptions;

public class NeoPrismParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES_TYPES;
    public static final RegistryObject<SimpleParticleType> FLAME;
    public static final RegistryObject<SimpleParticleType> SOUL_FLAME;
    public static final RegistryObject<ParticleType<ShockwaveParticleOptions>> SHOCKWAVE;

    static {
        PARTICLES_TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, NeoPrism.MOD_ID);
        FLAME = PARTICLES_TYPES.register("flame", () -> new SimpleParticleType(true));
        SOUL_FLAME = PARTICLES_TYPES.register("soul_flame", () -> new SimpleParticleType(true));
        SHOCKWAVE = PARTICLES_TYPES.register("shockwave", () -> new ParticleType<>(false, ShockwaveParticleOptions.DESERIALIZER) {
            @Override
            public Codec<ShockwaveParticleOptions> codec() {
                return ShockwaveParticleOptions.CODEC;
            }
        });
    }

    public static void register(IEventBus eventBus) {
        PARTICLES_TYPES.register(eventBus);
    }
}