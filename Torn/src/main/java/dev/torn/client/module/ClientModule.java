package dev.torn.client.module;

import java.util.Objects;

/** Base type for a user-toggleable Torn feature. */
public abstract class ClientModule {
    private final String name;
    private final String description;
    private final ModuleCategory category;
    private boolean enabled;
    private int keyCode;

    protected ClientModule(String name, String description, ModuleCategory category) {
        this.name = Objects.requireNonNull(name);
        this.description = Objects.requireNonNull(description);
        this.category = Objects.requireNonNull(category);
    }

    public final String name() { return name; }
    public final String description() { return description; }
    public final ModuleCategory category() { return category; }
    public final boolean enabled() { return enabled; }
    public final int keyCode() { return keyCode; }
    public final void setKeyCode(int keyCode) { this.keyCode = keyCode; }

    public final void toggle() { setEnabled(!enabled); }

    public final void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        if (enabled) {
            onEnable();
            this.enabled = true;
        } else {
            this.enabled = false;
            onDisable();
        }
    }

    protected void onEnable() { }
    protected void onDisable() { }
    public void onClientTick() { }
}
