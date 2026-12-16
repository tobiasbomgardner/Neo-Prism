package net.weirdninja9.neo_prism.util;

import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class TooltipHelper {

    /**
     * Adds a formatted ability line to an item's tooltip
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param keyBase           The base lang key expecting ".name" and ".desc" suffixes
     * @param nameColor         The color for the bold ability name
     */
    public static void addAbility(List<Component> tooltipComponents, String keyBase, ChatFormatting nameColor) {
        tooltipComponents.add(
                Component.empty()
                        .append(Component.translatable(keyBase + ".name")
                                .withStyle(nameColor, ChatFormatting.BOLD))
                        .append(Component.literal(": ")
                                .withStyle(nameColor, ChatFormatting.BOLD))
                        .append(Component.translatable(keyBase + ".desc")
                                .withStyle(style -> style.withColor(ChatFormatting.GRAY).withBold(false)))
        );
    }

    /**
     * Adds a formatted ability line that supports dynamic placeholders (e.g., %s or %d) in the description.
     * Useful for displaying scaling values like damage, duration, or percentages.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param keyBase           The base lang key expecting ".name" and ".desc" suffixes
     * @param nameColor         The color for the bold ability name
     * @param descArgs          Arguments injected into the ".desc" translation string
     */
    public static void addDynamicAbility(List<Component> tooltipComponents, String keyBase, ChatFormatting nameColor, Object... descArgs) {
        tooltipComponents.add(
                Component.translatable(keyBase + ".name")
                        .withStyle(nameColor, ChatFormatting.BOLD)
                        .append(Component.literal(": ")
                                .withStyle(nameColor, ChatFormatting.BOLD))
                        .append(Component.translatable(keyBase + ".desc", descArgs)
                                .withStyle(style -> style.withColor(ChatFormatting.GRAY).withBold(false)))
        );
    }

    /**
     * Adds an italic flavor text / lore line to the tooltip.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param langKey           The translation key for the lore text
     * @param color             The color of the lore text
     */
    public static void addLore(List<Component> tooltipComponents, String langKey, ChatFormatting color) {
        tooltipComponents.add(
                Component.translatable(langKey)
                        .withStyle(color, ChatFormatting.ITALIC)
        );
    }

    /**
     * Adds a prominent section header (e.g., "Passive Effects" or "Active Abilities").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param langKey           The translation key for the header
     * @param color             The color of the header text
     */
    public static void addHeader(List<Component> tooltipComponents, String langKey, ChatFormatting color) {
        tooltipComponents.add(
                Component.translatable(langKey)
                        .withStyle(color, ChatFormatting.BOLD, ChatFormatting.UNDERLINE)
        );
    }

    /**
     * Adds a bulleted line (• Text) for multi-part descriptions or set bonuses.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param langKey           The translation key for the bullet text
     * @param bulletColor       The color of the bullet symbol
     * @param textColor         The color of the description text
     */
    public static void addBullet(List<Component> tooltipComponents, String langKey, ChatFormatting bulletColor, ChatFormatting textColor) {
        tooltipComponents.add(
                Component.literal(" • ")
                        .withStyle(bulletColor, ChatFormatting.BOLD)
                        .append(Component.translatable(langKey)
                                .withStyle(style -> style.withColor(textColor).withBold(false)))
        );
    }

    /**
     * Adds a control/keybind instruction line (e.g., "[Right-Click] Fires a beam").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param controlKey        The translation key for the input (e.g., "tooltip.neo_prism.control.right_click")
     * @param actionKey         The translation key for what the input does
     * @param controlColor      The highlight color for the bracketed control text
     */
    public static void addControlHint(List<Component> tooltipComponents, String controlKey, String actionKey, ChatFormatting controlColor) {
        tooltipComponents.add(
                Component.literal("[")
                        .withStyle(controlColor, ChatFormatting.BOLD)
                        .append(Component.translatable(controlKey)
                                .withStyle(controlColor, ChatFormatting.BOLD))
                        .append(Component.literal("] ")
                                .withStyle(controlColor, ChatFormatting.BOLD))
                        .append(Component.translatable(actionKey)
                                .withStyle(style -> style.withColor(ChatFormatting.GRAY).withBold(false)))
        );
    }

    /**
     * Adds a cooldown indicator line (e.g., "Cooldown: 15.0s").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param cooldownSeconds   The cooldown duration in seconds
     */
    public static void addCooldown(List<Component> tooltipComponents, float cooldownSeconds) {
        tooltipComponents.add(
                Component.translatable("tooltip.neo_prism.misc.cooldown")
                        .withStyle(ChatFormatting.DARK_AQUA)
                        .append(Component.literal(": " + cooldownSeconds + "s")
                                .withStyle(ChatFormatting.AQUA))
        );
    }

    /**
     * Adds a charge or ammo counter line (e.g., "Loaded Projectiles: 4 / 5").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param labelKey          The translation key for the resource name (e.g., "tooltip.modid.misc.loaded_projectiles")
     * @param current           Current stored amount
     * @param max               Maximum capacity
     * @param accentColor       Color for the numeric values
     */
    public static void addChargeCounter(List<Component> tooltipComponents, String labelKey, int current, int max, ChatFormatting accentColor) {
        tooltipComponents.add(
                Component.translatable(labelKey)
                        .withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(": ")
                                .withStyle(ChatFormatting.GRAY))
                        .append(Component.literal(current + " / " + max)
                                .withStyle(accentColor, ChatFormatting.BOLD))
        );
    }

    /**
     * Adds a blank line to visually separate sections in a long tooltip.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     */
    public static void addSpacer(List<Component> tooltipComponents) {
        tooltipComponents.add(Component.empty());
    }

    /**
     * Checks if the player is holding Shift. If not, adds a "Hold [SHIFT] for details" prompt.
     * Use inside an if-statement in appendHoverText to keep complex weapon tooltips clean.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @return true if Shift is currently held down, false otherwise
     */
    public static boolean showDetailsOnShift(List<Component> tooltipComponents) {
        if (Screen.hasShiftDown()) {
            return true;
        }
        tooltipComponents.add(
                Component.translatable("tooltip.neo_prism.misc.hold_shift_prefix")
                        .withStyle(ChatFormatting.DARK_GRAY)
                        .append(Component.literal(" [SHIFT] ")
                                .withStyle(ChatFormatting.YELLOW, ChatFormatting.BOLD))
                        .append(Component.translatable("tooltip.neo_prism.misc.hold_shift_suffix")
                                .withStyle(ChatFormatting.DARK_GRAY))
        );
        return false;
    }

    /**
     * Helper builder for inline colored text segments when constructing custom multi-part lines.
     *
     * @param text  The raw text string
     * @param color The formatting color
     * @param bold  Whether the text should be bold
     * @return A styled MutableComponent
     */
    public static MutableComponent literal(String text, ChatFormatting color, boolean bold) {
        MutableComponent comp = Component.literal(text).withStyle(color);
        return bold ? comp.withStyle(ChatFormatting.BOLD) : comp;
    }

    /**
     * Adds a visual progress/charge bar (e.g., "Charge: [■■■■□□] 4/6").
     * Great for items with clips, heat gauges, or multi-stage charge states.
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param labelKey          The translation key for the gauge name
     * @param current           Current filled segments
     * @param max               Total segments in the bar
     * @param filledColor       Color of the filled squares
     */
    public static void addProgressBar(List<Component> tooltipComponents, String labelKey, int current, int max, ChatFormatting filledColor) {
        int clamped = Math.max(0, Math.min(current, max));
        String filled = "■".repeat(clamped);
        String empty = "□".repeat(max - clamped);

        tooltipComponents.add(
                Component.translatable(labelKey)
                        .withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(": [").withStyle(ChatFormatting.DARK_GRAY))
                        .append(Component.literal(filled).withStyle(filledColor))
                        .append(Component.literal(empty).withStyle(ChatFormatting.DARK_GRAY))
                        .append(Component.literal("] " + clamped + "/" + max).withStyle(ChatFormatting.GRAY))
        );
    }

    /**
     * Displays the player's actual bound key from Controls settings (e.g., "[Left Shift] Sneak to load volley").
     * Automatically updates if the player rebinds their keys!
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param keyMapping        The Minecraft KeyMapping (e.g., Minecraft.getInstance().options.keyShift)
     * @param actionKey         The translation key describing what the key does
     * @param keyColor          Highlight color for the key name
     */
    public static void addKeybindHint(List<Component> tooltipComponents, KeyMapping keyMapping, String actionKey, ChatFormatting keyColor) {
        tooltipComponents.add(
                Component.literal("[")
                        .withStyle(keyColor, ChatFormatting.BOLD)
                        .append(keyMapping.getTranslatedKeyMessage().copy()
                                .withStyle(keyColor, ChatFormatting.BOLD))
                        .append(Component.literal("] ")
                                .withStyle(keyColor, ChatFormatting.BOLD))
                        .append(Component.translatable(actionKey)
                                .withStyle(style -> style.withColor(ChatFormatting.GRAY).withBold(false)))
        );
    }

    /**
     * Adds a formatted status effect tag showing effect name, Roman numeral amplifier, and duration
     * (e.g., "Inflicts: Fire Weakness II (5.0s)").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param effect            The MobEffect applied by the weapon
     * @param amplifier         0-indexed amplifier (0 = I, 1 = II, 2 = III)
     * @param durationTicks     Duration in game ticks (20 ticks = 1.0 second)
     * @param effectColor       Color matching the effect's theme
     */
    public static void addEffectSummary(List<Component> tooltipComponents, MobEffect effect, int amplifier, int durationTicks, ChatFormatting effectColor) {
        float seconds = durationTicks / 20.0F;
        MutableComponent line = Component.translatable("tooltip.neo_prism.misc.inflicts")
                .withStyle(ChatFormatting.GRAY)
                .append(Component.literal(": ").withStyle(ChatFormatting.GRAY))
                .append(effect.getDisplayName().copy().withStyle(effectColor, ChatFormatting.BOLD));

        if (amplifier > 0) {
            line.append(Component.literal(" ").withStyle(effectColor))
                    .append(Component.translatable("enchantment.level." + (amplifier + 1))
                            .withStyle(effectColor, ChatFormatting.BOLD));
        }

        line.append(Component.literal(" (" + seconds + "s)").withStyle(ChatFormatting.DARK_GRAY));
        tooltipComponents.add(line);
    }

    /**
     * Displays the currently active mode on multi-mode weapons (e.g., "Mode: Rapid Fire").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param modeKey           The translation key for the active mode name
     * @param modeColor         Color for the active mode text
     */
    public static void addActiveMode(List<Component> tooltipComponents, String modeKey, ChatFormatting modeColor) {
        tooltipComponents.add(
                Component.translatable("tooltip.neo_prism.misc.mode")
                        .withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(": ").withStyle(ChatFormatting.GRAY))
                        .append(Component.translatable(modeKey).withStyle(modeColor, ChatFormatting.BOLD))
        );
    }

    /**
     * Shows a dynamic set-bonus tracker that lights up green when the player meets the required piece count
     * (e.g., "Scout Kinship (2/2 Pieces Active)").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param player            The viewing player (can be null in creative tabs/JEI)
     * @param setBonusKey       The translation key for the bonus title
     * @param equippedCount     How many qualifying pieces the player currently has equipped
     * @param requiredCount     Minimum pieces needed to activate the bonus
     */
    public static void addSetBonusStatus(List<Component> tooltipComponents, Player player, String setBonusKey, int equippedCount, int requiredCount) {
        boolean isActive = player != null && equippedCount >= requiredCount;
        ChatFormatting statusColor = isActive ? ChatFormatting.GREEN : ChatFormatting.DARK_GRAY;

        tooltipComponents.add(
                Component.translatable(setBonusKey)
                        .withStyle(statusColor, ChatFormatting.BOLD)
                        .append(Component.literal(" (" + equippedCount + "/" + requiredCount + ")")
                                .withStyle(statusColor))
        );
    }

    /**
     * Displays a chance-based proc line (e.g., "15% chance to inflict Paralysis").
     *
     * @param tooltipComponents The tooltip list from appendHoverText
     * @param percentChance     Chance as a whole number (e.g., 15 for 15%)
     * @param procDescKey       Translation key for what happens on proc
     * @param nameKey           Translation key for the ability name
     * @param titleColor        Color for the ability name
     * @param percentColor      Highlight color for the percentage
     */
    public static void addProcChance(List<Component> tooltipComponents, int percentChance, String procDescKey, String nameKey, ChatFormatting titleColor, ChatFormatting percentColor) {
        tooltipComponents.add(
                Component.empty()
                        .append(Component.translatable(nameKey)).withStyle(titleColor, ChatFormatting.BOLD)
                        .append(Component.literal(percentChance + "% ")
                                .withStyle(style -> style.withColor(percentColor).withBold(false)))
                        .append(Component.translatable(procDescKey)
                                .withStyle(style -> style.withColor(ChatFormatting.GRAY).withBold(false)))
        );
    }
}