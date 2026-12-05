package dev.torn.client.theme;

import java.util.List;

/** Original Torn color presets inspired by a compact dark client aesthetic. */
public final class ThemeManager {
    public record Theme(String name, int primary, int secondary, int background) { }
    private static final List<Theme> THEMES = List.of(
            new Theme("Nebula", 0xFF9A75FF, 0xFF58C7E8, 0xF0181A22),
            new Theme("Cyberpunk", 0xFFFF4FD8, 0xFF43E8FF, 0xF0161020),
            new Theme("Amber", 0xFFFFB347, 0xFFFF7043, 0xF01D1914),
            new Theme("Glacier", 0xFF83D8FF, 0xFFB8F2FF, 0xF0121D27),
            new Theme("Aurora", 0xFF63E6BE, 0xFF9B8CFF, 0xF0141D22),
            new Theme("Frosted Blur", 0xFFB8C7D9, 0xFF8DA8C7, 0xD91B2430),
            new Theme("Clean White", 0xFF343B4A, 0xFF697386, 0xF0E9EDF3),
            new Theme("Dark OLED", 0xFFB28DFF, 0xFF65D6C4, 0xF0000000),
            new Theme("Rose", 0xFFFF8FAB, 0xFFFFC2D1, 0xF01D1720),
            new Theme("Mint", 0xFF68DDB5, 0xFFB4F1D8, 0xF0131E1A),
            new Theme("Ruby", 0xFFFF647C, 0xFFFFA0A8, 0xF01F1418),
            new Theme("Sapphire", 0xFF6D9EFF, 0xFF9FC3FF, 0xF0121928),
            new Theme("Lime", 0xFFB5E853, 0xFFD8F58A, 0xF0191E12),
            new Theme("Violet", 0xFFB58CFF, 0xFFD0B6FF, 0xF0191424),
            new Theme("Ocean", 0xFF38BDF8, 0xFF2DD4BF, 0xF0101D25),
            new Theme("Copper", 0xFFD99A6C, 0xFFF0C49A, 0xF0201915)
    );
    private ThemeManager() { }
    public static List<Theme> all() { return THEMES; }
    public static Theme get(String name) {
        if (name == null || name.isBlank()) return THEMES.get(0);
        return THEMES.stream().filter(t -> t.name().equalsIgnoreCase(name)).findFirst().orElse(THEMES.get(0));
    }
}
