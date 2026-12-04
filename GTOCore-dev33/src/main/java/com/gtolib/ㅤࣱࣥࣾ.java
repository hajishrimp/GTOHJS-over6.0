package com.gtolib;

import com.gtolib.drone.client.DroneClient;
import com.gtolib.monitor.client.MonitorHudScreen;
import com.lowdragmc.lowdraglib.utils.Position;
import com.lowdragmc.lowdraglib.utils.Size;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.event.RenderGuiEvent.Post;
import net.minecraftforge.client.event.ScreenEvent.MouseScrolled.Pre;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import snownee.jade.overlay.TooltipRenderer;

final class ㅤࣱࣥࣾ {
    private static final int ㅤࣦࣵࣥ = -1521820;
    private static final Rect2i ㅤࣺ࣬ࣾ = new Rect2i(0, 0, 0, 0);
    private static final Rect2i ㅤ࣮࣭ࣺ = new Rect2i(0, 0, 0, 0);
    private static final Vector4f ㅤࣦࣨࣻ = new Vector4f();
    @Nullable
    private static BlockPos ㅤ࣯ࣴ࣪;
    private static int ㅤࣱࣳࣥ;
    private static int ㅤࣥࣼࣷ;
    private static int ㅤࣹࣳࣷ;
    private static int ㅤࣲ࣯ࣣ;
    private static int ㅤࣲࣦࣻ;
    private static int ㅤ࣭ࣤࣳ;

    private ㅤࣱࣥࣾ() {
    }

    static void ㅤࣦࣵࣥ(Post var0) {
        Minecraft var1 = Minecraft.getInstance();
        AABB var2 = ㅤࣲࣩࣧ.ㅤ࣮࣭ࣺ;
        ㅤࣰ࣯ࣶ.ㅤࣩࣸࣻ var3 = ㅤࣲࣩࣧ.ㅤࣦࣨࣻ;
        if (DroneClient.ㅤࣺ࣬ࣾ()
            && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE
            && var2 != null
            && var3 != null
            && !var1.options.hideGui
            && (var1.screen == null || var1.screen instanceof MonitorHudScreen)) {
            TooltipRenderer var4;
            if ((var4 = ㅤ࣪ࣳࣨ.ㅤࣦࣵࣥ(var3)) != null) {
                int var5 = var1.getWindow().getGuiScaledWidth();
                int var14 = var1.getWindow().getGuiScaledHeight();
                int var6;
                int var16;
                if (var2.contains(ㅤࣲࣩࣧ.ㅤ࣯ࣴ࣪, ㅤࣲࣩࣧ.ㅤࣱࣳࣥ, ㅤࣲࣩࣧ.ㅤࣥࣼࣷ)) {
                    var16 = var5 / 2;
                    var6 = var14 / 2;
                } else {
                    ㅤࣦࣨࣻ.set(
                        (float)((var2.minX + var2.maxX) * 0.5 - ㅤࣲࣩࣧ.ㅤ࣯ࣴ࣪),
                        (float)(var2.maxY - ㅤࣲࣩࣧ.ㅤࣱࣳࣥ),
                        (float)((var2.minZ + var2.maxZ) * 0.5 - ㅤࣲࣩࣧ.ㅤࣥࣼࣷ),
                        1.0F
                    );
                    ㅤࣲࣩࣧ.ㅤࣺ࣬ࣾ.transform(ㅤࣦࣨࣻ);
                    if (ㅤࣦࣨࣻ.w <= 0.001F) {
                        return;
                    }

                    var16 = Mth.clamp(Math.round((ㅤࣦࣨࣻ.x / ㅤࣦࣨࣻ.w + 1.0F) * var5 * 0.5F), 4, var5 - 4);
                    var6 = Mth.clamp(Math.round((1.0F - ㅤࣦࣨࣻ.y / ㅤࣦࣨࣻ.w) * var14 * 0.5F), 4, var14 - 4);
                }

                BlockPos var18;
                if (!(var18 = var3.hit().getBlockPos()).equals(ㅤ࣯ࣴ࣪)) {
                    ㅤ࣯ࣴ࣪ = var18;
                    ㅤࣱࣳࣥ = 0;
                }

                Vec2 var19 = var4.getSize();
                int var7 = Math.min(var5 - 16, Math.max(280, Mth.ceil(var19.x) + 116));
                int var8 = Math.min(96, var7 / 3);
                int var9 = var7 - var8 - 18;
                float var10 = Math.min(1.0F, var9 / var19.x);
                int var20 = Mth.ceil(var19.y * var10);
                int var11 = Math.min(Math.max(100, var20 + 12), Math.max(90, var14 / 2));
                var5 = Mth.clamp(var16 - var7 / 2, 8, Math.max(8, var5 - var7 - 8));
                int var15 = Mth.clamp(var6 - var11 - 14, 8, Math.max(8, var14 - var11 - 8));
                ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ, var5, var15, var7, var11);
                ㅤࣦࣵࣥ(ㅤ࣮࣭ࣺ, var5 + 6, var15 + 6, var9, var11 - 12);
                ㅤࣥࣼࣷ = Math.max(0, var20 - ㅤ࣮࣭ࣺ.getHeight());
                ㅤࣱࣳࣥ = Mth.clamp(ㅤࣱࣳࣥ, 0, ㅤࣥࣼࣷ);
                GuiGraphics var12 = var0.getGuiGraphics();
                int var13 = var6 >= var15 + var11 ? var15 + var11 + 7 : var15 - 7;
                ㅤࣦࣵࣥ(var12, var5 + var7 / 2, var6 >= var15 + var11 ? var15 + var11 : var15, var5 + var7 / 2, var13);
                ㅤࣦࣵࣥ(var12, var5 + var7 / 2, var13, var16, var13);
                ㅤࣦࣵࣥ(var12, var16, var13, var16, var6);
                var12.fill(var16 - 2, var6 - 2, var16 + 3, var6 + 3, -1521820);
                ㅤࣱࣹࣼ var17;
                (var17 = ㅤࣱࣹࣼ.ㅤࣦࣵࣥ(240)).ㅤࣦࣵࣥ(var12, ㅤࣺ࣬ࣾ);
                var12.renderOutline(var5, var15, var7, var11, -1521820);
                var12.enableScissor(ㅤ࣮࣭ࣺ.getX(), ㅤ࣮࣭ࣺ.getY(), ㅤ࣮࣭ࣺ.getX() + ㅤ࣮࣭ࣺ.getWidth(), ㅤ࣮࣭ࣺ.getY() + ㅤ࣮࣭ࣺ.getHeight());
                var12.pose().pushPose();
                var12.pose().translate(ㅤ࣮࣭ࣺ.getX(), ㅤ࣮࣭ࣺ.getY() - ㅤࣱࣳࣥ, 0.0F);
                var12.pose().scale(var10, var10, 1.0F);
                ㅤ࣪ࣳࣨ.ㅤࣦࣵࣥ(var12, var4);
                var12.pose().popPose();
                var12.disableScissor();
                if (ㅤࣥࣼࣷ > 0) {
                    int var23 = ㅤ࣮࣭ࣺ.getHeight();
                    int var21 = Math.max(6, var23 * var23 / var20);
                    var6 = ㅤ࣮࣭ࣺ.getY() + (var23 - var21) * ㅤࣱࣳࣥ / ㅤࣥࣼࣷ;
                    var12.fill(ㅤ࣮࣭ࣺ.getX() + var9 - 2, var6, ㅤ࣮࣭ࣺ.getX() + var9, var6 + var21, -1521820);
                }

                int var24 = var5 + var7 - var8 - 6;
                int var22 = var15 + 6;
                var6 = var11 - 12;
                var17.ㅤࣦࣵࣥ(var12, var24, var22, var8, var6);
                if (ㅤࣹࣳࣷ != var24 || ㅤࣲ࣯ࣣ != var22 || ㅤࣲࣦࣻ != var8 || ㅤ࣭ࣤࣳ != var6) {
                    ㅤࣹࣳࣷ = var24;
                    ㅤࣲ࣯ࣣ = var22;
                    ㅤࣲࣦࣻ = var8;
                    ㅤ࣭ࣤࣳ = var6;
                    ㅤࣲࣩࣧ.ㅤࣦࣵࣥ.setSelfPosition(new Position(var24, var22));
                    ㅤࣲࣩࣧ.ㅤࣦࣵࣥ.setSize(new Size(var8, var6));
                }

                ㅤࣲࣩࣧ.ㅤࣦࣵࣥ(var8, var6);
                var12.flush();
                ㅤࣲࣩࣧ.ㅤࣦࣵࣥ.drawInBackground(var12, -1, -1, var0.getPartialTick());
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Rect2i var0, int var1, int var2, int var3, int var4) {
        var0.setPosition(var1, var2);
        var0.setWidth(var3);
        var0.setHeight(var4);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3, int var4) {
        var0.fill(Math.min(var1, var3), Math.min(var2, var4), Math.max(var1, var3) + 1, Math.max(var2, var4) + 1, -1521820);
    }

    static void ㅤࣦࣵࣥ(Pre var0) {
        if (var0.getScreen() instanceof MonitorHudScreen
            && DroneClient.ㅤࣺ࣬ࣾ()
            && DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE
            && ㅤࣲࣩࣧ.ㅤ࣮࣭ࣺ != null
            && ㅤࣲࣩࣧ.ㅤࣦࣨࣻ != null
            && ㅤࣥࣼࣷ != 0) {
            if (ㅤ࣮࣭ࣺ.contains((int)var0.getMouseX(), (int)var0.getMouseY())) {
                ㅤࣱࣳࣥ = Mth.clamp(ㅤࣱࣳࣥ - (int)Math.signum(var0.getScrollDelta()) * 12, 0, ㅤࣥࣼࣷ);
                var0.setCanceled(true);
            }
        }
    }
}
