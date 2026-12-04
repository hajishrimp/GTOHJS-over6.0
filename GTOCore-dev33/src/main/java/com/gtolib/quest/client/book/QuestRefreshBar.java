package com.gtolib.quest.client.book;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestHotProgress;
import com.gtolib.ㅤࣵࣽࣼ;
import com.gtolib.ㅤࣶࣤ࣫;
import com.gtolib.ㅤࣰ࣭ࣼ;
import com.gtolib.api.quest.QuestScreenLang;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class QuestRefreshBar {
    private static final int ㅤࣦࣵࣥ = 240;
    private static final int ㅤࣺ࣬ࣾ = 50;
    private static final int ㅤ࣮࣭ࣺ = 8;
    private static final int ㅤࣦࣨࣻ = 8;
    private static final int ㅤ࣯ࣴ࣪ = -1342177280;
    private static final int ㅤࣱࣳࣥ = 170;
    private static final int ㅤࣥࣼࣷ = 22;
    private static final int ㅤࣹࣳࣷ = 26;
    private static final int ㅤࣲ࣯ࣣ = 4;
    private static final int ㅤࣲࣦࣻ = 3;
    private static String ㅤ࣭ࣤࣳ = "";
    private static String ㅤࣰࣥࣳ = "";
    private static FormattedCharSequence ㅤ࣭ࣩࣶ = FormattedCharSequence.EMPTY;
    private static int ㅤࣹࣦ࣪;
    private static FormattedCharSequence ㅤࣲࣶࣥ = FormattedCharSequence.EMPTY;
    private static int ㅤࣩࣴࣻ = -1;

    private QuestRefreshBar() {
    }

    private static void ㅤࣦࣵࣥ(int var0) {
        Font var1 = UIText.font();
        if (ㅤࣩࣴࣻ < 0) {
            Component var2;
            ㅤࣲࣶࣥ = (var2 = QuestScreenLang.ㅤ࣯ࣥ࣪.ㅤ࣮࣭ࣺ()).getVisualOrderText();
            ㅤࣩࣴࣻ = var1.width(var2);
        }

        String var4 = QuestHotProgress.phase();
        String var3 = QuestHotProgress.detail();
        if (!var4.equals(ㅤ࣭ࣤࣳ) || !var3.equals(ㅤࣰࣥࣳ)) {
            ㅤ࣭ࣤࣳ = var4;
            ㅤࣰࣥࣳ = var3;
            ㅤ࣭ࣩࣶ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(Component.literal(var4 + "\uff1a" + var3), var0);
            ㅤࣹࣦ࣪ = var1.width(ㅤ࣭ࣩࣶ);
        }
    }

    private static int ㅤࣦࣵࣥ(ㅤࣰ࣭ࣼ var0) {
        return "\u5199\u5165\u4ee3\u7801".equals(QuestHotProgress.phase()) ? var0.ㅤࣹࣦ࣪() : var0.ㅤࣥࣼࣷ();
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2) {
        ㅤࣦࣵࣥ(224);
        Font var3 = UIText.font();
        ㅤࣰ࣭ࣼ var4 = ㅤࣰ࣭ࣼ.ㅤࣺ࣬ࣾ();
        PoseStack var5;
        (var5 = var0.pose()).pushPose();
        var5.translate(0.0F, 0.0F, 900.0F);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, 0, 0, var1, var2, -1342177280);
        var1 = (var1 - 240) / 2;
        var2 = (var2 - 50) / 2;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1 - 1, var2 - 1, var1 + 240 + 1, var2 + 50 + 1, var4.ㅤ࣫ࣼࣴ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var2, var1 + 240, var2 + 50, var4.ㅤࣩ࣭ࣨ());
        var0.drawString(var3, ㅤࣲࣶࣥ, var1 + (240 - ㅤࣩࣴࣻ) / 2, var2 + 8, var4.ㅤࣦࣨࣻ(), false);
        var0.drawString(var3, ㅤ࣭ࣩࣶ, var1 + (240 - ㅤࣹࣦ࣪) / 2, var2 + 8 + 12, ㅤࣦࣵࣥ(var4), false);
        var1 += 8;
        var2 = var2 + 50 - 8 - 8;
        short var10 = 224;
        ㅤࣦࣵࣥ(var0, var4, var1, var2, var10, 8);
        var0.flush();
        var5.popPose();
    }

    public static void drawCorner(GuiGraphics var0, int var1) {
        ㅤࣦࣵࣥ(162);
        Font var2 = UIText.font();
        ㅤࣰ࣭ࣼ var3 = ㅤࣰ࣭ࣼ.ㅤࣺ࣬ࣾ();
        PoseStack var4;
        (var4 = var0.pose()).pushPose();
        var4.translate(0.0F, 0.0F, 900.0F);
        var1 = var1 - 26 - 170;
        byte var5 = 4;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1 - 1, var5 - 1, var1 + 170 + 1, var5 + 22 + 1, var3.ㅤ࣫ࣼࣴ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var5, var1 + 170, var5 + 22, var3.ㅤࣩ࣭ࣨ());
        var0.drawString(var2, ㅤ࣭ࣩࣶ, var1 + 4, var5 + 4, ㅤࣦࣵࣥ(var3), false);
        ㅤࣦࣵࣥ(var0, var3, var1 + 4, var5 + 22 - 4 - 3, 162, 3);
        var0.flush();
        var4.popPose();
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, ㅤࣰ࣭ࣼ var1, int var2, int var3, int var4, int var5) {
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2 - 1, var3 - 1, var2 + var4 + 1, var3 + var5 + 1, var1.ㅤ࣫ࣼࣴ());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2, var3, var2 + var4, var3 + var5, var1.ㅤࣲ࣯ࣣ());
        var4 = Math.round(var4 * Math.max(0.0F, Math.min(1.0F, QuestHotProgress.fraction())));
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2, var3, var2 + var4, var3 + var5, ㅤࣦࣵࣥ(var1));
    }
}
