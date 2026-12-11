package net.weirdninja9.neo_prism.mixin;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.weirdninja9.neo_prism.init.NeoPrismEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow
    public abstract boolean hasEffect(MobEffect effect);

    @Redirect(
            method = "hurt",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z"
            )
    )
    private boolean redirectFireResistanceCheck(LivingEntity instance, MobEffect effect) {
        if (effect == MobEffects.FIRE_RESISTANCE && instance.hasEffect(NeoPrismEffects.FIRE_WEAKNESS.get())) {
            return false;
        }
        return instance.hasEffect(effect);
    }
}