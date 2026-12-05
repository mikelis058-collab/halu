package dev.torn.client.module;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Runtime adapters for client-side features. Reflection keeps these adapters tolerant of mapping/API changes. */
final class ModuleBehaviors {
    private ModuleBehaviors() { }

    static void attach(FeatureModule module) {
        switch (module.name()) {
            case "AutoSprint" -> module.actions(null, () -> autoSprint(module), null);
            case "FullBright" -> module.actions(() -> setGamma(number(module, "Gamma", 16)),
                    () -> setGamma(number(module, "Gamma", 16)), () -> setGamma(1.0));
            case "FastPlace" -> module.actions(null, () -> fastPlace(module), null);
            default -> { /* Registered modules without a reviewed adapter remain inert, not falsely advertised as working. */ }
        }
    }

    private static double number(FeatureModule module, String key, double fallback) {
        Object value = module.value(key);
        return value instanceof Number n ? n.doubleValue() : fallback;
    }

    private static boolean bool(FeatureModule module, String key, boolean fallback) {
        Object value = module.value(key);
        return value instanceof Boolean b ? b : fallback;
    }

    private static Object minecraft() throws ReflectiveOperationException {
        Class<?> type = Class.forName("net.minecraft.client.Minecraft");
        return type.getMethod("getInstance").invoke(null);
    }

    private static Object read(Object owner, String... names) throws ReflectiveOperationException {
        for (String name : names) {
            try {
                Field field = owner.getClass().getField(name);
                return field.get(owner);
            } catch (NoSuchFieldException ignored) { }
            try {
                Method method = owner.getClass().getMethod(name);
                return method.invoke(owner);
            } catch (NoSuchMethodException ignored) { }
        }
        throw new NoSuchFieldException(String.join("/", names));
    }

    private static void autoSprint(FeatureModule module) {
        try {
            Object mc = minecraft();
            Object player = read(mc, "player");
            if (player == null) return;
            if (bool(module, "Hunger Check", true)) {
                Object food = read(player, "getFoodData", "foodData");
                Object level = read(food, "getFoodLevel");
                if (((Number) level).intValue() <= 6) return;
            }
            Object movement = read(player, "getDeltaMovement");
            double x = ((Number) movement.getClass().getMethod("x").invoke(movement)).doubleValue();
            double z = ((Number) movement.getClass().getMethod("z").invoke(movement)).doubleValue();
            if (x * x + z * z > 0.0004) {
                player.getClass().getMethod("setSprinting", boolean.class).invoke(player, true);
            }
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            // Fail closed: never crash the client because a mapping or player state differs.
        }
    }

    private static void setGamma(double gamma) {
        try {
            Object mc = minecraft();
            Object options = read(mc, "options");
            Object gammaOption = read(options, "gamma");
            gammaOption.getClass().getMethod("set", Object.class).invoke(gammaOption, gamma);
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            // Brightness is optional on unsupported versions; keep the rest of Torn running.
        }
    }

    private static void fastPlace(FeatureModule module) {
        if (!bool(module, "Blocks", true) && !bool(module, "Items", false)) return;
        try {
            Object mc = minecraft();
            Field delay = findField(mc.getClass(), "rightClickDelay", "rightClickDelayTimer");
            if (delay != null) {
                delay.setAccessible(true);
                delay.setInt(mc, (int) number(module, "Delay", 0));
            }
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            // Private field names can change between game versions; this module degrades safely.
        }
    }

    private static Field findField(Class<?> type, String... names) {
        for (Class<?> current = type; current != null; current = current.getSuperclass()) {
            for (String name : names) {
                try { return current.getDeclaredField(name); }
                catch (NoSuchFieldException ignored) { }
            }
        }
        return null;
    }
}
