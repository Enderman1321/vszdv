package pl.visualsy.plus.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import pl.visualsy.plus.core.ConfigManager;
import pl.visualsy.plus.core.Module;
import pl.visualsy.plus.core.Modules;
import pl.visualsy.plus.core.UI;
import pl.visualsy.plus.hud.HudModule;

/** Drag HUD elements around. The real HUD stays visible underneath. */
public class HudEditor extends Screen {
    private HudModule drag;
    private int ox, oy;

    public HudEditor() {
        super(Text.literal("HUD editor"));
    }

    @Override
    public boolean shouldPause() { return false; }

    @Override
    public void renderBackground(DrawContext c, int mx, int my, float delta) {
        c.fill(0, 0, width, height, 0x55000000);
    }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        super.render(c, mx, my, delta);
        for (Module m : Modules.ALL) {
            if (!(m instanceof HudModule h) || !h.enabled) continue;
            boolean hov = mx >= h.x && mx < h.x + h.w && my >= h.y && my < h.y + h.h;
            int col = (h == drag || hov) ? UI.accent(255) : 0xAAFFFFFF;
            c.fill(h.x, h.y, h.x + h.w, h.y + h.h, 0x22FFFFFF);
            c.drawBorder(h.x, h.y, h.w, h.h, col);
            UI.text(c, h.name, h.x + 2, h.y - 10, col, true);
        }
        String hint = "Drag elements with the mouse  |  ESC to save and close";
        UI.text(c, hint, (width - UI.w(hint)) / 2, 8, 0xFFFFFFFF, true);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        if (btn == 0) {
            for (int i = Modules.ALL.size() - 1; i >= 0; i--) {
                if (!(Modules.ALL.get(i) instanceof HudModule h) || !h.enabled) continue;
                if (mx >= h.x && mx < h.x + h.w && my >= h.y && my < h.y + h.h) {
                    drag = h;
                    ox = (int) mx - h.x;
                    oy = (int) my - h.y;
                    return true;
                }
            }
        }
        return super.mouseClicked(mx, my, btn);
    }

    @Override
    public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
        if (drag != null) {
            drag.x = Math.max(0, Math.min((int) mx - ox, width - drag.w));
            drag.y = Math.max(0, Math.min((int) my - oy, height - drag.h));
            return true;
        }
        return super.mouseDragged(mx, my, btn, dx, dy);
    }

    @Override
    public boolean mouseReleased(double mx, double my, int btn) {
        drag = null;
        return super.mouseReleased(mx, my, btn);
    }

    @Override
    public void close() {
        ConfigManager.saveCurrent();
        super.close();
    }
}
