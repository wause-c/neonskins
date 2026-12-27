package neon;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class Menu extends Screen {
    private static final String[] IDS = {null, "netherite", "diamond", "iron", "golden"};
    private static final String[] NAMES = {"Обычный", "Неон", "Лёд", "Сталь", "Огонь"};

    public Menu() { super(Component.literal("Neon Skins")); }

    @Override
    protected void init() {
        int x = width / 2 - 70, y = height / 2 - 60;
        for (int i = 0; i < IDS.length; i++) {
            final int n = i;
            addRenderableWidget(Button.builder(Component.literal(NAMES[i]), b -> Mod.skin = IDS[n])
                    .bounds(x, y + i * 24, 140, 20).build());
        }
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        int cx = width / 2, cy = height / 2;
        g.fill(cx - 100, cy - 92, cx + 100, cy + 72, 0xF0181620);
        g.fill(cx - 100, cy - 92, cx + 100, cy - 90, 0xFFB56CFF);
        g.drawCenteredString(font, "NEON SKINS · Мечи", cx, cy - 80, 0xFFFFFFFF);
        super.render(g, mx, my, delta);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
