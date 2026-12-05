package dev.torn.client.motion;

import java.util.concurrent.ThreadLocalRandom;

/** Shared interpolation and timing utilities. This class never sends input or packets. */
public final class SmoothMotion {
    public enum Curve { BEZIER, EXPONENTIAL }
    private SmoothMotion() { }

    public static double interpolate(double current, double target, double amount, Curve curve) {
        double t = clamp(amount, 0.0, 1.0);
        double eased = curve == Curve.BEZIER ? t * t * (3.0 - 2.0 * t) : 1.0 - Math.exp(-6.0 * t);
        return current + (target - current) * clamp(eased, 0.0, 1.0);
    }

    public static float interpolateAngle(float current, float target, double amount, Curve curve) {
        float delta = wrapDegrees(target - current);
        return current + (float) (delta * clamp(curve == Curve.BEZIER
                ? amount * amount * (3.0 - 2.0 * amount)
                : 1.0 - Math.exp(-6.0 * amount), 0.0, 1.0));
    }

    /** Returns a bounded delay; callers decide whether and when to schedule an action. */
    public static long variedDelay(long baseMillis, double variationPercent, long humanDelayMillis) {
        double variation = clamp(variationPercent, 0.0, 100.0) / 100.0;
        double factor = 1.0 + ThreadLocalRandom.current().nextDouble(-variation, variation);
        return Math.max(0L, Math.round(baseMillis * factor) + Math.max(0L, humanDelayMillis));
    }

    private static double clamp(double value, double min, double max) { return Math.max(min, Math.min(max, value)); }
    private static float wrapDegrees(float value) {
        value %= 360.0f;
        if (value >= 180.0f) value -= 360.0f;
        if (value < -180.0f) value += 360.0f;
        return value;
    }
}
