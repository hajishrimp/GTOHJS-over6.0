package com.gtolib;

import com.gtolib.monitor.client.HudPanelClient;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public interface ㅤ࣮ࣼࣻ extends HudPanelClient {
    ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ();

    @Override
    default boolean ㅤࣦࣵࣥ() {
        return true;
    }

    @Override
    default void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6) {
    }
}
