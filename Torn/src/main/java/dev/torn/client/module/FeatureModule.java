package dev.torn.client.module;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** A named feature with typed, inspectable defaults used by Torn's config/UI layer. */
public class FeatureModule extends ClientModule {
    public enum Kind { BOOLEAN, NUMBER, MODE, COLOR, STRING_LIST, KEYBIND }
    public record Setting(String name, Kind kind, Object defaultValue, double min, double max, String[] choices) { }

    private final Map<String, Setting> settings = new LinkedHashMap<>();
    private final Map<String, Object> values = new LinkedHashMap<>();
    private Runnable tickAction = () -> { };
    private Runnable enableAction = () -> { };
    private Runnable disableAction = () -> { };

    public FeatureModule(String name, String description, ModuleCategory category) {
        super(name, description, category);
    }

    public FeatureModule bool(String name, boolean value) {
        requireNewSetting(name);
        settings.put(name, new Setting(name, Kind.BOOLEAN, value, 0, 1, new String[0]));
        values.put(name, value);
        return this;
    }

    public FeatureModule number(String name, double value, double min, double max) {
        requireNewSetting(name);
        if (!Double.isFinite(min) || !Double.isFinite(max) || min > max || !Double.isFinite(value)
                || value < min || value > max) {
            throw new IllegalArgumentException("Invalid numeric setting bounds/default: " + name);
        }
        settings.put(name, new Setting(name, Kind.NUMBER, value, min, max, new String[0]));
        values.put(name, value);
        return this;
    }

    public FeatureModule mode(String name, String value, String... choices) {
        requireNewSetting(name);
        if (choices == null || choices.length == 0 || java.util.Arrays.stream(choices).anyMatch(java.util.Objects::isNull)
                || !java.util.List.of(choices).contains(value)) {
            throw new IllegalArgumentException("Mode default must be one of its non-empty choices: " + name);
        }
        settings.put(name, new Setting(name, Kind.MODE, value, 0, choices.length - 1, choices.clone()));
        values.put(name, value);
        return this;
    }

    public FeatureModule keybind(String name, int keyCode) {
        requireNewSetting(name);
        if (keyCode < 0 || keyCode > 512) throw new IllegalArgumentException("Invalid key code: " + keyCode);
        settings.put(name, new Setting(name, Kind.KEYBIND, keyCode, 0, 512, new String[0]));
        values.put(name, keyCode);
        return this;
    }

    public FeatureModule color(String name, int argb) {
        requireNewSetting(name);
        settings.put(name, new Setting(name, Kind.COLOR, argb, Integer.MIN_VALUE, Integer.MAX_VALUE, new String[0]));
        values.put(name, argb);
        return this;
    }

    public FeatureModule stringList(String name, String... entries) {
        requireNewSetting(name);
        java.util.List<String> initial = java.util.List.of(entries);
        settings.put(name, new Setting(name, Kind.STRING_LIST, initial, 0, Integer.MAX_VALUE, new String[0]));
        values.put(name, initial);
        return this;
    }

    private void requireNewSetting(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Setting name cannot be blank");
        if (settings.containsKey(name)) throw new IllegalArgumentException("Duplicate setting: " + name);
    }

    public void actions(Runnable onEnable, Runnable onTick, Runnable onDisable) {
        this.enableAction = onEnable == null ? () -> { } : onEnable;
        this.tickAction = onTick == null ? () -> { } : onTick;
        this.disableAction = onDisable == null ? () -> { } : onDisable;
    }

    @Override protected void onEnable() { enableAction.run(); }
    @Override public void onClientTick() { tickAction.run(); }
    @Override protected void onDisable() { disableAction.run(); }

    public Object value(String setting) { return values.get(setting); }
    public Map<String, Setting> settings() { return Collections.unmodifiableMap(settings); }
    public Map<String, Object> values() { return Collections.unmodifiableMap(values); }

    public void setValue(String setting, Object value) {
        Setting definition = settings.get(setting);
        if (definition == null) throw new IllegalArgumentException("Unknown setting: " + setting);
        switch (definition.kind()) {
            case BOOLEAN -> {
                if (!(value instanceof Boolean)) throw new IllegalArgumentException("Expected boolean");
            }
            case NUMBER -> {
                if (!(value instanceof Number n) || !Double.isFinite(n.doubleValue()))
                    throw new IllegalArgumentException("Expected finite number");
                value = Math.max(definition.min(), Math.min(definition.max(), n.doubleValue()));
            }
            case MODE -> {
                if (!(value instanceof String s) || !java.util.List.of(definition.choices()).contains(s))
                    throw new IllegalArgumentException("Invalid mode");
            }
            case COLOR -> {
                if (!(value instanceof Number n) || !Double.isFinite(n.doubleValue()))
                    throw new IllegalArgumentException("Expected ARGB integer");
                value = n.intValue();
            }
            case KEYBIND -> {
                if (!(value instanceof Number n) || !Double.isFinite(n.doubleValue()))
                    throw new IllegalArgumentException("Expected key code");
                value = Math.max(0, Math.min(512, n.intValue()));
            }
            case STRING_LIST -> {
                if (!(value instanceof java.util.List<?> list) || list.stream().anyMatch(v -> !(v instanceof String)))
                    throw new IllegalArgumentException("Expected list of strings");
                value = list.stream().map(String.class::cast).toList();
            }
        }
        values.put(setting, value);
    }
}
