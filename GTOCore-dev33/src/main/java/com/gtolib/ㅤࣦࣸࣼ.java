package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gtolib.monitor.MonitorPanelType;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

final class ㅤࣦࣸࣼ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 4;
    private static final int ㅤࣺ࣬ࣾ = 11;
    private static final int ㅤ࣮࣭ࣺ = 6;
    private static final int ㅤࣦࣨࣻ = 4;
    private static final float ㅤ࣯ࣴ࣪ = 0.5F;
    private static final int ㅤࣱࣳࣥ = 2;
    private static final int ㅤࣥࣼࣷ = 6;
    private static final ㅤࣺࣣࣻ.ㅤࣩࣶࣤ ㅤࣹࣳࣷ = ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(new UUID(0L, 0L));
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.control.how");
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.control.how.link");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.control.content");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.control.operate");
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.monitor.control.interactive");
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.monitor.control.separator");
    private final List<Component> ㅤࣲࣶࣥ;
    private final List<ㅤࣦࣸࣼ.ㅤࣩࣶࣤ> ㅤࣩࣴࣻ;
    private final Component ㅤ࣮ࣽࣨ;
    private List<ㅤࣦࣸࣼ.ㅤࣩࣸࣻ> ㅤࣹ࣪ࣵ = List.of();
    private List<ㅤࣦࣸࣼ.ㅤ࣯ࣩࣥ> ㅤ࣫ࣼࣴ = List.of();
    private int ㅤࣱࣾࣧ;
    private int ㅤࣰࣶࣷ;
    private int ㅤࣩ࣭ࣨ;
    private int ㅤ࣬ࣾࣨ;
    private int ㅤࣲ࣮ࣤ = -1;
    private int ㅤࣶࣵࣤ = -1;
    private String ㅤࣲࣦࣵ = "";
    private String ㅤࣶࣾࣷ = "";
    private String ㅤ࣬ࣻࣤ = "";
    private String ㅤࣶࣻࣧ = "";
    private String ㅤࣳࣥࣸ = "";

    ㅤࣦࣸࣼ(MonitorPanelType var1) {
        ArrayList var2 = new ArrayList<>(var1.howItWorks());
        if (!var1.ㅤࣦࣵࣥ()) {
            var2.add(ㅤࣲࣦࣻ);
        }

        this.ㅤࣲࣶࣥ = List.copyOf(var2);
        var2 = new ArrayList();

        for (ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var4 : var1.source().ㅤ࣯ࣴ࣪()) {
            ㅤࣰࣻ࣪ var5 = null;
            Object var6 = null;
            Iterator var7 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ().iterator();

            while (var7.hasNext()) {
                ㅤࣰࣻ࣪ var8;
                if ((var8 = (ㅤࣰࣻ࣪)var7.next()).accepts().contains(var4.kind())) {
                    var5 = var8;
                    var6 = var6 == null ? var8.ㅤࣦࣨࣻ() : Component.empty().append((Component)var6).append(ㅤࣹࣦ࣪).append(var8.ㅤࣦࣨࣻ());
                }
            }

            if (var5 != null) {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var10 = new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(-1, var5.id(), ㅤࣹࣳࣷ, var4.id(), 0, 0, var5.defaultWidth(), Math.min(var5.defaultHeight(), 4), ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ);
                boolean var11 = var4.kind() == ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE || var4.kind() == ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LEVEL;
                var2.add(
                    new ㅤࣦࣸࣼ.ㅤࣩࣶࣤ(
                        var10,
                        var1.source().ㅤࣦࣵࣥ(var4),
                        var4.ㅤࣦࣵࣥ(),
                        Component.translatable("gtocore.monitor.control.forms", new Object[]{var6}),
                        var4.ㅤࣺ࣬ࣾ(),
                        ㅤࣦࣵࣥ(var4.kind()),
                        var11
                    )
                );
            }
        }

        this.ㅤࣩࣴࣻ = List.copyOf(var2);
        this.ㅤ࣮ࣽࣨ = Component.translatable("gtocore.monitor.control.widgets", new Object[]{this.ㅤࣩࣴࣻ.size()});
        this.layout(var0 -> var0.width(-1.0F).height(11.0F));
    }

    private static Component ㅤࣦࣵࣥ(ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ var0) {
        switch (var0) {
            case TOGGLE:
                return Component.translatable("gtocore.monitor.control.operate.toggle");
            case LEVEL:
                return Component.translatable("gtocore.monitor.control.operate.level");
            default:
                return Component.translatable("gtocore.monitor.control.operate.none");
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        int var1;
        if ((var1 = this.getSizeWidth()) > 0 && (var1 != this.ㅤࣲ࣮ࣤ || UIText.generation() != this.ㅤࣶࣵࣤ)) {
            this.ㅤࣦࣵࣥ(var1);
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static List<String> ㅤࣦࣵࣥ(Component var0, int var1) {
        ArrayList var2 = new ArrayList();

        for (FormattedText var4 : UIText.font().getSplitter().splitLines(var0, Math.max(1, var1), Style.EMPTY)) {
            var2.add(var4.getString());
        }

        return var2;
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣲ࣮ࣤ = var1;
        this.ㅤࣶࣵࣤ = UIText.generation();
        var1 -= 8;
        this.ㅤࣲࣦࣵ = ㅤࣲ࣯ࣣ.getString();
        this.ㅤࣶࣾࣷ = this.ㅤ࣮ࣽࣨ.getString();
        this.ㅤ࣬ࣻࣤ = ㅤ࣭ࣤࣳ.getString();
        this.ㅤࣶࣻࣧ = ㅤࣰࣥࣳ.getString();
        this.ㅤࣳࣥࣸ = ㅤ࣭ࣩࣶ.getString();
        this.ㅤ࣬ࣾࣨ = Math.max(UIText.width(this.ㅤ࣬ࣻࣤ), UIText.width(this.ㅤࣶࣻࣧ)) + 4;
        int var2 = 0;
        var2 += 13;
        this.ㅤࣱࣾࣧ = var2;
        ArrayList var3 = new ArrayList();
        Iterator var4 = this.ㅤࣲࣶࣥ.iterator();

        while (var4.hasNext()) {
            List var6 = ㅤࣦࣵࣥ((Component)var4.next(), var1 - 6);

            for (int var7 = 0; var7 < var6.size(); var7++) {
                var3.add(new ㅤࣦࣸࣼ.ㅤࣩࣸࣻ((String)var6.get(var7), var7 == 0));
            }
        }

        this.ㅤࣹ࣪ࣵ = var3;
        this.ㅤࣰࣶࣷ = 8 + var3.size() * 11;
        var2 += this.ㅤࣰࣶࣷ + 4;
        this.ㅤࣩ࣭ࣨ = var2;
        if (!this.ㅤࣩࣴࣻ.isEmpty()) {
            var2 += 13;
        }

        ArrayList var18 = new ArrayList(this.ㅤࣩࣴࣻ.size());
        Iterator var5 = this.ㅤࣩࣴࣻ.iterator();

        while (var5.hasNext()) {
            ㅤࣦࣸࣼ.ㅤࣩࣶࣤ var20;
            int var21 = (var20 = (ㅤࣦࣸࣼ.ㅤࣩࣶࣤ)var5.next()).interactive ? UIText.width(this.ㅤࣳࣥࣸ) + 4 : 0;
            String var17 = UIText.fit(var20.name.getString(), var1 - var21);
            String var22 = UIText.fit(var20.forms.getString(), var1);
            int var8 = var20.card.w();
            int var9 = var20.card.h();
            float var10 = Math.min(0.5F, (float)var1 / (var8 * 40));
            var8 = Math.round(var8 * 40 * var10);
            var9 = Math.round(var9 * 40 * var10);
            List var11 = ㅤࣦࣵࣥ(var20.content, var1 - this.ㅤ࣬ࣾࣨ);
            List var12 = ㅤࣦࣵࣥ(var20.operate, var1 - this.ㅤ࣬ࣾࣨ);
            int var13 = var9 + 28 + 6 + (var11.size() + var12.size()) * 11 + 4;
            var18.add(new ㅤࣦࣸࣼ.ㅤ࣯ࣩࣥ(var20, var2, var13, var17, var22, var8, var9, var10, var11, var12));
            var2 += var13 + 2;
        }

        this.ㅤ࣫ࣼࣴ = var18;
        int var19;
        if ((var19 = Math.max(11, var2 - 2)) != this.getSizeHeight()) {
            this.layout(var1x -> var1x.height(var19));
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, String var3, int var4, int var5, int var6) {
        UIText.drawLeft(var0, var3, var4, UIText.centerY(var5, 11), UITheme.text());
        int var7;
        if ((var7 = var4 + UIText.width(var3) + 4) < var4 + var6) {
            UITheme.ETCH.draw(var0, var1, var2, var7, var5 + 5 - 1, var4 + var6 - var7, 2);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        if (this.ㅤࣲ࣮ࣤ >= 0) {
            int var12 = this.getPositionX();
            int var5 = this.getPositionY();
            int var6 = this.getSizeWidth();
            ㅤࣦࣵࣥ(var1, var2, var3, this.ㅤࣲࣦࣵ, var12, var5, var6);
            UITheme.CARD_STATIC.draw(var1, var2, var3, var12, var5 + this.ㅤࣱࣾࣧ, var6, this.ㅤࣰࣶࣷ);
            int var7 = var5 + this.ㅤࣱࣾࣧ + 4;

            for (Iterator var8 = this.ㅤࣹ࣪ࣵ.iterator(); var8.hasNext(); var7 += 11) {
                ㅤࣦࣸࣼ.ㅤࣩࣸࣻ var9;
                if ((var9 = (ㅤࣦࣸࣼ.ㅤࣩࣸࣻ)var8.next()).first) {
                    UIDraw.fillRect(var1, var12 + 4, var7 + 4, 2, 2, UITheme.textSecondary());
                }

                UIText.drawLeft(var1, var9.text, var12 + 4 + 6, UIText.centerY(var7, 11), UITheme.text());
            }

            if (!this.ㅤ࣫ࣼࣴ.isEmpty()) {
                ㅤࣦࣵࣥ(var1, var2, var3, this.ㅤࣶࣾࣷ, var12, var5 + this.ㅤࣩ࣭ࣨ, var6);
            }

            for (ㅤࣦࣸࣼ.ㅤ࣯ࣩࣥ var20 : this.ㅤ࣫ࣼࣴ) {
                var7 = var5 + var20.top;
                UITheme.CARD_STATIC.draw(var1, var2, var3, var12, var7, var6, var20.height);
                int var10 = var12 + 4;
                var7 += 4;
                int var11 = var12 + var6 - 4;
                UIText.drawLeft(var1, var20.name, var10, UIText.centerY(var7, 11), UITheme.text());
                if (var20.widget.interactive) {
                    UIText.drawRight(var1, this.ㅤࣳࣥࣸ, var11, UIText.centerY(var7, 11), UITheme.STATUS_TEXT_GOOD);
                }

                UIText.drawLeft(var1, var20.forms, var10, UIText.centerY(var7 + 11, 11), UITheme.textSecondary());
                var7 = var7 + 22 + 2;
                PoseStack var21;
                (var21 = var1.pose()).pushPose();
                var21.translate(var10, var7, 0.0F);
                var21.scale(var20.scale, var20.scale, 1.0F);
                ㅤࣲࣦ࣫.ㅤࣦࣵࣥ(
                    var1,
                    var20.widget.card,
                    var20.widget.sample,
                    0,
                    0,
                    Math.round(var20.previewWidth / var20.scale) & -2,
                    Math.round(var20.previewHeight / var20.scale),
                    false,
                    false
                );
                var21.popPose();
                var7 += var20.previewHeight;
                UITheme.ETCH.draw(var1, var2, var3, var10, var7 + 2, var6 - 8, 2);
                var7 += 6;
                var7 = this.ㅤࣦࣵࣥ(var1, this.ㅤ࣬ࣻࣤ, var20.content, var10, var7);
                this.ㅤࣦࣵࣥ(var1, this.ㅤࣶࣻࣧ, var20.operate, var10, var7);
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    private int ㅤࣦࣵࣥ(GuiGraphics var1, String var2, List<String> var3, int var4, int var5) {
        for (int var6 = 0; var6 < var3.size(); var6++) {
            int var7 = UIText.centerY(var5, 11);
            if (var6 == 0) {
                UIText.drawLeft(var1, var2, var4, var7, UITheme.textSecondary());
            }

            UIText.drawLeft(var1, (String)var3.get(var6), var4 + this.ㅤ࣬ࣾࣨ, var7, UITheme.text());
            var5 += 11;
        }

        return var5;
    }

    record ㅤࣩࣶࣤ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, @Nullable ㅤ࣬ࣷࣾ sample, Component name, Component forms, Component content, Component operate, boolean interactive) {
        ㅤࣩࣶࣤ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, ㅤ࣬ࣷࣾ sample, Component name, Component forms, Component content, Component operate, boolean interactive) {
            this.card = card;
            this.sample = sample;
            this.name = name;
            this.forms = forms;
            this.content = content;
            this.operate = operate;
            this.interactive = interactive;
        }
    }

    record ㅤ࣯ࣩࣥ(ㅤࣦࣸࣼ.ㅤࣩࣶࣤ widget, int top, int height, String name, String forms, int previewWidth, int previewHeight, float scale, List<String> content, List<String> operate) {
        ㅤ࣯ࣩࣥ(ㅤࣦࣸࣼ.ㅤࣩࣶࣤ widget, int top, int height, String name, String forms, int previewWidth, int previewHeight, float scale, List<String> content, List<String> operate) {
            this.widget = widget;
            this.top = top;
            this.height = height;
            this.name = name;
            this.forms = forms;
            this.previewWidth = previewWidth;
            this.previewHeight = previewHeight;
            this.scale = scale;
            this.content = content;
            this.operate = operate;
        }
    }

    record ㅤࣩࣸࣻ(String text, boolean first) {
        ㅤࣩࣸࣻ(String text, boolean first) {
            this.text = text;
            this.first = first;
        }
    }
}
