package net.weirdninja9.neo_prism.util;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class EquipmentHelper {

    /**
     * Counts how many armor pieces of a specific {@link ArmorMaterial} an entity is currently wearing.
     *
     * @param entity   The player or living entity to check
     * @param material The armor material to match (e.g., ModArmorMaterials.LIZARD_SCALE)
     * @return Number of equipped pieces matching the material (0 to 4)
     */
    public static int getEquippedArmorCount(LivingEntity entity, ArmorMaterial material) {
        if (entity == null || material == null) return 0;
        int count = 0;
        for (ItemStack armor : entity.getArmorSlots()) {
            if (armor.getItem() instanceof ArmorItem armorItem && armorItem.getMaterial() == material) {
                count++;
            }
        }
        return count;
    }

    /**
     * Checks if the entity is wearing a full 4-piece armor set of the given {@link ArmorMaterial}.
     *
     * @param entity   The player or living entity to check
     * @param material The armor material to match
     * @return True if all 4 armor slots match the material
     */
    public static boolean hasFullArmorSet(LivingEntity entity, ArmorMaterial material) {
        return getEquippedArmorCount(entity, material) >= 4;
    }

    /**
     * Checks if the entity is holding a specific {@link Item} in either their main hand or off-hand.
     *
     * @param entity The player or living entity to check
     * @param item   The item to check for
     * @return True if held in main hand or off-hand
     */
    public static boolean isHoldingItem(LivingEntity entity, Item item) {
        if (entity == null || item == null) return false;
        return entity.getMainHandItem().is(item) || entity.getOffhandItem().is(item);
    }
}