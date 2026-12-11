package net.weirdninja9.neo_prism.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.weirdninja9.neo_prism.particle.options.ShockwaveParticleOptions;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class ShockwaveParticle extends TextureSheetParticle {
    private final float startRed, startGreen, startBlue;
    private final float endRed, endGreen, endBlue;
    private final float startSize;
    private final float endSize;
    private final String orientation;
    private final float yaw;
    private final float pitch;
    private final float spinSpeedRad;
    private final String easing;
    private final boolean reverse;
    private final float startAlpha;
    private final float endAlpha;
    private final float fadeStart;

    protected ShockwaveParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites, ShockwaveParticleOptions options) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D);

        int maxIndex = 1;
        int clampedIdx = Mth.clamp(options.spriteIndex(), 0, maxIndex);
        setSprite(sprites.get(clampedIdx, maxIndex));

        gravity = options.gravity();
        hasPhysics = false;

        lifetime = Math.max(1, options.duration());
        startRed = Mth.clamp(options.startRed(), 0.0F, 1.0F);
        startGreen = Mth.clamp(options.startGreen(), 0.0F, 1.0F);
        startBlue = Mth.clamp(options.startBlue(), 0.0F, 1.0F);
        endRed = Mth.clamp(options.endRed(), 0.0F, 1.0F);
        endGreen = Mth.clamp(options.endGreen(), 0.0F, 1.0F);
        endBlue = Mth.clamp(options.endBlue(), 0.0F, 1.0F);

        startSize = options.startSize();
        endSize = options.endSize();
        orientation = options.orientation();
        yaw = options.yaw();
        pitch = options.pitch();
        spinSpeedRad = options.spinSpeed() * Mth.DEG_TO_RAD;
        easing = options.easing();
        reverse = options.reverse();

        startAlpha = Mth.clamp(options.startAlpha(), 0.0F, 1.0F);
        endAlpha = Mth.clamp(options.endAlpha(), 0.0F, 1.0F);
        fadeStart = Mth.clamp(options.fadeStart(), 0.0F, 0.99F);

        roll = options.rollAngle() * Mth.DEG_TO_RAD;
        oRoll = roll;

        if (Math.abs(options.speed()) > 1.0E-5F) {
            Vec3 dir = Vec3.directionFromRotation(pitch, yaw).normalize().scale(options.speed());
            xd = dir.x;
            yd = dir.y;
            zd = dir.z;
        } else {
            xd = 0.0D;
            yd = 0.0D;
            zd = 0.0D;
        }

        rCol = startRed;
        gCol = startGreen;
        bCol = startBlue;
        quadSize = reverse ? endSize : startSize;
        alpha = startAlpha;
    }

    @Override
    public AABB getBoundingBox() {
        double maxRadius = Math.max(startSize, endSize) + 2.0D;
        return new AABB(
                x - maxRadius, y - maxRadius, z - maxRadius,
                x + maxRadius, y + maxRadius, z + maxRadius
        );
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        oRoll = roll;

        if (age++ >= lifetime) {
            remove();
            return;
        }

        yd -= gravity;
        x += xd;
        y += yd;
        z += zd;

        roll += spinSpeedRad;

        float progress = (float) age / (float) lifetime;
        float curve = applyEasing(progress, easing);

        rCol = Mth.lerp(progress, startRed, endRed);
        gCol = Mth.lerp(progress, startGreen, endGreen);
        bCol = Mth.lerp(progress, startBlue, endBlue);

        if (reverse) {
            quadSize = Mth.lerp(curve, endSize, startSize);
        } else {
            quadSize = Mth.lerp(curve, startSize, endSize);
        }

        if (progress <= fadeStart) {
            alpha = startAlpha;
        } else {
            float fadeProgress = (progress - fadeStart) / (1.0F - fadeStart);
            alpha = Mth.lerp(Mth.clamp(fadeProgress, 0.0F, 1.0F), startAlpha, endAlpha);
        }
    }

    private static float applyEasing(float t, String easing) {
        return switch (easing) {
            case "linear" -> t;
            case "ease_in" -> t * t;
            default -> 1.0F - (1.0F - t) * (1.0F - t);
        };
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        if ("camera".equals(orientation)) {
            super.render(buffer, camera, partialTicks);
            return;
        }

        Vec3 camPos = camera.getPosition();
        float px = (float) (Mth.lerp(partialTicks, xo, x) - camPos.x());
        float py = (float) (Mth.lerp(partialTicks, yo, y) - camPos.y());
        float pz = (float) (Mth.lerp(partialTicks, zo, z) - camPos.z());
        float interpRoll = Mth.lerp(partialTicks, oRoll, roll);

        Quaternionf rot = new Quaternionf();
        if ("flat".equals(orientation)) {
            rot.rotationX((float) (Math.PI / 2.0D)); rot.rotateZ(interpRoll);
            rot.rotateZ(interpRoll);
        } else {
            rot.rotationY((-yaw + 180.0F) * Mth.DEG_TO_RAD);
            rot.rotateX(pitch * Mth.DEG_TO_RAD);
            rot.rotateZ(interpRoll);
        }

        float size = getQuadSize(partialTicks);
        float u0 = getU0();
        float u1 = getU1();
        float v0 = getV0();
        float v1 = getV1();
        int light = getLightColor(partialTicks);

        emitQuad(buffer, rot, px, py, pz, size, u0, u1, v0, v1, light, false);
        emitQuad(buffer, rot, px, py, pz, size, u0, u1, v0, v1, light, true);
    }

    private void emitQuad(VertexConsumer buffer, Quaternionf rot, float px, float py, float pz,
                          float size, float u0, float u1, float v0, float v1, int light, boolean reverse) {
        Vector3f[] corners = new Vector3f[]{
                new Vector3f(-1.0F, -1.0F, 0.0F),
                new Vector3f(-1.0F,  1.0F, 0.0F),
                new Vector3f( 1.0F,  1.0F, 0.0F),
                new Vector3f( 1.0F, -1.0F, 0.0F)
        };

        for (Vector3f corner : corners) {
            corner.rotate(rot);
            corner.mul(size);
            corner.add(px, py, pz);
        }

        int[] idx = reverse ? new int[]{3, 2, 1, 0} : new int[]{0, 1, 2, 3};
        float[] u = new float[]{u1, u1, u0, u0};
        float[] v = new float[]{v1, v0, v0, v1};

        for (int i = 0; i < 4; i++) {
            Vector3f c = corners[idx[i]];
            buffer.vertex(c.x(), c.y(), c.z())
                    .uv(u[idx[i]], v[idx[i]])
                    .color(rCol, gCol, bCol, alpha)
                    .uv2(light)
                    .endVertex();
        }
    }

    @Override
    public int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<ShockwaveParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(ShockwaveParticleOptions options, ClientLevel level, double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed) {
            return new ShockwaveParticle(level, x, y, z, sprites, options);
        }
    }
}