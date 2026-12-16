package net.weirdninja9.neo_prism.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public class NBTHelper {

    /**
     * Safely reads an integer tag from an {@link ItemStack}, returning {@code defaultValue} if missing.
     */
    public static int getInt(ItemStack stack, String key, int defaultValue) {
        CompoundTag tag = stack.getTag();
        return (tag != null && tag.contains(key)) ? tag.getInt(key) : defaultValue;
    }

    /**
     * Safely writes an integer tag to an {@link ItemStack}.
     */
    public static void setInt(ItemStack stack, String key, int value) {
        stack.getOrCreateTag().putInt(key, value);
    }

    /**
     * Increments or decrements an integer tag on an {@link ItemStack}, clamping the result between {@code min} and {@code max}.
     *
     * @return The updated integer value after clamping
     */
    public static int modifyInt(ItemStack stack, String key, int delta, int min, int max) {
        int current = getInt(stack, key, min);
        int updated = Math.max(min, Math.min(max, current + delta));
        setInt(stack, key, updated);
        return updated;
    }

    /**
     * Safely reads a boolean tag from an {@link ItemStack}, returning {@code defaultValue} if missing.
     */
    public static boolean getBoolean(ItemStack stack, String key, boolean defaultValue) {
        CompoundTag tag = stack.getTag();
        return (tag != null && tag.contains(key)) ? tag.getBoolean(key) : defaultValue;
    }

    /**
     * Safely writes a boolean tag to an {@link ItemStack}.
     */
    public static void setBoolean(ItemStack stack, String key, boolean value) {
        stack.getOrCreateTag().putBoolean(key, value);
    }
}