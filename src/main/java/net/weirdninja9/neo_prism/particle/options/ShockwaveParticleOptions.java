package net.weirdninja9.neo_prism.particle.options;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.registries.ForgeRegistries;
import net.weirdninja9.neo_prism.init.NeoPrismParticles;

import java.util.Locale;

public record ShockwaveParticleOptions(
        int duration, float startRed, float startGreen, float startBlue, float endRed, float endGreen, float endBlue, float startSize,
        float endSize,
        String orientation,  // "camera", "flat", or "directional"
        float yaw, float pitch,
        float spinSpeed,     // degrees per tick
        float speed,         // blocks per tick along yaw/pitch
        String easing,       // "ease_out", "ease_in", or "linear"
        boolean reverse,
        int spriteIndex,     // index in shockwave.json textures list (default 0)
        float startAlpha,    // 0.0 - 1.0 (default 1.0)
        float endAlpha,      // 0.0 - 1.0 (default 0.0)
        float fadeStart,     // 0.0 - 0.99 progress when alpha begins transitioning (default 0.0)
        float rollAngle,     // initial Z-axis roll tilt in degrees (default 0.0)
        float gravity        // vertical acceleration per tick (default 0.0)
) implements ParticleOptions {

    // 1. Simple 8-arg constructor
    public ShockwaveParticleOptions(int duration, float red, float green, float blue,
                                    float startSize, float endSize, boolean flat, boolean reverse) {
        this(duration, red, green, blue, red, green, blue,
                startSize, endSize, flat ? "flat" : "camera",
                0.0F, 0.0F, 0.0F, 0.0F, reverse ? "ease_in" : "ease_out", reverse,
                0, reverse ? 0.0F : 1.0F, reverse ? 1.0F : 0.0F, 0.0F, 0.0F, 0.0F);
    }

    // 2. 16-arg constructor
    public ShockwaveParticleOptions(int duration, float startRed, float startGreen, float startBlue, float endRed,
                                    float endGreen, float endBlue, float startSize, float endSize, String orientation,
                                    float yaw, float pitch, float spinSpeed, float speed, String easing, boolean reverse) {
        this(duration, startRed, startGreen, startBlue, endRed, endGreen, endBlue,
                startSize, endSize, orientation, yaw, pitch, spinSpeed, speed, easing, reverse,
                0, reverse ? 0.0F : 1.0F, reverse ? 1.0F : 0.0F, 0.0F, 0.0F, 0.0F);
    }


    // Sub-record so RecordCodecBuilder stays under Mojang's 16-argument group limit
    private record VisualExtras(
            int spriteIndex,
            float startAlpha,
            float endAlpha,
            float fadeStart,
            float rollAngle,
            float gravity
    ) {
        static final Codec<VisualExtras> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.optionalFieldOf("spriteIndex", 0).forGetter(VisualExtras::spriteIndex),
                Codec.FLOAT.optionalFieldOf("startAlpha", 1.0F).forGetter(VisualExtras::startAlpha),
                Codec.FLOAT.optionalFieldOf("endAlpha", 0.0F).forGetter(VisualExtras::endAlpha),
                Codec.FLOAT.optionalFieldOf("fadeStart", 0.0F).forGetter(VisualExtras::fadeStart),
                Codec.FLOAT.optionalFieldOf("rollAngle", 0.0F).forGetter(VisualExtras::rollAngle),
                Codec.FLOAT.optionalFieldOf("gravity", 0.0F).forGetter(VisualExtras::gravity)
        ).apply(instance, VisualExtras::new));
    }

    private VisualExtras extras() {
        return new VisualExtras(spriteIndex, startAlpha, endAlpha, fadeStart, rollAngle, gravity);
    }

    public static final Codec<ShockwaveParticleOptions> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("duration").forGetter(ShockwaveParticleOptions::duration),
            Codec.FLOAT.fieldOf("startRed").forGetter(ShockwaveParticleOptions::startRed),
            Codec.FLOAT.fieldOf("startGreen").forGetter(ShockwaveParticleOptions::startGreen),
            Codec.FLOAT.fieldOf("startBlue").forGetter(ShockwaveParticleOptions::startBlue),
            Codec.FLOAT.fieldOf("endRed").forGetter(ShockwaveParticleOptions::endRed),
            Codec.FLOAT.fieldOf("endGreen").forGetter(ShockwaveParticleOptions::endGreen),
            Codec.FLOAT.fieldOf("endBlue").forGetter(ShockwaveParticleOptions::endBlue),
            Codec.FLOAT.fieldOf("startSize").forGetter(ShockwaveParticleOptions::startSize),
            Codec.FLOAT.fieldOf("endSize").forGetter(ShockwaveParticleOptions::endSize),
            Codec.STRING.optionalFieldOf("orientation", "camera").forGetter(ShockwaveParticleOptions::orientation),
            Codec.FLOAT.optionalFieldOf("yaw", 0.0F).forGetter(ShockwaveParticleOptions::yaw),
            Codec.FLOAT.optionalFieldOf("pitch", 0.0F).forGetter(ShockwaveParticleOptions::pitch),
            Codec.FLOAT.optionalFieldOf("spinSpeed", 0.0F).forGetter(ShockwaveParticleOptions::spinSpeed),
            Codec.FLOAT.optionalFieldOf("speed", 0.0F).forGetter(ShockwaveParticleOptions::speed),
            Codec.STRING.optionalFieldOf("easing", "ease_out").forGetter(ShockwaveParticleOptions::easing),
            VisualExtras.CODEC.optionalFieldOf("extras", new VisualExtras(0, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F))
                    .forGetter(ShockwaveParticleOptions::extras)
    ).apply(instance, (dur, sr, sg, sb, er, eg, eb, sSize, eSize, orient, yaw, pitch, spin, spd, ease, ex) ->
            new ShockwaveParticleOptions(dur, sr, sg, sb, er, eg, eb, sSize, eSize, orient, yaw, pitch, spin, spd, ease,
                    "ease_in".equals(ease), ex.spriteIndex(), ex.startAlpha(), ex.endAlpha(), ex.fadeStart(), ex.rollAngle(), ex.gravity())
    ));

    @SuppressWarnings("deprecation")
    public static final Deserializer<ShockwaveParticleOptions> DESERIALIZER = new Deserializer<>() {
        @Override
        public ShockwaveParticleOptions fromCommand(ParticleType<ShockwaveParticleOptions> type, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            int duration = reader.readInt();
            reader.expect(' ');
            float sr = reader.readFloat();
            reader.expect(' ');
            float sg = reader.readFloat();
            reader.expect(' ');
            float sb = reader.readFloat();
            reader.expect(' ');
            float er = reader.readFloat();
            reader.expect(' ');
            float eg = reader.readFloat();
            reader.expect(' ');
            float eb = reader.readFloat();
            reader.expect(' ');
            float startSize = reader.readFloat();
            reader.expect(' ');
            float endSize = reader.readFloat();

            String orientation = "camera";
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                orientation = reader.readUnquotedString().toLowerCase(Locale.ROOT);
            }
            float yaw = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                yaw = reader.readFloat();
            }
            float pitch = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                pitch = reader.readFloat();
            }
            float spinSpeed = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                spinSpeed = reader.readFloat();
            }
            float speed = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                speed = reader.readFloat();
            }
            String easing = "ease_out";
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                easing = reader.readUnquotedString().toLowerCase(Locale.ROOT);
            }
            boolean reverse = false;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                reverse = reader.readBoolean();
            }
            int spriteIndex = 0;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                spriteIndex = reader.readInt();
            }
            float startAlpha = reverse ? 0.45F : 1.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                startAlpha = reader.readFloat();
            }
            float endAlpha = reverse ? 1.0F : 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                endAlpha = reader.readFloat();
            }
            float fadeStart = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                fadeStart = reader.readFloat();
            }
            float rollAngle = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                rollAngle = reader.readFloat();
            }
            float gravity = 0.0F;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.expect(' ');
                gravity = reader.readFloat();
            }

            return new ShockwaveParticleOptions(duration, sr, sg, sb, er, eg, eb, startSize, endSize,
                    orientation, yaw, pitch, spinSpeed, speed, easing, reverse, spriteIndex, startAlpha,
                    endAlpha, fadeStart, rollAngle, gravity);
        }

        @Override
        public ShockwaveParticleOptions fromNetwork(ParticleType type, FriendlyByteBuf buf) {
            return new ShockwaveParticleOptions(
                    buf.readVarInt(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readFloat(), buf.readFloat(),
                    buf.readUtf(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readUtf(),
                    buf.readBoolean(),
                    buf.readVarInt(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat()
            );
        }
    };

    @Override
    public ParticleType<?> getType() {
        return NeoPrismParticles.SHOCKWAVE.get();
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf buf) {
        buf.writeVarInt(duration);
        buf.writeFloat(startRed);
        buf.writeFloat(startGreen);
        buf.writeFloat(startBlue);
        buf.writeFloat(endRed);
        buf.writeFloat(endGreen);
        buf.writeFloat(endBlue);
        buf.writeFloat(startSize);
        buf.writeFloat(endSize);
        buf.writeUtf(orientation);
        buf.writeFloat(yaw);
        buf.writeFloat(pitch);
        buf.writeFloat(spinSpeed);
        buf.writeFloat(speed);
        buf.writeUtf(easing);
        buf.writeBoolean(reverse);
        buf.writeVarInt(spriteIndex);
        buf.writeFloat(startAlpha);
        buf.writeFloat(endAlpha);
        buf.writeFloat(fadeStart);
        buf.writeFloat(rollAngle);
        buf.writeFloat(gravity);
    }

    @Override
    public String writeToString() {
        return String.format(Locale.ROOT,
                "%s %d %.2f %.2f %.2f %.2f %.2f %.2f %.2f %.2f %s %.1f %.1f %.1f %.2f %s %b %d %.2f %.2f %.2f %.1f %.3f",
                ForgeRegistries.PARTICLE_TYPES.getKey(getType()),
                duration, startRed, startGreen, startBlue, endRed, endGreen, endBlue,
                startSize, endSize, orientation, yaw, pitch, spinSpeed, speed, easing, reverse,
                spriteIndex, startAlpha, endAlpha, fadeStart, rollAngle, gravity);
    }
}