package dev.torn.client;

import dev.torn.client.config.TornConfig;
import dev.torn.client.gui.TornClickGui;
import dev.torn.client.module.ClientModule;
import dev.torn.client.module.ModuleCategory;
import dev.torn.client.module.ModuleManager;
import dev.torn.client.module.ModuleCatalog;
import dev.torn.client.theme.ThemeManager;
import dev.torn.client.bot.BotController;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.KeyMapping.Category;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TornClient implements ClientModInitializer {
    public static final String MOD_ID = "torn";
    public static final Logger LOGGER = LoggerFactory.getLogger("Torn");
    public static final ModuleManager MODULES = new ModuleManager();
    public static final BotController BOTS = new BotController();
    private static KeyMapping clickGuiKey;
    private static String themeName = "Nebula";

    @Override
    public void onInitializeClient() {
        MODULES.register(new ClientModule("ClickGUI", "Open the Torn module interface", ModuleCategory.MISC) { });
        ModuleCatalog.registerAll(MODULES);
        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.torn.clickgui", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                Category.register(ResourceLocation.fromNamespaceAndPath(MOD_ID, "main"))));
        TornConfig.load();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.consumeClick()) {
                if (client.screen == null) client.setScreen(new TornClickGui());
                else if (client.screen instanceof TornClickGui) client.setScreen(null);
            }
            MODULES.tick();
        });
        LOGGER.info("Torn {} initialized", "0.1.0");
    }

    public static String themeName() { return themeName; }
    public static void setThemeName(String name) {
        themeName = ThemeManager.get(name).name();
    }
    public static void notify(String message) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null) client.player.displayClientMessage(Component.literal("[Torn] " + message), false);
    }
}
