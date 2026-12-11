package net.weirdninja9.neo_prism.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.effects.FireWeaknessEffect;
import net.weirdninja9.neo_prism.effects.ParalysisEffect;

public class NeoPrismEffects {
    public static final DeferredRegister<MobEffect> EFFECTS;
    public static final RegistryObject<MobEffect> PARALYSIS;
    public static final RegistryObject<MobEffect> FIRE_WEAKNESS;

    static {
        EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, NeoPrism.MOD_ID);
        PARALYSIS = EFFECTS.register("paralysis", ParalysisEffect::new);
        FIRE_WEAKNESS = EFFECTS.register("fire_weakness", FireWeaknessEffect::new);
    }

    public static void register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
    }
}