package com.gtolib.monitor.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public interface HudPanelClient {
    boolean ㅤࣦࣵࣥ();

    void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6);

    default void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6, int var7) {
        this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6);
    }

    default boolean ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2) {
        return false;
    }

    default boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, int var6) {
        return false;
    }

    default boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, int var6, double var7, double var9) {
        return false;
    }

    default boolean ㅤࣺ࣬ࣾ(Rect2i var1, double var2, double var4, int var6) {
        return false;
    }

    default boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, double var6) {
        return false;
    }

    default void ㅤࣦࣵࣥ(boolean var1) {
    }
}
