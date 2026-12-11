package net.weirdninja9.neo_prism.effects;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.init.NeoPrismEffects;

@Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class FireWeaknessEffect extends MobEffect {
    public FireWeaknessEffect() {
        super(MobEffectCategory.HARMFUL, 0xD94E1F);
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (!event.getSource().is(DamageTypeTags.IS_FIRE)) return;

        LivingEntity target = event.getEntity();
        MobEffectInstance weakness = target.getEffect(NeoPrismEffects.FIRE_WEAKNESS.get());
        if (weakness == null) return; // Do nothing if entity doesn't have Fire Weakness

        MobEffectInstance resistance = target.getEffect(MobEffects.FIRE_RESISTANCE);

        // Convert 0-based amplifiers to 1-based levels
        int weaknessLevel = weakness.getAmplifier() + 1;
        int resistanceLevel = resistance != null ? (resistance.getAmplifier() + 1) : 0;

        int netLevel = weaknessLevel - resistanceLevel;

        if (netLevel > 0) {
            // Fire Weakness wins: +25% fire damage per net level
            float multiplier = 1.0f + (netLevel * 0.25f);
            event.setAmount(event.getAmount() * multiplier);
        } else if (netLevel < 0) {
            // Fire Resistance wins: cancel fire damage completely
            event.setCanceled(true);
        }
        // If netLevel == 0: they cancel out completely (normal 1.0x fire damage)
    }
}