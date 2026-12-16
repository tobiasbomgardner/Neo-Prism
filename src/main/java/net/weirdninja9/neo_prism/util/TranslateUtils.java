package net.weirdninja9.neo_prism.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.weirdninja9.neo_prism.NeoPrism;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class TranslateUtils {
    public static Component simpleText(String namespace, String prefix, @NotNull String key, ChatFormatting format, String suffix, @Nullable Object... args) {
        if (args == null) args = new Object[0];

        if (namespace == null) namespace = NeoPrism.MOD_ID;
        String finalPrefix = prefix + namespace;
        key = subDescriptionId(key);
        MutableComponent component = Component.translatable(finalPrefix + key + suffix, args);
        if (format != null) component.withStyle(format);
        return component;
    }

    public static Component simpleConfigText(String key, ChatFormatting format, @Nullable Object... args) {
        return simpleText(NeoPrism.MOD_ID, "config.", key, format, "", args);
    }

    public static String subDescriptionId(@NotNull String descriptionId) {
        int i = descriptionId.lastIndexOf(".");
        if (i == -1) return descriptionId;
        return descriptionId.substring(i + 1);
    }

    /**
     * Builds a formatted tooltip translation component ("tooltip.neo_prism.<key>").
     */
    public static Component simpleTooltipText(String key, @Nullable ChatFormatting format, @Nullable Object... args) {
        return simpleText(NeoPrism.MOD_ID, "tooltip.", "." + subDescriptionId(key), format, "", args);
    }

    /**
     * Builds a formatted mob effect translation component ("effect.neo_prism.<key>").
     */
    public static Component simpleEffectText(String key, @Nullable ChatFormatting format) {
        return simpleText(NeoPrism.MOD_ID, "effect.", "." + subDescriptionId(key), format, "");
    }

    /**
     * Joins two components together with a formatted separator string between them.
     */
    public static MutableComponent mergeWithSeparator(Component first, String separator, Component second, @Nullable ChatFormatting sepColor) {
        MutableComponent sepComp = Component.literal(separator);
        if (sepColor != null) {
            sepComp.withStyle(sepColor);
        }
        return first.copy().append(sepComp).append(second);
    }
}