package pl.visualsy.plus.core;

import pl.visualsy.plus.combat.*;
import pl.visualsy.plus.hud.*;

import java.util.ArrayList;
import java.util.List;

public final class Modules {
    private Modules() {}

    public static final List<Module> ALL = new ArrayList<>();

    public static GuiSettings gui;
    public static HudStyle style;
    public static ComboCounter combo;
    public static CustomCrosshair crosshair;
    public static TotemPop totemPop;
    public static HitColor hitColor;

    private static <T extends Module> T reg(T m) {
        m.defEnabled = m.enabled;
        ALL.add(m);
        return m;
    }

    public static void init() {
        if (!ALL.isEmpty()) return;
        gui = reg(new GuiSettings());

        // Combat
        reg(new HitMarker());
        reg(new DamageNumbers());
        reg(new HitParticles());
        reg(new HitBubbles());
        reg(new TargetEsp());
        totemPop = reg(new TotemPop());
        hitColor = reg(new HitColor());
        reg(new HitboxCustomizer());

        // HUD
        style = reg(new HudStyle());
        reg(new Watermark());
        reg(new TargetHud());
        reg(new Potions());
        reg(new Cooldowns());
        combo = reg(new ComboCounter());
        reg(new CooldownRing());
        crosshair = reg(new CustomCrosshair());
    }
}
