package com.gtolib.api.ae2.gui;

import appeng.client.gui.Icon;
import appeng.client.gui.style.Blitter;
import net.minecraft.client.gui.GuiGraphics;

public final class MePanelFrame {
    private static final Blitter ㅤ࣭ࣤࣳ;
    private static final Blitter ㅤࣰࣥࣳ = (ㅤ࣭ࣤࣳ = Blitter.texture("guis/me_panel.png").src(0, 0, 101, 112)).copy().src(0, 0, 11, 31);
    private static final Blitter ㅤ࣭ࣩࣶ = ㅤ࣭ࣤࣳ.copy().src(11, 0, 81, 31);
    private static final Blitter ㅤࣹࣦ࣪ = ㅤ࣭ࣤࣳ.copy().src(92, 0, 9, 31);
    private static final Blitter ㅤࣲࣶࣥ = ㅤ࣭ࣤࣳ.copy().src(0, 31, 11, 72);
    private static final Blitter ㅤࣩࣴࣻ = ㅤ࣭ࣤࣳ.copy().src(92, 31, 9, 72);
    private static final Blitter ㅤ࣮ࣽࣨ = ㅤ࣭ࣤࣳ.copy().src(11, 31, 9, 4);
    private static final Blitter ㅤࣹ࣪ࣵ = ㅤ࣭ࣤࣳ.copy().src(11, 35, 9, 64);
    private static final Blitter ㅤ࣫ࣼࣴ = ㅤ࣭ࣤࣳ.copy().src(11, 99, 9, 4);
    private static final Blitter ㅤࣱࣾࣧ = ㅤ࣭ࣤࣳ.copy().src(0, 103, 11, 9);
    private static final Blitter ㅤࣰࣶࣷ = ㅤ࣭ࣤࣳ.copy().src(11, 103, 81, 9);
    private static final Blitter ㅤࣩ࣭ࣨ = ㅤ࣭ࣤࣳ.copy().src(92, 103, 9, 9);
    public static final int ㅤࣦࣵࣥ = 31;
    public static final int ㅤࣺ࣬ࣾ = 9;
    public static final int ㅤ࣮࣭ࣺ = 11;
    public static final int ㅤࣦࣨࣻ = 9;
    public static final int ㅤ࣯ࣴ࣪ = 9;
    public static final int ㅤࣱࣳࣥ = 20;
    public static final Blitter ㅤࣥࣼࣷ = Blitter.texture("guis/me2in1_resize_grip.png", 8, 8).src(0, 0, 8, 8);
    public static final int ㅤࣹࣳࣷ = 8;
    public static final Blitter ㅤࣲ࣯ࣣ = Icon.WRENCH_DISABLED.getBlitter();
    public static final Blitter ㅤࣲࣦࣻ = Icon.WRENCH.getBlitter();

    private MePanelFrame() {
    }

    public static void draw(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        BlitterHelper var5;
        (var5 = BlitterHelper.of(var0)).ㅤࣦࣵࣥ(ㅤࣰࣥࣳ, ㅤ࣭ࣩࣶ, ㅤࣹࣦ࣪, var1, var2, var3, 31);
        var2 += 31;
        ㅤࣲࣶࣥ.copy().dest(var1, var2, 11, var4).blit(var0);
        ㅤࣩࣴࣻ.copy().dest(var1 + var3 - 9, var2, 9, var4).blit(var0);
        var5.ㅤࣺ࣬ࣾ(ㅤ࣮ࣽࣨ, ㅤࣹ࣪ࣵ, ㅤ࣫ࣼࣴ, var1 + 11, var2, 9, var4);
        var5.ㅤࣦࣵࣥ(ㅤࣱࣾࣧ, ㅤࣰࣶࣷ, ㅤࣩ࣭ࣨ, var1, var2 + var4, var3, 9);
    }

    public static int ㅤࣦࣵࣥ(int var0) {
        return var0 + 31 + 9;
    }
}
