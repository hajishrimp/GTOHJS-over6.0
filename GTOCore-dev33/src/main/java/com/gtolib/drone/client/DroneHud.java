package com.gtolib.drone.client;

import com.gtolib.ㅤࣱࣤࣨ;
import com.gtolib.ㅤࣲ࣭࣫;
import com.gtolib.ㅤࣱࣹࣼ;
import com.gtolib.ㅤࣻࣽࣨ;
import com.gtolib.monitor.client.HudPanelClient;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class DroneHud implements HudPanelClient {
    public static final DroneHud MODE = new DroneHud(0, "gtocore.drone.mode");
    public static final DroneHud SPEED = new DroneHud(1, "gtocore.drone.speed");
    public static final DroneHud PREVIEW = new DroneHud(2, "gtocore.drone.preview");
    public static final DroneHud POWER = new DroneHud(3, "gtocore.drone.power");
    public static final DroneHud SEARCH = new DroneHud(4, "gtocore.drone.search");
    private static final Component[] ㅤࣥࣼࣷ = new Component[]{
        Component.translatable("gtocore.drone.interact"), Component.translatable("gtocore.drone.model"), Component.translatable("gtocore.drone.observe")
    };
    private static final Component[] ㅤࣹࣳࣷ = new Component[]{
        Component.translatable("gtocore.drone.rectangle"),
        Component.translatable("gtocore.drone.circle"),
        Component.translatable("gtocore.drone.build"),
        Component.translatable("gtocore.drone.capture")
    };
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.drone.exit");
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.drone.magnet_on");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.drone.magnet_off");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.drone.magnet_tooltip");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.drone.preview_controls");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.drone.search_configure");
    private static final StringBuilder ㅤࣲࣶࣥ = new StringBuilder(4);
    public static final int ㅤࣱࣳࣥ = 34;
    private static final int ㅤࣩࣴࣻ = 5;
    private static final int ㅤ࣮ࣽࣨ = 18;
    private static final int ㅤࣹ࣪ࣵ = 10;
    private final int ㅤ࣫ࣼࣴ;
    private final Component ㅤࣱࣾࣧ;
    private final Rect2i ㅤࣰࣶࣷ = new Rect2i(0, 0, 0, 0);
    private final Rect2i ㅤࣩ࣭ࣨ = new Rect2i(0, 0, 0, 0);
    private final Rect2i[] ㅤ࣬ࣾࣨ = new Rect2i[]{new Rect2i(0, 0, 0, 0), new Rect2i(0, 0, 0, 0), new Rect2i(0, 0, 0, 0), new Rect2i(0, 0, 0, 0)};
    private boolean ㅤࣲ࣮ࣤ;
    private boolean ㅤࣶࣵࣤ;
    private boolean ㅤࣲࣦࣵ;
    private int ㅤࣶࣾࣷ = -1;
    private String ㅤ࣬ࣻࣤ = "";
    private MultiLineLabel ㅤࣶࣻࣧ = MultiLineLabel.EMPTY;
    private Language ㅤࣳࣥࣸ;
    private int ㅤࣺ࣪ࣼ;
    private Language ㅤࣶࣹࣳ;
    private List<FormattedCharSequence> ㅤ࣯࣫ࣼ = Collections.emptyList();

    private DroneHud(int var1, String var2) {
        this.ㅤ࣫ࣼࣴ = var1;
        this.ㅤࣱࣾࣧ = Component.translatable(var2);
    }

    @Override
    public boolean ㅤࣦࣵࣥ() {
        return DroneClient.ㅤࣺ࣬ࣾ()
            && !(Minecraft.getInstance().screen instanceof ㅤࣱࣤࣨ)
            && (this.ㅤ࣫ࣼࣴ != 2 || DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.MODEL)
            && (this.ㅤ࣫ࣼࣴ != 4 || DroneClient.ㅤࣦࣨࣻ() == ㅤࣲ࣭࣫.OBSERVE);
    }

    private void ㅤࣦࣵࣥ(Rect2i var1) {
        int var2 = var1.getWidth();
        int var3 = var1.getHeight();
        ㅤࣦࣵࣥ(this.ㅤࣰࣶࣷ, 0, 0, var2, var3);
        if (this.ㅤ࣫ࣼࣴ == 0) {
            for (int var6 = 0; var6 < 4; var6++) {
                ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[var6], 5, 20 + var6 * 18, var2 - 10, 17);
            }
        } else if (this.ㅤ࣫ࣼࣴ == 1) {
            ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[0], 8, 36, var2 - 16, 6);
            ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[1], 5, 52, var2 - 10, 17);
        } else if (this.ㅤ࣫ࣼࣴ != 2) {
            if (this.ㅤ࣫ࣼࣴ == 4) {
                ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[0], 5, 40, var2 - 10, 17);
            }
        } else {
            int var4 = (var2 - 15) / 2;

            for (int var5 = 0; var5 < 4; var5++) {
                ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[var5], 5 + var5 % 2 * (var4 + 5), 20 + var5 / 2 * 18, var4, 17);
            }

            ㅤࣦࣵࣥ(this.ㅤࣩ࣭ࣨ, var1.getX() + 5, var1.getY() + 60, Math.max(1, var2 - 10), Math.max(1, var3 - 80));
        }
    }

    private static void ㅤࣦࣵࣥ(Rect2i var0, int var1, int var2, int var3, int var4) {
        var0.setPosition(var1, var2);
        var0.setWidth(var3);
        var0.setHeight(var4);
    }

    @Override
    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6) {
        this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6, 204);
    }

    @Override
    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6, int var7) {
        this.ㅤࣦࣵࣥ(var2);
        ㅤࣱࣹࣼ var17 = ㅤࣱࣹࣼ.ㅤࣦࣵࣥ(var7);
        Font var8 = Minecraft.getInstance().font;
        int var9 = var2.getX();
        int var10 = var2.getY();
        int var11 = var6 ? var3 - var9 : -1;
        int var12 = var6 ? var4 - var10 : -1;
        int var13 = var2.getWidth();
        int var16 = var2.getHeight();
        var1.pose().pushPose();
        var1.pose().translate(var9, var10, 0.0F);
        var17.ㅤࣦࣵࣥ(var1, this.ㅤࣰࣶࣷ);
        var1.drawString(var8, this.ㅤࣱࣾࣧ, 5, 6, var17.ㅤࣺ࣬ࣾ, false);
        switch (this.ㅤ࣫ࣼࣴ) {
            case 0:
                for (int var20 = 0; var20 < 3; var20++) {
                    ㅤࣦࣵࣥ(var17, var1, this.ㅤ࣬ࣾࣨ[var20], ㅤࣥࣼࣷ[var20], var11, var12, true, var20 == DroneClient.ㅤࣦࣨࣻ().ordinal());
                }

                ㅤࣦࣵࣥ(var17, var1, this.ㅤ࣬ࣾࣨ[3], ㅤࣲ࣯ࣣ, var11, var12, true, false);
                break;
            case 1:
                var1.drawString(var8, DroneClient.ㅤࣰࣥࣳ(), 8, 22, var17.ㅤ࣮࣭ࣺ, false);
                Rect2i var19;
                int var24 = Math.round(((var19 = this.ㅤ࣬ࣾࣨ[0]).getWidth() - 5) * DroneClient.ㅤࣹࣳࣷ() / DroneClient.ㅤࣲ࣯ࣣ());
                var17.ㅤࣦࣵࣥ(var1, var19, var24, var19.getX() + var24, 5, this.ㅤࣲ࣮ࣤ);
                ㅤࣦࣵࣥ(var17, var1, this.ㅤ࣬ࣾࣨ[1], DroneClient.ㅤࣲࣦࣻ() ? ㅤࣲࣦࣻ : ㅤ࣭ࣤࣳ, var11, var12, true, DroneClient.ㅤࣲࣦࣻ());
                break;
            case 2:
                for (int var18 = 0; var18 < 4; var18++) {
                    boolean var23 = var18 != 3 || DroneClient.ㅤࣲࣶࣥ().ㅤ࣮࣭ࣺ();
                    ㅤࣦࣵࣥ(var17, var1, this.ㅤ࣬ࣾࣨ[var18], ㅤࣹࣳࣷ[var18], var11, var12, var23, var18 == (DroneClient.ㅤࣩࣴࣻ() ? 1 : 0));
                }

                var1.enableScissor(var9 + 10, var10 + var16 - 16, var9 + var13 - 10, var10 + var16);
                var1.drawString(var8, DroneClient.ㅤࣲࣶࣥ().ㅤࣺ࣬ࣾ(), 10, var16 - 14, var17.ㅤ࣮࣭ࣺ, false);
                var1.disableScissor();
                break;
            case 3:
                var1.drawString(var8, DroneClient.ㅤ࣭ࣩࣶ(), 5, 20, var17.ㅤ࣮࣭ࣺ, false);
                float var14;
                int var15 = (int)Math.floor((var14 = Math.clamp(DroneClient.ㅤࣹࣦ࣪(), 0.0F, 1.0F)) * 100.0F);
                if (this.ㅤࣶࣾࣷ != var15) {
                    this.ㅤࣶࣾࣷ = var15;
                    ㅤࣲࣶࣥ.setLength(0);
                    this.ㅤ࣬ࣻࣤ = ㅤࣲࣶࣥ.append(var15).append('%').toString();
                }

                var17.ㅤࣦࣵࣥ(var1, 5, 34, var13 - 10, var14, this.ㅤ࣬ࣻࣤ);
                break;
            case 4:
                var1.enableScissor(var9 + 5, var10 + 19, var9 + var13 - 5, var10 + 36);
                var1.drawString(var8, DroneClient.ㅤࣱࣳࣥ(), 5, 23, var17.ㅤ࣮࣭ࣺ, false);
                var1.disableScissor();
                ㅤࣦࣵࣥ(var17, var1, this.ㅤ࣬ࣾࣨ[0], ㅤࣹࣦ࣪, var11, var12, true, false);
        }

        var1.pose().popPose();
        if (this.ㅤ࣫ࣼࣴ == 2) {
            DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(var1, this.ㅤࣩ࣭ࣨ, var6 ? var3 : -1, var6 ? var4 : -1, var5, this.ㅤࣲࣦࣵ);
            if (this.ㅤࣲࣦࣵ && var6 && DroneClient.ㅤࣲࣶࣥ().ㅤ࣮࣭ࣺ()) {
                int var21 = var13 - 20;
                Language var25 = Language.getInstance();
                if (this.ㅤࣺ࣪ࣼ != var21 || this.ㅤࣳࣥࣸ != var25) {
                    this.ㅤࣶࣻࣧ = MultiLineLabel.create(var8, ㅤ࣭ࣩࣶ, var21);
                    this.ㅤࣺ࣪ࣼ = var21;
                    this.ㅤࣳࣥࣸ = var25;
                }

                var1.enableScissor(this.ㅤࣩ࣭ࣨ.getX(), this.ㅤࣩ࣭ࣨ.getY(), this.ㅤࣩ࣭ࣨ.getX() + this.ㅤࣩ࣭ࣨ.getWidth(), this.ㅤࣩ࣭ࣨ.getY() + this.ㅤࣩ࣭ࣨ.getHeight());
                this.ㅤࣶࣻࣧ.renderLeftAlignedNoShadow(var1, var9 + 10, var10 + var16 - 22 - this.ㅤࣶࣻࣧ.getLineCount() * 9, 9, var17.ㅤ࣮࣭ࣺ);
                var1.disableScissor();
            }
        }

        if (var6) {
            if (this.ㅤ࣫ࣼࣴ == 1 && this.ㅤ࣬ࣾࣨ[1].contains(var11, var12)) {
                Language var22 = Language.getInstance();
                if (this.ㅤࣶࣹࣳ != var22) {
                    this.ㅤ࣯࣫ࣼ = var8.split(ㅤࣰࣥࣳ, 220);
                    this.ㅤࣶࣹࣳ = var22;
                }

                var1.renderTooltip(var8, this.ㅤ࣯࣫ࣼ, var3, var4);
            }

            if (this.ㅤ࣫ࣼࣴ == 4 && var11 >= 0 && var11 < var13 && var12 >= 19 && var12 < 36) {
                var1.renderTooltip(var8, DroneClient.ㅤࣱࣳࣥ(), var3, var4);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ㅤࣱࣹࣼ var0, GuiGraphics var1, Rect2i var2, Component var3, int var4, int var5, boolean var6, boolean var7) {
        Font var8 = Minecraft.getInstance().font;
        var0.ㅤࣦࣵࣥ(var1, var2, var2.contains(var4, var5), var6, false);
        if (var7) {
            var1.renderOutline(var2.getX(), var2.getY(), var2.getWidth(), var2.getHeight(), var0.ㅤࣦࣨࣻ);
        }

        var1.drawCenteredString(
            var8, var3, var2.getX() + var2.getWidth() / 2, var2.getY() + (var2.getHeight() - 9) / 2, !var6 ? var0.ㅤࣱࣳࣥ : (var7 ? var0.ㅤࣦࣨࣻ : var0.ㅤࣺ࣬ࣾ)
        );
    }

    @Override
    public boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, int var6) {
        if (!this.ㅤࣦࣵࣥ()) {
            return false;
        }

        this.ㅤࣦࣵࣥ(var1);
        double var7 = var2 - var1.getX();
        double var9 = var4 - var1.getY();
        if (var6 == 0 && this.ㅤ࣫ࣼࣴ == 0) {
            for (int var13 = 0; var13 < 4; var13++) {
                if (ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[var13], var7, var9)) {
                    if (var13 == 3) {
                        DroneClient.ㅤࣦࣵࣥ(true);
                    } else {
                        DroneClient.ㅤࣦࣵࣥ(ㅤࣲ࣭࣫.values()[var13]);
                    }

                    return true;
                }
            }
        } else if (var6 == 0 && this.ㅤ࣫ࣼࣴ == 1) {
            if (ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[1], var7, var9)) {
                DroneClient.ㅤ࣭ࣤࣳ();
            } else if (var9 >= this.ㅤ࣬ࣾࣨ[0].getY() - 4 && var9 < this.ㅤ࣬ࣾࣨ[0].getY() + 10) {
                this.ㅤࣲ࣮ࣤ = true;
                this.ㅤࣦࣵࣥ(var7);
            }
        } else if (this.ㅤ࣫ࣼࣴ == 2) {
            if (var6 == 0) {
                for (int var11 = 0; var11 < 4; var11++) {
                    if (ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[var11], var7, var9)) {
                        switch (var11) {
                            case 0:
                                DroneClient.ㅤࣺ࣬ࣾ(false);
                                break;
                            case 1:
                                DroneClient.ㅤࣺ࣬ࣾ(true);
                                break;
                            case 2:
                                DroneClient.ㅤࣰࣶࣷ();
                                break;
                            case 3:
                                Minecraft var12 = Minecraft.getInstance();
                                if (DroneClient.ㅤࣲࣶࣥ().ㅤ࣮࣭ࣺ()) {
                                    var12.setScreen(new ㅤࣱࣤࣨ(var12.screen, this.ㅤࣩ࣭ࣨ));
                                }
                        }

                        return true;
                    }
                }
            }

            this.ㅤࣶࣵࣤ = ㅤࣦࣵࣥ(this.ㅤࣩ࣭ࣨ, var2, var4) && DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(var2, var4, var6);
        } else if (this.ㅤ࣫ࣼࣴ == 4 && var6 == 0 && ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ[0], var7, var9)) {
            ㅤࣻࣽࣨ.ㅤ࣯ࣴ࣪();
        }

        return true;
    }

    @Override
    public boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, int var6, double var7, double var9) {
        if (this.ㅤࣲ࣮ࣤ) {
            this.ㅤࣦࣵࣥ(var2 - var1.getX());
            return true;
        } else {
            return this.ㅤࣶࣵࣤ && DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(var2, var4, var6, var7, var9);
        }
    }

    private void ㅤࣦࣵࣥ(double var1) {
        DroneClient.ㅤࣦࣵࣥ((float)((var1 - this.ㅤ࣬ࣾࣨ[0].getX()) / (this.ㅤ࣬ࣾࣨ[0].getWidth() - 5) * DroneClient.ㅤࣲ࣯ࣣ()));
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ(Rect2i var1, double var2, double var4, int var6) {
        boolean var7 = this.ㅤࣲ࣮ࣤ || this.ㅤࣶࣵࣤ;
        if (this.ㅤࣶࣵࣤ) {
            DroneClient.ㅤࣲࣶࣥ().ㅤࣺ࣬ࣾ(var2, var4, var6);
        }

        this.ㅤࣲ࣮ࣤ = this.ㅤࣶࣵࣤ = false;
        return var7;
    }

    @Override
    public boolean ㅤࣦࣵࣥ(Rect2i var1, double var2, double var4, double var6) {
        if (this.ㅤࣦࣵࣥ() && !this.ㅤࣲ࣮ࣤ && !this.ㅤࣶࣵࣤ && this.ㅤ࣫ࣼࣴ == 2 && this.ㅤࣲࣦࣵ) {
            this.ㅤࣦࣵࣥ(var1);
            return ㅤࣦࣵࣥ(this.ㅤࣩ࣭ࣨ, var2, var4) && DroneClient.ㅤࣲࣶࣥ().ㅤࣦࣵࣥ(var2, var4, var6);
        } else {
            return false;
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣲࣦࣵ = var1;
    }

    private static boolean ㅤࣦࣵࣥ(Rect2i var0, double var1, double var3) {
        return var0.contains((int)var1, (int)var3);
    }
}
