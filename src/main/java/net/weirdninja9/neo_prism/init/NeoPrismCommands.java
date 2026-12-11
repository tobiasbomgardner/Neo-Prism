package net.weirdninja9.neo_prism.init;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.particle.options.ShockwaveParticleOptions;

import java.util.Arrays;
import java.util.Locale;

@Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID)
public class NeoPrismCommands {
    private static final String[] COLOR_NAMES = Arrays.stream(ChatFormatting.values())
            .filter(ChatFormatting::isColor)
            .map(cf -> cf.getName().toLowerCase(Locale.ROOT))
            .toArray(String[]::new);

    private static final SuggestionProvider<CommandSourceStack> COLOR_SUGGESTIONS = (ctx, builder) -> {
        String remaining = builder.getRemaining().toLowerCase(Locale.ROOT);
        for (String name : COLOR_NAMES) {
            if (name.startsWith(remaining)) {
                builder.suggest(name);
            }
        }
        if ("\"0.85 0.85 0.85\"".startsWith(remaining) || remaining.startsWith("\"")) {
            builder.suggest("\"0.85 0.85 0.85\"", Component.literal("Custom RGB floats (0.0 - 1.0), e.g. \"1.0 0.4 0.1\""));
        }
        return builder.buildFuture();
    };

    private static final SuggestionProvider<CommandSourceStack> ORIENTATION_SUGGESTIONS =
            (ctx, builder) -> SharedSuggestionProvider.suggest(new String[]{"camera", "flat", "directional"}, builder);

    private static final SuggestionProvider<CommandSourceStack> EASING_SUGGESTIONS =
            (ctx, builder) -> SharedSuggestionProvider.suggest(new String[]{"ease_out", "ease_in", "linear"}, builder);

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("neoprism").requires(source -> source.hasPermission(2))
                        .then(Commands.literal("particle")
                        .then(Commands.literal("shockwave")
                        .then(Commands.argument("spriteIndex", IntegerArgumentType.integer(0, 100))
                        .then(Commands.argument("duration", IntegerArgumentType.integer(1, 1000))
                        .then(Commands.argument("startColor", StringArgumentType.string()).suggests(COLOR_SUGGESTIONS)
                        .then(Commands.argument("endColor", StringArgumentType.string()).suggests(COLOR_SUGGESTIONS)
                        .then(Commands.argument("startSize", FloatArgumentType.floatArg(0.0F, 50.0F))
                        .then(Commands.argument("endSize", FloatArgumentType.floatArg(0.0F, 50.0F))
                        .then(Commands.argument("orientation", StringArgumentType.word()).suggests(ORIENTATION_SUGGESTIONS)
                        .then(Commands.argument("yaw", FloatArgumentType.floatArg(-360.0F, 360.0F))
                        .then(Commands.argument("pitch", FloatArgumentType.floatArg(-90.0F, 90.0F))
                        .then(Commands.argument("spinSpeed", FloatArgumentType.floatArg(-180.0F, 180.0F))
                        .then(Commands.argument("speed", FloatArgumentType.floatArg(-5.0F, 5.0F))
                        .then(Commands.argument("easing", StringArgumentType.word()).suggests(EASING_SUGGESTIONS)
                        .then(Commands.argument("reverse", BoolArgumentType.bool())
                        // Base command without <pos> or optional extras
                        .executes(ctx -> spawnShockwave(ctx, ctx.getSource().getPosition(), false))
                        .then(Commands.argument("pos", Vec3Argument.vec3())
                        // Base command with <pos> and default optional extras
                        .executes(ctx -> spawnShockwave(ctx, Vec3Argument.getVec3(ctx, "pos"), false))
                        // Full command with optional alpha/fade/roll/gravity extras
                        .then(Commands.argument("startAlpha", FloatArgumentType.floatArg(0.0F, 1.0F))
                        .then(Commands.argument("endAlpha", FloatArgumentType.floatArg(0.0F, 1.0F))
                        .then(Commands.argument("fadeStart", FloatArgumentType.floatArg(0.0F, 0.99F))
                        .then(Commands.argument("rollAngle", FloatArgumentType.floatArg(-360.0F, 360.0F))
                        .then(Commands.argument("gravity", FloatArgumentType.floatArg(-2.0F, 2.0F))
                        .executes(ctx -> spawnShockwave(ctx, Vec3Argument.getVec3(ctx, "pos"), true))
                        )))))))))))))))))))))
        );
    }

    private static int spawnShockwave(CommandContext<CommandSourceStack> ctx, Vec3 pos, boolean hasExtras) {
        int spriteIndex = IntegerArgumentType.getInteger(ctx, "spriteIndex");
        int duration = IntegerArgumentType.getInteger(ctx, "duration");
        float[] startRgb = parseChatColorRgb(StringArgumentType.getString(ctx, "startColor"));
        float[] endRgb = parseChatColorRgb(StringArgumentType.getString(ctx, "endColor"));
        float startSize = FloatArgumentType.getFloat(ctx, "startSize");
        float endSize = FloatArgumentType.getFloat(ctx, "endSize");
        String orientation = StringArgumentType.getString(ctx, "orientation").toLowerCase(Locale.ROOT);
        float yaw = FloatArgumentType.getFloat(ctx, "yaw");
        float pitch = FloatArgumentType.getFloat(ctx, "pitch");
        float spinSpeed = FloatArgumentType.getFloat(ctx, "spinSpeed");
        float speed = FloatArgumentType.getFloat(ctx, "speed");
        String easing = StringArgumentType.getString(ctx, "easing").toLowerCase(Locale.ROOT);
        boolean reverse = BoolArgumentType.getBool(ctx, "reverse");

        float startAlpha = hasExtras ? FloatArgumentType.getFloat(ctx, "startAlpha") : (reverse ? 0.45F : 1.0F);
        float endAlpha = hasExtras ? FloatArgumentType.getFloat(ctx, "endAlpha") : (reverse ? 1.0F : 0.0F);
        float fadeStart = hasExtras ? FloatArgumentType.getFloat(ctx, "fadeStart") : 0.0F;
        float rollAngle = hasExtras ? FloatArgumentType.getFloat(ctx, "rollAngle") : 0.0F;
        float gravity = hasExtras ? FloatArgumentType.getFloat(ctx, "gravity") : 0.0F;

        ServerLevel level = ctx.getSource().getLevel();
        ShockwaveParticleOptions options = new ShockwaveParticleOptions(
                duration,
                startRgb[0], startRgb[1], startRgb[2],
                endRgb[0], endRgb[1], endRgb[2],
                startSize, endSize,
                orientation, yaw, pitch, spinSpeed, speed, easing, reverse,
                spriteIndex, startAlpha, endAlpha, fadeStart, rollAngle, gravity
        );

        level.sendParticles(options, pos.x, pos.y, pos.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);

        ctx.getSource().sendSuccess(
                () -> Component.literal("Spawned ShockwaveParticle [sprite=" + spriteIndex + ", " + orientation + "] at "
                        + String.format("%.1f, %.1f, %.1f", pos.x, pos.y, pos.z)),
                false
        );
        return 1;
    }

    private static float[] parseChatColorRgb(String input) {
        String trimmed = input.trim().toLowerCase(Locale.ROOT);
        if ("red".equals(trimmed)) return new float[]{0.95F, 0.12F, 0.08F};
        if ("gold".equals(trimmed)) return new float[]{1.0F, 0.72F, 0.05F};

        ChatFormatting cf = ChatFormatting.getByName(trimmed);
        if (cf != null && cf.getColor() != null) {
            int hex = cf.getColor();
            float r = ((hex >> 16) & 0xFF) / 255.0F;
            float g = ((hex >> 8) & 0xFF) / 255.0F;
            float b = (hex & 0xFF) / 255.0F;
            return new float[]{r, g, b};
        }

        // Check for custom RGB floats like "0.85 0.85 0.85" or "1.0, 0.3, 0.1"
        String[] parts = trimmed.split("[,\\s]+");
        if (parts.length == 3) {
            try {
                float r = Mth.clamp(Float.parseFloat(parts[0]), 0.0F, 1.0F);
                float g = Mth.clamp(Float.parseFloat(parts[1]), 0.0F, 1.0F);
                float b = Mth.clamp(Float.parseFloat(parts[2]), 0.0F, 1.0F);
                return new float[]{r, g, b};
            } catch (NumberFormatException ignored) {
            }
        }

        return new float[]{1.0F, 1.0F, 1.0F};
    }
}