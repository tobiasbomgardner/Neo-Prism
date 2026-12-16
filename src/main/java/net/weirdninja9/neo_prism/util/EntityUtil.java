package net.weirdninja9.neo_prism.util;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

public class EntityUtil {
    public static final UUID HEALTH_MULT_UUID = UUID.fromString("9513569b-57b6-41f5-814e-bdc49b92800f");
    public static final UUID DAMAGE_MULT_UUID = UUID.fromString("3b8e4c12-9a41-4d7e-8c23-1f6a89b0e412");

    public static void applyHealthMultiplier(LivingEntity livingEntity, double healthMultiplier) {
        if (livingEntity.level().isClientSide) return;
        AttributeInstance maxHp = livingEntity.getAttribute(Attributes.MAX_HEALTH);
        if (maxHp == null) return;
        if (livingEntity.getHealth() != livingEntity.getMaxHealth() || (livingEntity.getHealth() != livingEntity.getMaxHealth() && livingEntity.getHealth() != maxHp.getBaseValue()))
            return;
        if (maxHp.getModifier(HEALTH_MULT_UUID) != null) {
            maxHp.removeModifier(HEALTH_MULT_UUID);
        }
        double amount = healthMultiplier - 1.0;
        if (amount != 0.0) {
            AttributeModifier modifier = new AttributeModifier(
                    HEALTH_MULT_UUID,
                    "config_health_multiplier",
                    amount,
                    AttributeModifier.Operation.MULTIPLY_TOTAL
            );
            maxHp.addPermanentModifier(modifier);
            livingEntity.setHealth(livingEntity.getMaxHealth());
        }

        livingEntity.setHealth(Math.min(livingEntity.getHealth(), livingEntity.getMaxHealth()));
    }

    public static void applyDamageMultiplier(LivingEntity livingEntity, double damageMultiplier) {
        if (livingEntity.level().isClientSide) return;
        AttributeInstance attackDmg = livingEntity.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attackDmg == null) return;

        if (attackDmg.getModifier(DAMAGE_MULT_UUID) != null) {
            attackDmg.removeModifier(DAMAGE_MULT_UUID);
        }
        double amount = damageMultiplier - 1.0;
        if (amount != 0.0) {
            attackDmg.addPermanentModifier(new AttributeModifier(
                    DAMAGE_MULT_UUID, "config_damage_multiplier", amount, AttributeModifier.Operation.MULTIPLY_TOTAL
            ));
        }
    }

    public static void applyStackingEffect(LivingEntity target, MobEffect effect, int durationTicks, int maxAmplifier) {
        MobEffectInstance existing = target.getEffect(effect);
        int nextAmplifier = (existing != null) ? Math.min(existing.getAmplifier() + 1, maxAmplifier) : 0;
        target.addEffect(new MobEffectInstance(effect, durationTicks, nextAmplifier));
    }

    /**
     * Launches an entity forward in the direction they are currently looking, syncing velocity to clients.
     *
     * @param entity          The entity to launch
     * @param horizontalSpeed Forward horizontal speed multiplier
     * @param verticalBoost   Upward Y velocity added to the dash
     */
    public static void dashForward(LivingEntity entity, double horizontalSpeed, double verticalBoost) {
        Vec3 look = entity.getLookAngle();
        Vec3 horizontal = new Vec3(look.x, 0.0, look.z);
        if (horizontal.lengthSqr() > 1.0E-7) {
            horizontal = horizontal.normalize().scale(horizontalSpeed);
        }
        entity.setDeltaMovement(horizontal.x, verticalBoost, horizontal.z);
        entity.hurtMarked = true;
    }

    /**
     * Damages and knocks back all non-allied living entities within a spherical radius around {@code center}.
     *
     * @param level             The current world level
     * @param attacker          The entity triggering the shockwave (excluded from damage)
     * @param center            Center position of the AoE
     * @param radius            Radius in blocks
     * @param damage            Amount of damage dealt
     * @param knockbackStrength Horizontal knockback force
     */
    public static void triggerAoEShockwave(Level level, LivingEntity attacker, Vec3 center, double radius, float damage, double knockbackStrength) {
        AABB area = AABB.ofSize(center, radius * 2.0, radius * 2.0, radius * 2.0);
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != attacker && entity.isAlive() && !entity.isAlliedTo(attacker));

        DamageSource source = (attacker instanceof Player player)
                ? level.damageSources().playerAttack(player)
                : level.damageSources().mobAttack(attacker);

        for (LivingEntity target : targets) {
            if (MathUtils.distanceToVec(center, target.position()) <= radius) {
                target.hurt(source, damage);
                Vec3 pushDir = MathUtils.getHorizontalDirection(center, target.position());
                target.knockback(knockbackStrength, -pushDir.x, -pushDir.z);
            }
        }
    }
}