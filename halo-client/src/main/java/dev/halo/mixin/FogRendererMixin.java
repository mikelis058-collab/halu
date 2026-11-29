package dev.halo.mixin;

import dev.halo.Gfx;
import dev.halo.module.ModuleManager;
import dev.halo.module.Modules;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Only terrain fog is touched (renderDistanceStart/End) and the fog/horizon color.
 * skyEnd / cloudEnd are left alone, so clouds keep their normal look.
 */
@Mixin(FogRenderer.class)
public class FogRendererMixin {
    private static final String APPLY = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    /** Blends several optional tint sources against the base color in one weighted pass, instead of
     *  applying them one after another (which lets whichever runs last dominate, and can overshoot
     *  or wash out when two or three of Fog/Mist/Atmosphere are on together). */
    @Inject(method = "getFogColor", at = @At("RETURN"), cancellable = true, require = 0)
    private void halo$color(Camera camera, float tickProgress, ClientWorld world, int viewDistance, float skyDarkness, CallbackInfoReturnable<Vector4f> cir) {
        Vector4f o = cir.getReturnValue();

        float wSum = 0f, rSum = 0f, gSum = 0f, bSum = 0f;

        float ab = Modules.Atmosphere.blend();
        var at = ModuleManager.ATMOS;
        if (ab > 0f && at.tintHorizon.value) {
            float wt = at.strength.f() / 100f * ab;
            wSum += wt; rSum += wt * ((at.horizon.rgb >> 16) & 255) / 255f;
            gSum += wt * ((at.horizon.rgb >> 8) & 255) / 255f; bSum += wt * (at.horizon.rgb & 255) / 255f;
        }
        float fb = Modules.Fog.blend();
        if (fb > 0f) {
            var f = ModuleManager.FOG;
            float wt = f.tint.f() / 100f * fb;
            wSum += wt; rSum += wt * ((f.color.rgb >> 16) & 255) / 255f;
            gSum += wt * ((f.color.rgb >> 8) & 255) / 255f; bSum += wt * (f.color.rgb & 255) / 255f;
        }
        float mb = Modules.Mist.blend();
        if (mb > 0f) {
            var mi = ModuleManager.MIST;
            float wt = 0.5f * mb;
            wSum += wt; rSum += wt * ((mi.color.rgb >> 16) & 255) / 255f;
            gSum += wt * ((mi.color.rgb >> 8) & 255) / 255f; bSum += wt * (mi.color.rgb & 255) / 255f;
        }
        if (wSum <= 0f) return;
        float t = Math.min(1f, wSum);
        float r = rSum / wSum, g = gSum / wSum, b = bSum / wSum;
        cir.setReturnValue(new Vector4f(o.x + (r - o.x) * t, o.y + (g - o.y) * t, o.z + (b - o.z) * t, o.w));
    }

    @ModifyVariable(method = APPLY, at = @At("HEAD"), argsOnly = true, ordinal = 2, require = 0)
    private float halo$start(float start) {
        float b = Modules.Fog.blend(), mb = Modules.Mist.blend();
        float s = start;
        if (b > 0f) s *= Modules.Fog.startScale(b);
        if (mb > 0f) s *= Modules.Mist.endScale(mb);
        return s;
    }

    @ModifyVariable(method = APPLY, at = @At("HEAD"), argsOnly = true, ordinal = 3, require = 0)
    private float halo$end(float end) {
        float b = Modules.Fog.blend(), mb = Modules.Mist.blend();
        float e = end;
        if (b > 0f) e *= Modules.Fog.endScale(b);
        if (mb > 0f) e *= Modules.Mist.endScale(mb);
        return e;
    }
}
