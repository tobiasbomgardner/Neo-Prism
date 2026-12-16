package net.weirdninja9.neo_prism.util;

import net.minecraftforge.common.ForgeConfigSpec;
import net.weirdninja9.neo_prism.NeoPrism;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class ConfigUtils {
    private static boolean isStringNull(@Nullable String aPossiblyNullString) {
        return aPossiblyNullString == null || aPossiblyNullString.isEmpty();
    }
    private static <T> boolean isNull(@Nullable T aPossiblyNullSomething) {
        return aPossiblyNullSomething == null;
    }
    private static boolean isBuilderNull(@Nullable final ForgeConfigSpec.Builder aPossiblyNullBuilder) {
        return isNull(aPossiblyNullBuilder);
    }
    private static boolean isACommentNull(@Nullable String... commentsWithAPossiblyNullComment) {
        if (commentsWithAPossiblyNullComment != null) {
            return Arrays.stream(commentsWithAPossiblyNullComment).anyMatch(String::isEmpty);
        } else {
            return true;
        }
    }

    public static ForgeConfigSpec.BooleanValue booleanConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, boolean defaultValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }

        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }

        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }
        
        if (isStringNull(translationKey)) {
            return builder.comment(comments).define(optionName, defaultValue);
        } else {
            return builder.comment(comments).translation(translationKey).define(optionName, defaultValue);
        }
    }
    public static ForgeConfigSpec.DoubleValue doubleConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, double defaultValue, double minValue, double maxValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }

        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }

        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }

        if (isStringNull(translationKey)) {
            return builder.comment(comments).defineInRange(optionName, defaultValue, minValue, maxValue);
        } else {
            return builder.comment(comments).translation(translationKey).defineInRange(optionName, defaultValue, minValue, maxValue);
        }
    }
    public static ForgeConfigSpec.IntValue intConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, int defaultValue, int minValue, int maxValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }

        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }

        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }

        if (isStringNull(translationKey)) {
            return builder.comment(comments).defineInRange(optionName, defaultValue, minValue, maxValue);
        } else {
            return builder.comment(comments).translation(translationKey).defineInRange(optionName, defaultValue, minValue, maxValue);
        }
    }
    public static ForgeConfigSpec.LongValue longConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, long defaultValue, long minValue, long maxValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }

        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }

        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }

        if (isStringNull(translationKey)) {
            return builder.comment(comments).defineInRange(optionName, defaultValue, minValue, maxValue);
        } else {
            return builder.comment(comments).translation(translationKey).defineInRange(optionName, defaultValue, minValue, maxValue);
        }
    }
    public static <V extends Enum<V>> ForgeConfigSpec.EnumValue<V> simpleEnumConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, V defaultValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }
        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }
        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }
        
        if (isStringNull(translationKey)) {
            return builder.comment(comments).defineEnum(optionName, defaultValue);
        } else {
            return builder.comment(comments).translation(translationKey).defineEnum(optionName, defaultValue);
        }
    }
    public static <T> ForgeConfigSpec.ConfigValue<T> configValueOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, T defaultValue, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) {
            throw new ConfigException("builder is NULL: '" + null + "'.");
        }

        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL: '" + optionName + "'.");
        }

        boolean canCheckComments = comments.length != 0;
        if (canCheckComments) {
            if (isACommentNull(comments)) {
                throw new ConfigException("A comment is NULL.");
            }
        }
        
        if (isStringNull(translationKey)) {
            return builder.comment(comments).define(optionName, defaultValue);
        } else {
            return builder.comment(comments).translation(translationKey).define(optionName, defaultValue);
        }
    }
    /**
     * Defines a configurable list of strings with a custom element validator.
     */
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> stringListConfigOption(final ForgeConfigSpec.Builder builder, @Nullable String translationKey, String optionName, List<? extends String> defaultValue, Predicate<Object> elementValidator, String... comments) throws ConfigException {
        if (isBuilderNull(builder)) throw new ConfigException("builder is NULL.");
        if (isStringNull(optionName)) throw new ConfigException("optionName is NULL.");
        if (defaultValue == null) throw new ConfigException("defaultValue list is NULL.");
        if (comments.length != 0 && isACommentNull(comments)) throw new ConfigException("A comment is NULL.");

        if (isStringNull(translationKey)) {
            return builder.comment(comments).defineListAllowEmpty(optionName, () -> defaultValue, elementValidator);
        } else {
            return builder.comment(comments).translation(translationKey).defineListAllowEmpty(optionName, () -> defaultValue, elementValidator);
        }
    }

    /**
     * Validates that {@code min} is not greater than {@code max}, throwing a {@link ConfigException} otherwise.
     */
    public static void validateRange(double min, double max) throws ConfigException {
        if (min > max) {
            throw new ConfigException("Invalid config range: min (" + min + ") cannot be greater than max (" + max + ").");
        }
    }

    /**
     * Generates a standardized translation key for config options:
     * "config.neo_prism.<category>.<optionName>" (or "config.neo_prism.<optionName>" if category is null/empty).
     */
    public static String autoKey(@Nullable String category, String optionName) throws ConfigException {
        if (isStringNull(optionName)) {
            throw new ConfigException("optionName is NULL or empty.");
        }
        if (isStringNull(category)) {
            return "config." + NeoPrism.MOD_ID + "." + optionName;
        }
        return "config." + NeoPrism.MOD_ID + "." + category + "." + optionName;
    }
}