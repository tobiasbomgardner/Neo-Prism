package net.weirdninja9.neo_prism.event;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.entity.entities.mobs.shardlizards.ShardLizardScout;
import net.weirdninja9.neo_prism.init.NeoPrismItems;
import net.weirdninja9.neo_prism.item.ModArmorMaterials;

@Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onShieldBlock(ShieldBlockEvent event) {
        LivingEntity defender = event.getEntity();
        ItemStack activeItem = defender.getUseItem();

        if (activeItem.is(NeoPrismItems.ALL.get("scale_plated_buckler").get())) {
            DamageSource source = event.getDamageSource();

            // Projectiles are 100% blocked, with a 50% chance to deflect with 0 durability cost
            if (source.getDirectEntity() instanceof Projectile) {
                if (defender.getRandom().nextFloat() < 0.50F) {
                    event.setShieldTakesDamage(false);
                    defender.level().playSound(null, defender.blockPosition(),
                            SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.4F, 2.0F);
                }
                return;
            }

            // Melee / Non-projectile damage: block 80% instead of 100%
            float originalDamage = event.getOriginalBlockedDamage();
            event.setBlockedDamage(originalDamage * 0.80F);
        }
    }

    @SubscribeEvent
    public static void onScoutTarget(LivingChangeTargetEvent event) {
        // Check if the attack is a Shard Lizard Scout and its target is a Player
        if (event.getEntity() instanceof ShardLizardScout scout && event.getNewTarget() instanceof Player player) {

            // Don't cancel aggro if the Player recently attacked this scout
            if (scout.getLastHurtByMob() == player) return;

            // Count how many pieces of Lizard Scale Armor the Player is wearing
            int scaleArmorPieces = 0;
            for (ItemStack armor : player.getArmorSlots()) {
                if (armor.getItem() instanceof ArmorItem armorItem && armorItem.getMaterial() == ModArmorMaterials.LIZARD_SCALE) {
                    scaleArmorPieces++;
                }
            }

            boolean holdingBuckler = player.getOffhandItem().is(NeoPrismItems.ALL.get("scale_plated_buckler").get())
                    || player.getMainHandItem().is(NeoPrismItems.ALL.get("scale_plated_buckler").get());

            // Ignore player if wearing 4 pieces, OR 2+ pieces while holding the Buckler
            if (scaleArmorPieces >= 4 || (holdingBuckler && scaleArmorPieces >= 2)) {
                event.setCanceled(true);
            }
        }
    }
}