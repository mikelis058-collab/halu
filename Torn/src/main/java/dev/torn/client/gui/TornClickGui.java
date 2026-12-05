package dev.torn.client.gui;

import dev.torn.client.TornClient;
import dev.torn.client.module.ClientModule;
import dev.torn.client.module.ModuleCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** First-pass native screen: compact category navigation and functional module toggles. */
public final class TornClickGui extends Screen {
    private static final int PANEL_WIDTH = 430;
    private static final int PANEL_HEIGHT = 280;
    private ModuleCategory selected = ModuleCategory.VISUAL;
    private final List<Button> moduleButtons = new ArrayList<>();
    private int panelLeft;
    private int panelTop;

    public TornClickGui() { super(Component.literal("Torn")); }

    @Override
    protected void init() {
        panelLeft = (width - PANEL_WIDTH) / 2;
        panelTop = (height - PANEL_HEIGHT) / 2;
        rebuildButtons();
    }

    private void rebuildButtons() {
        clearWidgets();
        moduleButtons.clear();
        int x = panelLeft + 12;
        int y = panelTop + 62;
        for (ModuleCategory category : ModuleCategory.values()) {
            final ModuleCategory target = category;
            addRenderableWidget(Button.builder(Component.literal(category.displayName()), b -> {
                selected = target;
                rebuildButtons();
            }).bounds(x, panelTop + 31, 57, 20).build());
            x += 59;
        }
        int row = 0;
        for (ClientModule module : TornClient.MODULES.inCategory(selected)) {
            int buttonY = y + row * 25;
            Button button = Button.builder(label(module), b -> {
                module.toggle();
                b.setMessage(label(module));
            }).bounds(panelLeft + 14, buttonY, 190, 21).build();
            moduleButtons.add(button);
            addRenderableWidget(button);
            row++;
        }
    }

    private Component label(ClientModule module) {
        return Component.literal((module.enabled() ? "[ON]  " : "[OFF] ") + module.name());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.fill(panelLeft, panelTop, panelLeft + PANEL_WIDTH, panelTop + PANEL_HEIGHT, 0xF0181A22);
        graphics.fill(panelLeft, panelTop, panelLeft + PANEL_WIDTH, panelTop + 2, 0xFF9A75FF);
        graphics.drawString(font, "TORN", panelLeft + 14, panelTop + 12, 0xFFFFFFFF, false);
        graphics.drawString(font, "CLIENT  /  " + TornClient.themeName().toUpperCase(), panelLeft + 74, panelTop + 14, 0xFFAAA9B8, false);
        graphics.drawString(font, selected.displayName(), panelLeft + 218, panelTop + 67, 0xFFFFFFFF, false);
        graphics.drawString(font, "Right Shift  •  close", panelLeft + 14, panelTop + PANEL_HEIGHT - 17, 0xFF8F91A3, false);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() {
        TornClient.notify("GUI closed");
        super.onClose();
    }
}
