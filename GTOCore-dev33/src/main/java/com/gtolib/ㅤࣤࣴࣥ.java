package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtocore.client.GTOKeyBind;
import com.gtolib.implant.client.ImplantClient;
import com.mojang.blaze3d.platform.Window;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣤࣴࣥ extends Screen {
    private static final int ㅤࣦࣵࣥ = 22;
    private static final int ㅤࣺ࣬ࣾ = 26;
    private static final int ㅤ࣮࣭ࣺ = 2;
    private static final int ㅤࣦࣨࣻ = 5;
    private static final int ㅤ࣯ࣴ࣪ = 26;
    private static final int ㅤࣱࣳࣥ = 56;
    private static final int ㅤࣥࣼࣷ = 20;
    private static final int ㅤࣹࣳࣷ = 16;
    private final List<ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ> ㅤࣲ࣯ࣣ = ImplantClient.ㅤࣦࣨࣻ().ㅤ࣯ࣴ࣪();
    private final String[] ㅤࣲࣦࣻ = new String[this.ㅤࣲ࣯ࣣ.size()];
    private final int[] ㅤ࣭ࣤࣳ = new int[this.ㅤࣲ࣯ࣣ.size()];
    private final int[] ㅤࣰࣥࣳ = new int[this.ㅤࣲ࣯ࣣ.size()];
    private final int[] ㅤ࣭ࣩࣶ = new int[this.ㅤࣲ࣯ࣣ.size()];
    private final double[] ㅤࣹࣦ࣪ = new double[this.ㅤࣲ࣯ࣣ.size()];
    private String ㅤࣲࣶࣥ = "";
    private int ㅤࣩࣴࣻ;
    private int ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ;

    public ㅤࣤࣴࣥ() {
        super(Component.translatable("gtocore.implant.wheel.title"));
    }

    public boolean isPauseScreen() {
        return false;
    }

    protected void init() {
        int var1 = this.ㅤࣲ࣯ࣣ.size();
        int var2 = 0;

        for (int var3 = 0; var3 < var1; var3++) {
            this.ㅤࣲࣦࣻ[var3] = Component.translatable(this.ㅤࣲ࣯ࣣ.get(var3).nameKey()).getString();
            this.ㅤ࣭ࣤࣳ[var3] = UIText.width(this.ㅤࣲࣦࣻ[var3]);
            var2 = Math.max(var2, this.ㅤ࣭ࣤࣳ[var3]);
        }

        this.ㅤࣲࣶࣥ = this.title.getString();
        this.ㅤࣩࣴࣻ = UIText.width(this.ㅤࣲࣶࣥ);
        this.ㅤ࣮ࣽࣨ = var2 + 24 + 4 + 5 + 3;
        this.ㅤࣹ࣪ࣵ = (var1 + 1) / 2;
        int var10 = Math.max(56, (this.ㅤࣹ࣪ࣵ - 1) * 26 / 2 + 20);
        var2 = this.width / 2;
        int var4 = this.height / 2;

        for (int var5 = 0; var5 < var1; var5++) {
            boolean var6;
            int var7 = (var6 = var5 < this.ㅤࣹ࣪ࣵ) ? var5 : var1 - 1 - var5;
            int var8 = var6 ? this.ㅤࣹ࣪ࣵ : var1 - this.ㅤࣹ࣪ࣵ;
            var7 = (int)Math.round((var7 - (var8 - 1) / 2.0) * 26.0);
            var8 = (int)Math.round(Math.sqrt(var10 * var10 - var7 * var7));
            this.ㅤࣹࣦ࣪[var5] = Math.atan2(var7, var6 ? var8 : -var8);
            this.ㅤࣰࣥࣳ[var5] = var6 ? var2 + var8 : var2 - var8 - this.ㅤ࣮ࣽࣨ;
            this.ㅤ࣭ࣩࣶ[var5] = var4 + var7 - 11;
        }
    }

    public void tick() {
        if (!ImplantClient.ㅤࣦࣵࣥ(GTOKeyBind.implantWheel)) {
            Minecraft var1;
            Window var2 = (var1 = Minecraft.getInstance()).getWindow();
            int var3;
            if ((
                    var3 = this.ㅤࣦࣵࣥ(
                        var1.mouseHandler.xpos() * var2.getGuiScaledWidth() / var2.getScreenWidth(),
                        var1.mouseHandler.ypos() * var2.getGuiScaledHeight() / var2.getScreenHeight()
                    )
                )
                >= 0) {
                ImplantClient.ㅤࣦࣨࣻ().ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ.get(var3).index());
            }

            this.onClose();
        }
    }

    private int ㅤࣦࣵࣥ(double var1, double var3) {
        int var5 = this.ㅤࣲ࣯ࣣ.size();
        double var6 = var1 - this.width / 2.0;
        double var8 = var3 - this.height / 2.0;
        if (var5 != 0 && !(var6 * var6 + var8 * var8 < 256.0)) {
            for (int var10 = 0; var10 < var5; var10++) {
                if (var1 >= this.ㅤࣰࣥࣳ[var10] && var1 < this.ㅤࣰࣥࣳ[var10] + this.ㅤ࣮ࣽࣨ && var3 >= this.ㅤ࣭ࣩࣶ[var10] && var3 < this.ㅤ࣭ࣩࣶ[var10] + 22) {
                    return var10;
                }
            }

            double var17 = Math.atan2(var8, var6);
            double var12 = 1.7976931348623157E308;
            int var16 = -1;

            for (int var2 = 0; var2 < var5; var2++) {
                double var14;
                if ((var14 = Math.abs(Math.IEEEremainder(var17 - this.ㅤࣹࣦ࣪[var2], 6.283185307179586))) < var12) {
                    var12 = var14;
                    var16 = var2;
                }
            }

            return var16;
        } else {
            return -1;
        }
    }

    public void render(GuiGraphics var1, int var2, int var3, float var4) {
        int var15 = this.ㅤࣲ࣯ࣣ.size();
        var2 = this.ㅤࣦࣵࣥ(var2, var3);
        var3 = ImplantClient.ㅤࣦࣨࣻ().ㅤࣱࣳࣥ();
        int var5 = var2;

        for (int var6 = 0; var6 < var15; var6++) {
            ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var7 = this.ㅤࣲ࣯ࣣ.get(var6);
            boolean var8 = var6 < this.ㅤࣹ࣪ࣵ;
            boolean var9;
            if ((var9 = var7.index() == var3) && var5 < 0) {
                var5 = var6;
            }

            int var10 = this.ㅤࣰࣥࣳ[var6];
            int var11 = this.ㅤ࣭ࣩࣶ[var6];
            int var12 = var8 ? var10 + 2 : var10 + this.ㅤ࣮ࣽࣨ - 2 - 18;
            UIDraw.dockPlate(var1, var10, var11, this.ㅤ࣮ࣽࣨ, 22, 0);
            ㅤࣦࣵࣥ(var1, var7, var12, var11 + 2);
            int var17 = UIText.centerY(var11, 22);
            if (var8) {
                UIText.drawLeft(var1, this.ㅤࣲࣦࣻ[var6], var12 + 18 + 4, var17, UITheme.TEXT);
            } else {
                UIText.drawRight(var1, this.ㅤࣲࣦࣻ[var6], var12 - 4, var17, UITheme.TEXT);
            }

            if (var9) {
                UIDraw.insetLamp(var1, var8 ? var10 + this.ㅤ࣮ࣽࣨ - 3 - 5 : var10 + 3, var11 + 8, 5, UITheme.SELECTION_COLOR);
            }
        }

        if (var2 >= 0) {
            UIDraw.selectionFrame(var1, this.ㅤࣰࣥࣳ[var2], this.ㅤ࣭ࣩࣶ[var2], this.ㅤ࣮ࣽࣨ, 22);
        }

        int var16 = this.width / 2 - 13;
        int var18 = this.height / 2 - 13;
        UIDraw.dockPlate(var1, var16, var18, 26, 26, 0);
        ㅤࣦࣵࣥ(var1, var5 < 0 ? null : this.ㅤࣲ࣯ࣣ.get(var5), var16 + 4, var18 + 4);
        String var19 = var5 < 0 ? this.ㅤࣲࣶࣥ : this.ㅤࣲࣦࣻ[var5];
        int var20 = (var5 < 0 ? this.ㅤࣩࣴࣻ : this.ㅤ࣭ࣤࣳ[var5]) + 8;
        int var21 = this.width / 2 - var20 / 2;
        int var22 = var18 + 26 + 2;
        UIDraw.dockPlate(var1, var21, var22, var20, 14, 0);
        UIText.drawLeft(var1, var19, var21 + 4, UIText.centerY(var22, 14), UITheme.TEXT);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1, int var2, int var3) {
        UITheme.ITEM_SLOT.draw(var0, 0, 0, var2, var3, 18, 18);
        if (var1 != null) {
            UIDraw.item(var0, ImplantClient.ㅤࣦࣨࣻ().ㅤࣦࣵࣥ(var1), var2 + 1, var3 + 1);
        }
    }
}
