package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣹࣷࣤ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 4;
    private static final int ㅤࣺ࣬ࣾ = 17;
    private static final int ㅤ࣮࣭ࣺ = 13;
    private static final int ㅤࣦࣨࣻ = 4;
    private static final float ㅤ࣯ࣴ࣪ = 0.5F;
    private static final int ㅤࣱࣳࣥ = 96;
    private final ㅤࣲࣳࣾ ㅤࣥࣼࣷ;
    @Nullable
    private final ㅤࣹࣷࣤ.ㅤࣩࣸࣻ ㅤࣹࣳࣷ;
    @Nullable
    private final Component ㅤࣲ࣯ࣣ;
    private final List<ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ> ㅤࣲࣦࣻ = new ArrayList<>();
    @Nullable
    private ㅤࣩࣤ࣪ ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ = -1;
    private int ㅤ࣭ࣩࣶ = -1;

    ㅤࣹࣷࣤ(ㅤࣲࣳࣾ var1, int var2) {
        this(var1, var2, null, null);
    }

    ㅤࣹࣷࣤ(ㅤࣲࣳࣾ var1, int var2, @Nullable ㅤࣹࣷࣤ.ㅤࣩࣸࣻ var3, @Nullable Component var4) {
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤࣹࣳࣷ = var3;
        this.ㅤࣲ࣯ࣣ = var4;
        this.layout(var1x -> var1x.width(var2).height(17.0F));
    }

    @Nullable
    private static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var0) {
        ㅤࣰࣤࣻ var1;
        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2;
        return (var2 = (var1 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var0.source(), var0.channel())) == null ? null : var1.ㅤࣦࣵࣥ(var0.channel())) == null ? null : var1.ㅤࣦࣵࣥ(var2);
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        ㅤࣩࣤ࣪ var1 = this.ㅤࣥࣼࣷ.ㅤࣰࣥࣳ();
        int var2 = this.getSizeWidth();
        int var3 = this.ㅤࣹࣳࣷ == null ? 0 : ㅤࣻࣴࣷ.ㅤࣦࣵࣥ(this);
        if (var1 != this.ㅤ࣭ࣤࣳ || var2 != this.ㅤࣰࣥࣳ || var3 != this.ㅤ࣭ࣩࣶ) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var2;
            this.ㅤ࣭ࣩࣶ = var3;
            this.ㅤࣲࣦࣻ.clear();
            int var4 = 2;
            if (this.ㅤࣲ࣯ࣣ != null) {
                boolean var5 = false;

                for (ㅤࣩࣤ࣪.ㅤࣩࣸࣻ var7 : var1.groups()) {
                    var5 |= !var7.builtin();
                }

                if (!var5) {
                    this.ㅤࣲࣦࣻ.add(new ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ(null, null, this.ㅤࣲ࣯ࣣ, 0, var4, var2, 13, null, null, 0, UIText.fit(this.ㅤࣲ࣯ࣣ.getString(), var2 - 2), "", 0));
                    var4 += 13;
                }
            }

            byte var20;
            int var21 = (var20 = (byte)(this.ㅤࣹࣳࣷ == null ? 1 : Math.max(1, (var2 + 2) / 98))) == 1 ? var2 : (var2 - (var20 - 1 << 1)) / var20;

            for (ㅤࣩࣤ࣪.ㅤࣩࣸࣻ var18 : var1.groups()) {
                this.ㅤࣲࣦࣻ
                    .add(new ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ(null, null, var18.title(), 0, var4, var2, 13, null, null, 0, UIText.fit(var18.title().getString(), var2 - 2), "", 0));
                var4 += 13;
                int var8 = 0;
                int var9 = 0;
                Iterator var19 = var18.items().iterator();

                while (var19.hasNext()) {
                    ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var10;
                    ㅤࣰࣻ࣪ var11;
                    if ((var11 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ((var10 = (ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ)var19.next()).kind())) != null) {
                        int var12 = Math.min(var11.defaultHeight(), 4);
                        ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var13 = var11.ㅤࣺ࣬ࣾ() ? var11.ㅤࣦࣵࣥ(var10.label().getString()) : ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ;
                        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var25 = new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, var10.kind(), var10.source(), var10.channel(), 0, 0, var11.defaultWidth(), var12, var13);
                        int var24;
                        int var14 = (var24 = Math.round(var12 * 40 * 0.5F)) + 19;
                        String var15 = UIText.fit(var10.label().getString(), var21 - 8);
                        int var16 = Math.min(ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var10.label()), var15.length());
                        String var17 = var15.substring(0, var16);
                        this.ㅤࣲࣦࣻ
                            .add(
                                new ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ(
                                    var10,
                                    var11,
                                    var10.label(),
                                    var8 * (var21 + 2),
                                    var4,
                                    var21,
                                    var14,
                                    var25,
                                    ㅤࣦࣵࣥ(var10),
                                    var24,
                                    var17,
                                    var15.substring(var16),
                                    UIText.width(var17)
                                )
                            );
                        var9 = Math.max(var9, var14);
                        if (++var8 == var20) {
                            var4 += var9 + 2;
                            var8 = 0;
                            var9 = 0;
                        }
                    }
                }

                if (var8 > 0) {
                    var4 += var9 + 2;
                }
            }

            int var23 = Math.max(Math.max(17, var4), var3);
            this.layout(var1x -> var1x.height(var23));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        int var14 = this.getPositionX();
        int var5 = this.getPositionY();
        ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var6 = this.ㅤࣹࣳࣷ == null ? this.ㅤࣥࣼࣷ.ㅤ࣭ࣩࣶ() : null;

        for (ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var8 : this.ㅤࣲࣦࣻ) {
            int var9 = var14 + var8.ㅤࣦࣨࣻ;
            int var10 = var5 + var8.ㅤ࣯ࣴ࣪;
            if (var8.ㅤࣦࣵࣥ == null) {
                int var17 = UIText.centerY(var10, 11);
                UIText.drawLeft(var1, var8.ㅤ࣭ࣤࣳ, var9 + 2, var17, UITheme.TEXT_SECONDARY);
                int var18;
                if ((var18 = var9 + 2 + UIText.width(var8.ㅤ࣭ࣤࣳ) + 2) < var9 + var8.ㅤࣱࣳࣥ) {
                    UITheme.ETCH.draw(var1, var2, var3, var18, var17 + 4 - 1, var9 + var8.ㅤࣱࣳࣥ - var18, 2);
                }
            } else {
                int var11 = var6 == var8.ㅤࣦࣵࣥ;
                boolean var12 = this.ㅤࣹࣳࣷ == null || var8.ㅤࣺ࣬ࣾ != null && this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var8.ㅤࣺ࣬ࣾ);
                (var11 ? UITheme.CARD_PRESSED : UITheme.CARD).draw(var1, var2, var3, var9, var10, var8.ㅤࣱࣳࣥ, var8.ㅤࣥࣼࣷ);
                if (var12 && !var11 && var6 == null && var2 >= var9 && var2 < var9 + var8.ㅤࣱࣳࣥ && var3 >= var10 && var3 < var10 + var8.ㅤࣥࣼࣷ) {
                    UIDraw.fillRect(var1, var9, var10, var8.ㅤࣱࣳࣥ, var8.ㅤࣥࣼࣷ, UITheme.SEGMENT_HOVER);
                }

                int var13 = var9 + 4 + (var11 ? 1 : 0);
                var11 = var10 + 4 + (var11 ? 1 : 0);
                UIText.drawLeft(var1, var8.ㅤ࣭ࣤࣳ, var13, var11, UITheme.TEXT);
                if (!var8.ㅤࣰࣥࣳ.isEmpty()) {
                    UIText.drawLeft(var1, var8.ㅤࣰࣥࣳ, var13 + var8.ㅤ࣭ࣩࣶ, var11, UITheme.TEXT_SECONDARY);
                }

                if (var8.ㅤࣹࣳࣷ != null) {
                    PoseStack var16;
                    (var16 = var1.pose()).pushPose();
                    var16.translate(var9 + 4, var10 + 4 + 9 + 2, 0.0F);
                    var16.scale(0.5F, 0.5F, 1.0F);
                    ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(var1, var8.ㅤࣹࣳࣷ, this.ㅤࣦࣵࣥ(var8), 0, 0, Math.round((var8.ㅤࣱࣳࣥ - 8) / 0.5F) & -2, Math.round(var8.ㅤࣲࣦࣻ / 0.5F), false, false);
                    var16.popPose();
                }

                if (!var12) {
                    UIDraw.disabledHatch(var1, var9, var10, var8.ㅤࣱࣳࣥ, var8.ㅤࣥࣼࣷ);
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInForeground(var1, var2, var3, var4);
        if (this.ㅤࣹࣳࣷ != null && this.isMouseOverElement(var2, var3)) {
            ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var5;
            if ((var5 = this.ㅤࣦࣵࣥ(var2, var3)) != null
                && var5.ㅤࣺ࣬ࣾ != null
                && !this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var5.ㅤࣺ࣬ࣾ)
                && this.gui != null
                && this.gui.getModularUIGui() != null) {
                this.gui.getModularUIGui().setHoverTooltip(List.of(this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ(var5.ㅤࣺ࣬ࣾ)), ItemStack.EMPTY, null, null);
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    private ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var1) {
        ㅤ࣬ࣷࣾ var2;
        return (var2 = var1.ㅤࣦࣵࣥ == null ? null : this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ)) != null ? var2 : var1.ㅤࣲ࣯ࣣ;
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    private ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(double var1, double var3) {
        int var5 = (int)var1 - this.getPositionX();
        int var2 = (int)var3 - this.getPositionY();
        Iterator var6 = this.ㅤࣲࣦࣻ.iterator();

        while (var6.hasNext()) {
            ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var4;
            if ((var4 = (ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ)var6.next()).ㅤࣦࣵࣥ != null
                && var5 >= var4.ㅤࣦࣨࣻ
                && var5 < var4.ㅤࣦࣨࣻ + var4.ㅤࣱࣳࣥ
                && var2 >= var4.ㅤ࣯ࣴ࣪
                && var2 < var4.ㅤ࣯ࣴ࣪ + var4.ㅤࣥࣼࣷ) {
                return var4;
            }
        }

        return null;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var6;
        if (var5 == 0
            && this.isMouseOverElement(var1, var3)
            && this.ㅤࣥࣼࣷ.ㅤࣱࣳࣥ()
            && (var6 = this.ㅤࣦࣵࣥ(var1, var3)) != null
            && var6.ㅤࣦࣵࣥ != null
            && var6.ㅤࣺ࣬ࣾ != null) {
            if (this.ㅤࣹࣳࣷ == null) {
                this.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ, var1, var3);
            } else if (this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var6.ㅤࣺ࣬ࣾ)) {
                this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var6.ㅤࣦࣵࣥ, var6.ㅤࣺ࣬ࣾ);
            }

            return true;
        } else {
            return super.mouseClicked(var1, var3, var5);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public int ㅤࣦࣵࣥ(int var1) {
        int var2 = 0;
        Iterator var3 = this.ㅤࣲࣦࣻ.iterator();

        while (var3.hasNext()) {
            ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ var4;
            if ((var4 = (ㅤࣹࣷࣤ.ㅤ࣯ࣩࣥ)var3.next()).ㅤࣦࣵࣥ != null && var2++ == var1) {
                return this.getPositionY() + var4.ㅤ࣯ࣴ࣪ + var4.ㅤࣥࣼࣷ / 2;
            }
        }

        return -1;
    }

    static final class ㅤ࣯ࣩࣥ {
        @Nullable
        final ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ;
        @Nullable
        final ㅤࣰࣻ࣪ ㅤࣺ࣬ࣾ;
        final Component ㅤ࣮࣭ࣺ;
        final int ㅤࣦࣨࣻ;
        final int ㅤ࣯ࣴ࣪;
        final int ㅤࣱࣳࣥ;
        final int ㅤࣥࣼࣷ;
        @Nullable
        final ㅤࣺࣣࣻ.ㅤࣩࣸࣻ ㅤࣹࣳࣷ;
        @Nullable
        final ㅤ࣬ࣷࣾ ㅤࣲ࣯ࣣ;
        final int ㅤࣲࣦࣻ;
        final String ㅤ࣭ࣤࣳ;
        final String ㅤࣰࣥࣳ;
        final int ㅤ࣭ࣩࣶ;

        ㅤ࣯ࣩࣥ(
            @Nullable ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1,
            @Nullable ㅤࣰࣻ࣪ var2,
            Component var3,
            int var4,
            int var5,
            int var6,
            int var7,
            @Nullable ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8,
            @Nullable ㅤ࣬ࣷࣾ var9,
            int var10,
            String var11,
            String var12,
            int var13
        ) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var6;
            this.ㅤࣥࣼࣷ = var7;
            this.ㅤࣹࣳࣷ = var8;
            this.ㅤࣲ࣯ࣣ = var9;
            this.ㅤࣲࣦࣻ = var10;
            this.ㅤ࣭ࣤࣳ = var11;
            this.ㅤࣰࣥࣳ = var12;
            this.ㅤ࣭ࣩࣶ = var13;
        }
    }

    public interface ㅤࣩࣸࣻ {
        boolean ㅤࣦࣵࣥ(ㅤࣰࣻ࣪ var1);

        Component ㅤࣺ࣬ࣾ(ㅤࣰࣻ࣪ var1);

        void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2);
    }
}
