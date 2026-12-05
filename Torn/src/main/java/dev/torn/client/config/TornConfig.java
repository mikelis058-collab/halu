package dev.torn.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import dev.torn.client.TornClient;
import dev.torn.client.module.ClientModule;
import dev.torn.client.module.FeatureModule;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Small, crash-safe JSON config store. Files live in .minecraft/torn/configs/. */
public final class TornConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path DIRECTORY = FabricLoader.getInstance().getGameDir().resolve("torn").resolve("configs");
    private static final Path DEFAULT_FILE = DIRECTORY.resolve("default.json");

    private TornConfig() { }

    public static void save() {
        JsonObject root = new JsonObject();
        JsonObject modules = new JsonObject();
        for (ClientModule module : TornClient.MODULES.all()) {
            JsonObject entry = new JsonObject();
            entry.addProperty("enabled", module.enabled());
            entry.addProperty("key", module.keyCode());
            if (module instanceof FeatureModule feature) {
                JsonObject settings = new JsonObject();
                for (var setting : feature.values().entrySet()) {
                    Object value = setting.getValue();
                    if (value instanceof Boolean b) settings.addProperty(setting.getKey(), b);
                    else if (value instanceof Number n) settings.addProperty(setting.getKey(), n);
                    else if (value instanceof String text) settings.addProperty(setting.getKey(), text);
                    else if (value instanceof java.util.List<?> list) {
                        JsonArray array = new JsonArray();
                        list.forEach(item -> array.add(String.valueOf(item)));
                        settings.add(setting.getKey(), array);
                    }
                }
                entry.add("settings", settings);
            }
            modules.add(module.name(), entry);
        }
        root.add("modules", modules);
        root.addProperty("theme", TornClient.themeName());
        try {
            Files.createDirectories(DIRECTORY);
            Path temp = DIRECTORY.resolve("default.json.tmp");
            Files.writeString(temp, GSON.toJson(root), StandardCharsets.UTF_8);
            try {
                Files.move(temp, DEFAULT_FILE, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                        java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicMoveUnavailable) {
                Files.move(temp, DEFAULT_FILE, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            TornClient.LOGGER.error("Could not save Torn configuration", exception);
        }
    }

    public static void load() {
        if (!Files.isRegularFile(DEFAULT_FILE)) return;
        try {
            JsonObject root = GSON.fromJson(Files.readString(DEFAULT_FILE), JsonObject.class);
            if (root == null) return;
            if (root.has("theme")) TornClient.setThemeName(root.get("theme").getAsString());
            JsonObject modules = root.getAsJsonObject("modules");
            if (modules == null) return;
            for (ClientModule module : TornClient.MODULES.all()) {
                if (!modules.has(module.name())) continue;
                JsonObject entry = modules.getAsJsonObject(module.name());
                if (entry.has("key")) module.setKeyCode(Math.max(0, Math.min(512, entry.get("key").getAsInt())));
                boolean shouldEnable = entry.has("enabled") ? entry.get("enabled").getAsBoolean() : module.enabled();
                if (module instanceof FeatureModule feature && entry.has("settings")) {
                    JsonObject savedSettings = entry.getAsJsonObject("settings");
                    for (var definition : feature.settings().values()) {
                        if (!savedSettings.has(definition.name())) continue;
                        JsonElement value = savedSettings.get(definition.name());
                        try {
                            Object decoded = switch (definition.kind()) {
                                case BOOLEAN -> value.getAsBoolean();
                                case NUMBER, COLOR, KEYBIND -> value.getAsDouble();
                                case MODE -> value.getAsString();
                                case STRING_LIST -> {
                                    java.util.ArrayList<String> items = new java.util.ArrayList<>();
                                    value.getAsJsonArray().forEach(item -> items.add(item.getAsString()));
                                    yield items;
                                }
                            };
                            feature.setValue(definition.name(), decoded);
                        } catch (RuntimeException invalidSetting) {
                            TornClient.LOGGER.warn("Ignoring invalid setting {} for {}", definition.name(), module.name());
                        }
                    }
                }
                try {
                    module.setEnabled(shouldEnable);
                } catch (RuntimeException activationFailure) {
                    TornClient.LOGGER.warn("Could not enable module {} from config", module.name(), activationFailure);
                }
            }
        } catch (Exception exception) {
            TornClient.LOGGER.error("Could not load Torn configuration", exception);
        }
    }
}
