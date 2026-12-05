package dev.torn.client.module;

public enum ModuleCategory {
    COMBAT("Combat"), MOVEMENT("Movement"), PLAYER("Player"),
    VISUAL("Visual"), WORLD("World"), HUD("HUD"), MISC("Misc");

    private final String displayName;

    ModuleCategory(String displayName) { this.displayName = displayName; }
    public String displayName() { return displayName; }
}
