package com.gtolib;

import com.gregtechceu.gtceu.uipro.styletemplate.WidgetIconAtlas;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
final class ㅤࣩࣹࣾ {
    static final int ㅤࣦࣵࣥ = 16;
    private static final WidgetIconAtlas ㅤ࣭ࣤࣳ;
    static final IGuiTexture ㅤࣺ࣬ࣾ = (ㅤ࣭ࣤࣳ = new WidgetIconAtlas(GTOCore.id("textures/gui/quest_icons.png"), 4)).pixelIcon(0, 0);
    static final IGuiTexture ㅤ࣮࣭ࣺ = ㅤ࣭ࣤࣳ.pixelIcon(0, 1);
    static final IGuiTexture ㅤࣦࣨࣻ = ㅤ࣭ࣤࣳ.pixelIcon(1, 0);
    static final IGuiTexture ㅤ࣯ࣴ࣪ = ㅤ࣭ࣤࣳ.pixelIcon(1, 1);
    static final IGuiTexture ㅤࣱࣳࣥ = ㅤ࣭ࣤࣳ.pixelIcon(2, 0);
    static final IGuiTexture ㅤࣥࣼࣷ = ㅤ࣭ࣤࣳ.pixelIcon(2, 1);
    static final IGuiTexture ㅤࣹࣳࣷ = ㅤ࣭ࣤࣳ.pixelIcon(2, 2);
    static final IGuiTexture ㅤࣲ࣯ࣣ = ㅤ࣭ࣤࣳ.pixelIcon(3, 1);
    static final IGuiTexture ㅤࣲࣦࣻ = ㅤ࣭ࣤࣳ.pixelIcon(3, 2);

    private ㅤࣩࣹࣾ() {
    }

    static void ㅤࣦࣵࣥ(GuiGraphics var0, IGuiTexture var1, int var2, int var3) {
        var1.draw(var0, 0, 0, var2, var3, 16, 16);
    }
}
