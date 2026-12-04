package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.ClientQuestData;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.UUID;
import java.util.function.ToIntFunction;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣾࣳࣼ extends UIElement {
    static final int ㅤࣦࣵࣥ = 0;
    static final int ㅤࣺ࣬ࣾ = 1;
    static final int ㅤ࣮࣭ࣺ = 2;
    static final int ㅤࣦࣨࣻ = 3;
    static final int ㅤ࣯ࣴ࣪ = 4;
    private static final int ㅤࣱࣳࣥ = 5;
    private static final int ㅤࣥࣼࣷ = 18;
    private static final int ㅤࣹࣳࣷ = 20;
    private static final int ㅤࣲ࣯ࣣ = 2;
    private static final int ㅤࣲࣦࣻ = 7;
    private static final int ㅤ࣭ࣤࣳ = 1;
    private static final int ㅤࣰࣥࣳ = 3;
    private static final int ㅤ࣭ࣩࣶ = 99;
    private static final int ㅤࣹࣦ࣪ = 500;
    private static final int ㅤࣲࣶࣥ = 4;
    private static final int ㅤࣩࣴࣻ = 2;
    private static final int ㅤ࣮ࣽࣨ = 6;
    private static final int ㅤࣹ࣪ࣵ = 10;
    private static final int ㅤ࣫ࣼࣴ = 1;
    private static final int ㅤࣱࣾࣧ = 3;
    private static final int ㅤࣰࣶࣷ = 6;
    private static final int ㅤࣩ࣭ࣨ = 8;
    private static final int ㅤ࣬ࣾࣨ = 8;
    private static final int ㅤࣲ࣮ࣤ = 4;
    private static final int ㅤࣶࣵࣤ = 6;
    private static final int ㅤࣲࣦࣵ = 2;
    private static final int ㅤࣶࣾࣷ = 3;
    private static final int ㅤ࣬ࣻࣤ = 3;
    private static final int ㅤࣶࣻࣧ = 6;
    private static final int ㅤࣳࣥࣸ = 4;
    private static final byte[] ㅤࣺ࣪ࣼ = new byte[]{0, 1, 2, 3};
    private static final QuestLang[] ㅤࣶࣹࣳ = new QuestLang[]{
        QuestScreenLang.ㅤ࣫ࣸࣽ, QuestScreenLang.ㅤࣵࣽࣴ, QuestScreenLang.ㅤࣰࣹࣤ, QuestScreenLang.ㅤࣲ࣮ࣥ, QuestScreenLang.ㅤࣶ࣬ࣽ
    };
    private static final QuestLang[] ㅤ࣯࣫ࣼ = new QuestLang[]{QuestScreenLang.ㅤࣲࣩࣶ, QuestScreenLang.ㅤࣴࣳࣧ, QuestScreenLang.ㅤࣶ࣮࣫};
    private static final ㅤࣾࣳࣼ.ㅤࣩࣸࣻ[][] ㅤࣣࣻ࣬ = new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ[][]{
        {
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣹࣼࣵ, ㅤࣶࣤ࣫.ㅤࣹࣦ࣪, var0 -> ㅤࣱ࣬ࣻ.ㅤࣦࣵࣥ(var0.nodeFillTop(), -3562969)),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣻࣵࣷ, ㅤࣶࣤ࣫.ㅤࣲࣶࣥ, QuestBookStyle.ㅤࣩࣸࣻ::nodeFillTop),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣧࣥࣷ, ㅤࣶࣤ࣫.ㅤࣩࣴࣻ, QuestBookStyle.ㅤࣩࣸࣻ::nodeFillTop),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣦ࣭ࣸ, ㅤࣶࣤ࣫.ㅤ࣮ࣽࣨ, QuestBookStyle.ㅤࣩࣸࣻ::nodeFillTop),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣩࣾࣸ, ㅤࣶࣤ࣫.ㅤ࣮ࣽࣨ, QuestBookStyle.ㅤࣩࣸࣻ::nodeFillTechTop)
        },
        {
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣺࣹࣵ, null, var0 -> -3562969),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣦࣥ࣬, null, QuestBookStyle.ㅤࣩࣸࣻ::lineDefault),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣣࣵࣤ, null, var0 -> -11565370)
        },
        {
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣻࣳࣨ, null, QuestBookStyle.ㅤࣩࣸࣻ::lineRequires),
                new ㅤࣾࣳࣼ.ㅤࣩࣸࣻ(QuestScreenLang.ㅤࣦ࣮ࣸ, null, QuestBookStyle.ㅤࣩࣸࣻ::lineRequiredFor)
        }
    };
    private static final int ㅤࣩࣨࣴ;
    private static final int ㅤ࣮࣮ࣷ = (ㅤࣩࣨࣴ = ㅤࣶࣹࣳ.length) + ㅤ࣯࣫ࣼ.length;
    private static final QuestLang[] ㅤࣲࣹ࣬ = new QuestLang[]{
        QuestScreenLang.ㅤࣲࣦࣻ,
        QuestScreenLang.ㅤࣰࣥࣳ,
        QuestScreenLang.ㅤࣹࣦ࣪,
        QuestScreenLang.ㅤࣩࣴࣻ,
        QuestScreenLang.ㅤࣹ࣪ࣵ,
        QuestScreenLang.ㅤࣱࣾࣧ,
        QuestScreenLang.ㅤࣩ࣭ࣨ,
        QuestScreenLang.ㅤࣲ࣮ࣤ,
        QuestScreenLang.ㅤࣲࣦࣵ,
        QuestScreenLang.ㅤ࣬ࣻࣤ,
        QuestScreenLang.ㅤࣶࣹࣳ,
        QuestScreenLang.ㅤࣳࣥࣸ,
        QuestScreenLang.ㅤࣣࣻ࣬,
        QuestScreenLang.ㅤࣾࣼࣼ,
        QuestScreenLang.ㅤ࣮࣮ࣷ
    };
    private static final QuestLang[] ㅤࣾࣼࣼ = new QuestLang[]{
        QuestScreenLang.ㅤ࣭ࣤࣳ,
        QuestScreenLang.ㅤ࣭ࣩࣶ,
        QuestScreenLang.ㅤࣲࣶࣥ,
        QuestScreenLang.ㅤ࣮ࣽࣨ,
        QuestScreenLang.ㅤ࣫ࣼࣴ,
        QuestScreenLang.ㅤࣰࣶࣷ,
        QuestScreenLang.ㅤ࣬ࣾࣨ,
        QuestScreenLang.ㅤࣶࣵࣤ,
        QuestScreenLang.ㅤࣶࣾࣷ,
        QuestScreenLang.ㅤࣶࣻࣧ,
        QuestScreenLang.ㅤ࣯࣫ࣼ,
        QuestScreenLang.ㅤࣺ࣪ࣼ,
        QuestScreenLang.ㅤࣩࣨࣴ,
        QuestScreenLang.ㅤ࣮ࣩࣳ,
        QuestScreenLang.ㅤࣲࣹ࣬
    };
    private static final QuestLang[] ㅤ࣮ࣩࣳ = new QuestLang[]{
        QuestScreenLang.ㅤ࣯ࣸࣨ,
        QuestScreenLang.ㅤࣰࣱࣽ,
        QuestScreenLang.ㅤࣱࣲࣼ,
        QuestScreenLang.ㅤࣣࣸࣴ,
        QuestScreenLang.ㅤࣲ࣮࣭,
        QuestScreenLang.ㅤࣰࣹࣳ,
        QuestScreenLang.ㅤࣲࣵࣴ,
        QuestScreenLang.ㅤࣣࣾࣤ,
        QuestScreenLang.ㅤࣴ࣫ࣧ,
        QuestScreenLang.ㅤࣹࣴࣼ,
        QuestScreenLang.ㅤࣲࣦࣻ,
        QuestScreenLang.ㅤ࣭ࣵࣥ,
        QuestScreenLang.ㅤࣾࣼࣼ,
        QuestScreenLang.ㅤࣹࣸࣾ
    };
    private static final QuestLang[] ㅤࣥࣨࣻ = new QuestLang[]{
        QuestScreenLang.ㅤࣼࣨࣽ,
        QuestScreenLang.ㅤ࣪ࣴ࣪,
        QuestScreenLang.ㅤࣲ࣭࣫,
        QuestScreenLang.ㅤࣦࣻࣧ,
        QuestScreenLang.ㅤࣧࣼࣤ,
        QuestScreenLang.ㅤࣲࣺ࣬,
        QuestScreenLang.ㅤࣰࣦࣸ,
        QuestScreenLang.ㅤࣶࣶ࣫,
        QuestScreenLang.ㅤ࣭ࣺࣧ,
        QuestScreenLang.ㅤࣦ࣯࣫,
        QuestScreenLang.ㅤ࣭ࣤࣳ,
        QuestScreenLang.ㅤࣴࣽࣽ,
        QuestScreenLang.ㅤ࣮ࣩࣳ,
        QuestScreenLang.ㅤ࣭࣫࣫
    };
    private static final RulePreset[] ㅤ࣯ࣸࣨ = RulePreset.TIERS;
    private static final String[] ㅤࣼࣨࣽ = new String[]{"\u7b80", "\u666e", "\u4e13"};
    private static final String ㅤࣣࣸࣴ = "\u7f16";
    private static final int ㅤࣦࣻࣧ = -11141121;
    private final ㅤࣺࣷࣻ ㅤࣲ࣮࣭;
    private final boolean ㅤࣧࣼࣤ = GTCEu.isDev();
    private final boolean ㅤࣰࣹࣳ = ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ();
    private final Component ㅤࣲࣺ࣬ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣲࣴࣷ.ㅤ࣮࣭ࣺ());
    private final Component ㅤࣰࣱࣽ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤ࣫ࣻࣥ.ㅤ࣮࣭ࣺ());
    private final ObjectArrayList<Component> ㅤ࣪ࣴ࣪ = new ObjectArrayList();
    private final Component ㅤࣲࣵࣴ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ());
    private final Component ㅤࣰࣦࣸ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ());
    private final Component ㅤࣣࣾࣤ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣹࣳࣷ.ㅤ࣮࣭ࣺ());
    private final Component ㅤࣶࣶ࣫ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣩࣩࣦ.ㅤ࣮࣭ࣺ());
    private final Component ㅤࣴ࣫ࣧ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣹࣸࣸ.ㅤ࣮࣭ࣺ());
    private final Component ㅤ࣭ࣺࣧ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤࣰ࣪࣫.ㅤ࣮࣭ࣺ());
    private int ㅤࣱࣲࣼ;
    private final ㅤࣶࣤ࣫.ㅤࣩࣸࣻ[] ㅤࣲ࣭࣫ = new ㅤࣶࣤ࣫.ㅤࣩࣸࣻ[3];
    private int ㅤࣹࣴࣼ;
    private Component ㅤࣦ࣯࣫ = Component.empty();
    private final FormattedCharSequence[] ㅤ࣭ࣵࣥ = new FormattedCharSequence[ㅤ࣮࣮ࣷ];
    private final FormattedCharSequence[] ㅤࣴࣽࣽ = new FormattedCharSequence[Math.max(ㅤࣲࣹ࣬.length, ㅤ࣮ࣩࣳ.length)];
    private final FormattedCharSequence[] ㅤࣹࣸࣾ = new FormattedCharSequence[Math.max(ㅤࣲࣹ࣬.length, ㅤ࣮ࣩࣳ.length)];
    private FormattedCharSequence ㅤ࣭࣫࣫ = FormattedCharSequence.EMPTY;
    private FormattedCharSequence ㅤࣹࣷ࣪ = FormattedCharSequence.EMPTY;
    private final FormattedCharSequence[][] ㅤࣲࣦࣨ = new FormattedCharSequence[ㅤ࣯࣫ࣼ.length][];
    private final int[][] ㅤࣺࣦࣦ = new int[ㅤ࣯࣫ࣼ.length][];
    private int ㅤ࣬ࣨࣥ;
    private int ㅤ࣮ࣸࣥ;
    private int ㅤ࣮ࣦࣦ;
    private int ㅤࣽࣾࣴ;
    private boolean ㅤ࣯ࣻࣽ;
    @Nullable
    private QuestBookStyle ㅤࣩࣹࣴ;
    private int ㅤࣰ࣮ࣷ = -1;

    ㅤࣾࣳࣼ(ㅤࣺࣷࣻ var1, int var2) {
        this.ㅤࣲ࣮࣭ = var1;
        int var3 = QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ();
        this.layout(var2x -> var2x.positionType(TaffyPosition.ABSOLUTE).right(0.0F).top(0.0F).size(var3, var2));
    }

    void ㅤࣦࣵࣥ(int var1) {
        int var2 = QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ();
        this.layout(var2x -> var2x.size(var2, var1));
    }

    void ㅤࣦࣵࣥ() {
        ㅤࣱࣤࣸ var1 = this.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ();
        UUID var2 = this.ㅤࣲ࣮࣭.ㅤࣺ࣬ࣾ();
        ObjectList var3 = QuestBook.ㅤࣥࣼࣷ();
        int var4 = 0;

        for (int var5 = 0; var5 < var3.size(); var5++) {
            if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var2, (Quest)var3.get(var5))) {
                var4++;
            }
        }

        if (var4 != this.ㅤࣱࣲࣼ) {
            this.ㅤࣱࣲࣼ = var4;
            ㅤࣶࣤ࣫.ㅤࣩࣸࣻ[] var6 = ㅤࣶࣤ࣫.ㅤࣰࣥࣳ;
            if (var4 > 99) {
                this.ㅤࣲ࣭࣫[0] = var6[9];
                this.ㅤࣲ࣭࣫[1] = var6[9];
                this.ㅤࣲ࣭࣫[2] = ㅤࣶࣤ࣫.ㅤ࣭ࣩࣶ;
                this.ㅤࣹࣴࣼ = 3;
            } else if (var4 >= 10) {
                this.ㅤࣲ࣭࣫[0] = var6[var4 / 10];
                this.ㅤࣲ࣭࣫[1] = var6[var4 % 10];
                this.ㅤࣹࣴࣼ = 2;
            } else if (var4 > 0) {
                this.ㅤࣲ࣭࣫[0] = var6[var4];
                this.ㅤࣹࣴࣼ = 1;
            } else {
                this.ㅤࣹࣴࣼ = 0;
            }

            this.ㅤࣦ࣯࣫ = ㅤࣦࣵࣥ(QuestScreenLang.ㅤ࣯ࣻࣽ.ㅤࣦࣵࣥ(var4));
        }
    }

    private int ㅤࣺ࣬ࣾ() {
        return this.getPositionX() + (this.getSizeWidth() + 1 - 18) / 2;
    }

    private int ㅤࣺ࣬ࣾ(int var1) {
        return this.getPositionY() + 2 + var1 * 20;
    }

    private int ㅤ࣮࣭ࣺ() {
        return this.getPositionY() + this.getSizeHeight() - 2 - 18;
    }

    private boolean ㅤࣦࣵࣥ(double var1, double var3) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        int var5 = this.ㅤࣺ࣬ࣾ();
        int var6 = this.ㅤ࣮࣭ࣺ();
        return var1 >= var5 && var1 < var5 + 18 && var3 >= var6 && var3 < var6 + 18;
    }

    private int ㅤ࣮࣭ࣺ(int var1) {
        return this.ㅤ࣮࣭ࣺ() - (ㅤ࣯ࣸࣨ.length - var1) * 20;
    }

    private int ㅤࣦࣨࣻ() {
        return (this.ㅤࣧࣼࣤ ? this.ㅤ࣮࣭ࣺ(0) : this.ㅤ࣮࣭ࣺ()) - 20;
    }

    private boolean ㅤࣺ࣬ࣾ(double var1, double var3) {
        if (this.ㅤࣰࣹࣳ && this.isMouseOverElement(var1, var3)) {
            int var5 = this.ㅤࣺ࣬ࣾ();
            int var6 = this.ㅤࣦࣨࣻ();
            return var1 >= var5 && var1 < var5 + 18 && var3 >= var6 && var3 < var6 + 18;
        } else {
            return false;
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle.ㅤࣩࣸࣻ var2, int var3, int var4, int var5, boolean var6) {
        int var7 = this.ㅤࣦࣨࣻ();
        if (this.ㅤࣲ࣮࣭.ㅤࣹࣦ࣪().ㅤࣺ࣬ࣾ()) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3, var7, var3 + 18, var7 + 18, var2.toolbarToggleOn());
        }

        if (!var6 && this.ㅤࣺ࣬ࣾ(var4, var5)) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3, var7, var3 + 18, var7 + 18, var2.hoverFill());
        }

        Font var8 = UIText.font();
        var1.drawString(var8, "\u7f16", var3 + (18 - var8.width("\u7f16")) / 2, var7 + (18 - 9) / 2 + 1, ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(-11141121), false);
    }

    private int ㅤ࣮࣭ࣺ(double var1, double var3) {
        if (this.ㅤࣧࣼࣤ && this.isMouseOverElement(var1, var3)) {
            int var5 = this.ㅤࣺ࣬ࣾ();
            if (!(var1 < var5) && !(var1 >= var5 + 18)) {
                for (int var6 = 0; var6 < ㅤ࣯ࣸࣨ.length; var6++) {
                    int var2 = this.ㅤ࣮࣭ࣺ(var6);
                    if (var3 >= var2 && var3 < var2 + 18) {
                        return var6;
                    }
                }

                return -1;
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle.ㅤࣩࣸࣻ var2, int var3, int var4, int var5, boolean var6) {
        RulePreset var7 = ClientQuestData.ㅤࣦࣵࣥ();
        var4 = var6 ? -1 : this.ㅤ࣮࣭ࣺ(var4, var5);
        Font var11 = UIText.font();

        for (int var12 = 0; var12 < ㅤ࣯ࣸࣨ.length; var12++) {
            int var8 = this.ㅤ࣮࣭ࣺ(var12);
            if (ㅤ࣯ࣸࣨ[var12] == var7) {
                ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3, var8, var3 + 18, var8 + 18, var2.toolbarToggleOn());
            }

            if (var12 == var4) {
                ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3, var8, var3 + 18, var8 + 18, var2.hoverFill());
            }

            Integer var9 = ㅤ࣯ࣸࣨ[var12].color.getColor();
            var1.drawString(
                var11,
                ㅤࣼࣨࣽ[var12],
                var3 + (18 - var11.width(ㅤࣼࣨࣽ[var12])) / 2,
                var8 + (18 - 9) / 2 + 1,
                ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(0xFF000000 | (var9 == null ? 16777215 : var9)),
                false
            );
        }
    }

    private int ㅤࣦࣨࣻ(double var1, double var3) {
        if (!this.isMouseOverElement(var1, var3)) {
            return -1;
        }

        int var5 = this.ㅤࣺ࣬ࣾ();
        if (!(var1 < var5) && !(var1 >= var5 + 18)) {
            double var6;
            if ((var6 = var3 - this.getPositionY() - 2.0) < 0.0) {
                return -1;
            }

            int var8;
            return (var8 = (int)(var6 / 20.0)) < 5 && var6 - var8 * 20 < 18.0 ? var8 : -1;
        } else {
            return -1;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        QuestBookStyle var15;
        QuestBookStyle.ㅤࣩࣸࣻ var5 = (var15 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
        PoseStack var6;
        (var6 = var1.pose()).pushPose();
        var6.translate(0.0F, 0.0F, 220.0F);
        int var7 = this.getPositionX();
        int var8 = this.getPositionY();
        int var9 = this.getSizeWidth();
        int var10 = this.getSizeHeight();
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var8, var7 + var9, var8 + var10, var5.stripFill());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var8, var7 + 1, var8 + var10, var5.separator());
        var7 = this.ㅤࣺ࣬ࣾ();
        boolean var17;
        var9 = (var17 = this.ㅤࣲ࣮࣭.ㅤ࣫ࣼࣴ() || this.ㅤࣲ࣮࣭.ㅤࣲ࣮ࣤ()) ? -1 : this.ㅤࣦࣨࣻ(var2, var3);
        boolean var20;
        if (var20 = this.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.ㅤࣺ࣬ࣾ()).ㅤࣺ࣬ࣾ()) {
            int var11 = this.ㅤࣺ࣬ࣾ(1);
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var11, var7 + 18, var11 + 18, var5.toolbarToggleOn());
        }

        if (var9 >= 0) {
            int var23 = this.ㅤࣺ࣬ࣾ(var9);
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var23, var7 + 18, var23 + 18, var5.hoverFill());
        }

        var1.flush();
        int var24 = var7 + 1;
        byte var19 = 1;
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, this.ㅤࣱࣲࣼ > 0 ? ㅤࣩࣹࣾ.ㅤ࣮࣭ࣺ : ㅤࣩࣹࣾ.ㅤࣺ࣬ࣾ, var24, this.ㅤࣺ࣬ࣾ(0) + var19);
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, var20 ? ㅤࣩࣹࣾ.ㅤ࣯ࣴ࣪ : ㅤࣩࣹࣾ.ㅤࣦࣨࣻ, var24, this.ㅤࣺ࣬ࣾ(1) + var19);
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, ㅤࣩࣹࣾ.ㅤࣥࣼࣷ, var24, this.ㅤࣺ࣬ࣾ(2) + var19);
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, ㅤࣩࣹࣾ.ㅤࣱࣳࣥ, var24, this.ㅤࣺ࣬ࣾ(3) + var19);
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, ㅤࣩࣹࣾ.ㅤࣹࣳࣷ, var24, this.ㅤࣺ࣬ࣾ(4) + var19);
        if (this.ㅤࣹࣴࣼ > 0) {
            var20 = (byte)4;
            int var12 = var7 + 18 - 1;
            int var13 = this.ㅤࣺ࣬ࣾ(0) + 18 - 1 - 7;
            int var14 = var12 - this.ㅤࣹࣴࣼ * var20 - 3;
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var14, var13, var12, var13 + 7, var15.ㅤࣶࣻࣧ());
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var14 + 1, var13 + 1, var12 - 1, var13 + 7 - 1, var15.ㅤࣩ࣭ࣨ());

            for (int var25 = 0; var25 < this.ㅤࣹࣴࣼ; var25++) {
                ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, this.ㅤࣲ࣭࣫[var25], var14 + 2 + var25 * var20, var13 + 1, 1, var15.ㅤࣶࣾࣷ());
            }
        }

        var20 = this.ㅤ࣮࣭ࣺ();
        if (!var17 && this.ㅤࣦࣵࣥ(var2, var3)) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var20, var7 + 18, var20 + 18, var5.hoverFill());
        }

        var1.flush();
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, QuestBookSession.ㅤࣺ࣬ࣾ() ? ㅤࣩࣹࣾ.ㅤࣲࣦࣻ : ㅤࣩࣹࣾ.ㅤࣲ࣯ࣣ, var24, var20 + var19);
        if (this.ㅤࣧࣼࣤ) {
            this.ㅤࣺ࣬ࣾ(var1, var5, var7, var2, var3, var17);
        }

        if (this.ㅤࣰࣹࣳ) {
            this.ㅤࣦࣵࣥ(var1, var5, var7, var2, var3, var17);
        }

        var1.flush();
        var6.popPose();
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        if (this.gui != null && this.gui.getModularUIGui() != null && !this.ㅤࣲ࣮࣭.ㅤ࣫ࣼࣴ() && !this.ㅤࣲ࣮࣭.ㅤࣲ࣮ࣤ()) {
            if (this.ㅤࣦࣵࣥ(var2, var3)) {
                this.ㅤ࣪ࣴ࣪.clear();
                this.ㅤ࣪ࣴ࣪.add((QuestBookSession.ㅤࣺ࣬ࣾ() ? QuestScreenLang.ㅤ࣮ࣶࣹ : QuestScreenLang.ㅤࣰ࣮ࣷ).ㅤ࣮࣭ࣺ());
                this.ㅤ࣪ࣴ࣪.add(this.ㅤ࣭ࣺࣧ);
                this.gui.getModularUIGui().setHoverTooltip(this.ㅤ࣪ࣴ࣪, ItemStack.EMPTY, null, null);
            } else if (this.ㅤࣺ࣬ࣾ(var2, var3)) {
                this.ㅤ࣪ࣴ࣪.clear();
                this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤࣺࣾ࣬.ㅤ࣮࣭ࣺ());
                this.ㅤ࣪ࣴ࣪.add(ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.ㅤࣹࣦ࣪().ㅤࣺ࣬ࣾ() ? QuestScreenLang.ㅤ࣭ࣼ࣫.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤ࣮ࣣࣾ.ㅤ࣮࣭ࣺ()));
                if (!QuestHot.editable()) {
                    this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤ࣭ࣴࣻ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.RED));
                }

                this.gui.getModularUIGui().setHoverTooltip(this.ㅤ࣪ࣴ࣪, ItemStack.EMPTY, null, null);
            } else {
                int var7;
                if ((var7 = this.ㅤ࣮࣭ࣺ(var2, var3)) >= 0) {
                    this.ㅤ࣪ࣴ࣪.clear();
                    this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤࣰࣨ࣪.ㅤࣦࣵࣥ(ㅤ࣯ࣸࣨ[var7].ㅤ࣯ࣴ࣪()));
                    this.ㅤ࣪ࣴ࣪.add(ㅤ࣯ࣸࣨ[var7] == ClientQuestData.ㅤࣦࣵࣥ() ? this.ㅤࣰࣱࣽ : this.ㅤࣲࣺ࣬);
                    this.gui.getModularUIGui().setHoverTooltip(this.ㅤ࣪ࣴ࣪, ItemStack.EMPTY, null, null);
                } else if ((var2 = this.ㅤࣦࣨࣻ(var2, var3)) >= 0) {
                    if (var2 == 4) {
                        this.ㅤࣦࣵࣥ(var1);
                    } else {
                        this.ㅤ࣪ࣴ࣪.clear();
                        switch (var2) {
                            case 0:
                                this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ());
                                if (this.ㅤࣱࣲࣼ > 0) {
                                    this.ㅤ࣪ࣴ࣪.add(this.ㅤࣦ࣯࣫);
                                    this.ㅤ࣪ࣴ࣪.add(this.ㅤࣰࣦࣸ);
                                } else {
                                    this.ㅤ࣪ࣴ࣪.add(this.ㅤࣲࣵࣴ);
                                }
                                break;
                            case 1:
                                boolean var5 = this.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.ㅤࣺ࣬ࣾ()).ㅤࣺ࣬ࣾ();
                                this.ㅤ࣪ࣴ࣪.add((var5 ? QuestScreenLang.ㅤࣱࣳࣥ : QuestScreenLang.ㅤࣥࣼࣷ).ㅤ࣮࣭ࣺ());
                                this.ㅤ࣪ࣴ࣪.add(this.ㅤࣣࣾࣤ);
                                break;
                            case 2:
                                this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤࣩࣹࣴ.ㅤ࣮࣭ࣺ());
                                this.ㅤ࣪ࣴ࣪.add(this.ㅤࣶࣶ࣫);
                                break;
                            default:
                                this.ㅤ࣪ࣴ࣪.add(QuestScreenLang.ㅤࣲ࣯ࣻ.ㅤ࣮࣭ࣺ());
                                this.ㅤ࣪ࣴ࣪.add(this.ㅤࣴ࣫ࣧ);
                        }

                        this.gui.getModularUIGui().setHoverTooltip(this.ㅤ࣪ࣴ࣪, ItemStack.EMPTY, null, null);
                    }
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(QuestBookStyle var1) {
        int var2 = this.ㅤࣲ࣮࣭.ㅤࣹࣦ࣪().ㅤࣺ࣬ࣾ();
        if (var1 != this.ㅤࣩࣹࣴ || UIText.generation() != this.ㅤࣰ࣮ࣷ || var2 != this.ㅤ࣯ࣻࣽ) {
            this.ㅤࣩࣹࣴ = var1;
            this.ㅤࣰ࣮ࣷ = UIText.generation();
            this.ㅤ࣯ࣻࣽ = (boolean)var2;
            QuestLang[] var10 = var2 ? ㅤ࣮ࣩࣳ : ㅤࣲࣹ࣬;
            QuestLang[] var3 = var2 ? ㅤࣥࣨࣻ : ㅤࣾࣼࣼ;
            this.ㅤࣽࣾࣴ = var10.length;
            Font var4 = UIText.font();
            this.ㅤ࣭࣫࣫ = QuestScreenLang.ㅤࣺࣴࣽ.ㅤ࣮࣭ࣺ().getVisualOrderText();
            this.ㅤࣹࣷ࣪ = (var2 ? QuestScreenLang.ㅤࣥࣨࣻ : QuestScreenLang.ㅤࣲ࣯ࣣ).ㅤ࣮࣭ࣺ().getVisualOrderText();
            var2 = Math.max(var4.width(this.ㅤ࣭࣫࣫), var4.width(this.ㅤࣹࣷ࣪));

            for (int var5 = 0; var5 < ㅤࣶࣹࣳ.length; var5++) {
                this.ㅤ࣭ࣵࣥ[var5] = ㅤࣶࣹࣳ[var5].ㅤ࣮࣭ࣺ().getVisualOrderText();
            }

            int var13 = 0;

            for (int var6 = 0; var6 < ㅤ࣯࣫ࣼ.length; var6++) {
                this.ㅤ࣭ࣵࣥ[ㅤࣩࣨࣴ + var6] = ㅤ࣯࣫ࣼ[var6].ㅤ࣮࣭ࣺ().getVisualOrderText();
                var13 = Math.max(var13, var4.width(this.ㅤ࣭ࣵࣥ[ㅤࣩࣨࣴ + var6]));
            }

            for (int var14 = 0; var14 < ㅤ࣮࣮ࣷ; var14++) {
                var2 = Math.max(var2, 12 + var4.width(this.ㅤ࣭ࣵࣥ[var14]));
            }

            for (int var15 = 0; var15 < ㅤ࣯࣫ࣼ.length; var15++) {
                ㅤࣾࣳࣼ.ㅤࣩࣸࣻ[] var7 = ㅤࣣࣻ࣬[var15];
                this.ㅤࣲࣦࣨ[var15] = new FormattedCharSequence[var7.length];
                this.ㅤࣺࣦࣦ[var15] = new int[var7.length];
                int var8 = var13 + 12;

                for (int var9 = 0; var9 < var7.length; var9++) {
                    this.ㅤࣲࣦࣨ[var15][var9] = var7[var9].label().ㅤ࣮࣭ࣺ().getVisualOrderText();
                    int[] var10000 = this.ㅤࣺࣦࣦ[var15];
                    var8 += 6;
                    var10000[var9] = var8;
                    var8 += var7[var9].ㅤࣦࣵࣥ() + 3 + var4.width(this.ㅤࣲࣦࣨ[var15][var9]);
                }

                var2 = Math.max(var2, var8);
            }

            int var16 = 0;
            int var17 = 0;

            for (int var19 = 0; var19 < this.ㅤࣽࣾࣴ; var19++) {
                this.ㅤࣴࣽࣽ[var19] = var10[var19].ㅤ࣮࣭ࣺ().getVisualOrderText();
                this.ㅤࣹࣸࣾ[var19] = var3[var19].ㅤ࣮࣭ࣺ().getVisualOrderText();
                var16 = Math.max(var16, var4.width(this.ㅤࣴࣽࣽ[var19]));
                var17 = Math.max(var17, var4.width(this.ㅤࣹࣸࣾ[var19]));
            }

            this.ㅤ࣬ࣨࣥ = var16 + 8;
            var2 = Math.max(var2, this.ㅤ࣬ࣨࣥ + var17);
            this.ㅤ࣮ࣸࣥ = var2 + 16;
            byte var20 = 14;
            this.ㅤ࣮ࣦࣦ = 16 + 2 * var20 + (ㅤ࣮࣮ࣷ + this.ㅤࣽࣾࣴ) * 10 + 6;
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1) {
        QuestBookStyle var2;
        QuestBookStyle.ㅤࣩࣸࣻ var3 = (var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
        this.ㅤࣦࣵࣥ(var2);
        Font var4 = UIText.font();
        int var5 = this.ㅤ࣮ࣸࣥ;
        int var6 = this.ㅤ࣮ࣦࣦ;
        int var7 = this.getPositionX() - 4 - var5;
        int var8 = Math.max(2, Math.min(this.ㅤࣲ࣮࣭.ㅤࣱࣳࣥ() - 2 - var6, this.ㅤࣺ࣬ࣾ(4)));
        PoseStack var9;
        (var9 = var1.pose()).pushPose();
        var9.translate(0.0F, 0.0F, 500.0F);
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var7, var8, var5, var6, 0);
        var6 = var7 + 2 + 6;
        var5 = var7 + var5 - 2 - 6;
        var7 = var8 + 2 + 6;
        int var21;
        var8 = var21 = ㅤࣦࣵࣥ(var1, var3, this.ㅤ࣭࣫࣫, var6, var5, var7);

        for (int var10 = 0; var10 < ㅤ࣮࣮ࣷ; var10++) {
            if (var10 < ㅤࣩࣨࣴ) {
                ㅤࣦࣵࣥ(var1, var2, var10, var6, var21 + 1 - 1);
            }

            var21 += 10;
        }

        int var25 = var8 + ㅤࣩࣨࣴ * 10;
        int var17 = var6 + 8 + 4;

        for (int var11 = 0; var11 < ㅤ࣯࣫ࣼ.length; var11++) {
            for (int var12 = 0; var12 < ㅤࣣࣻ࣬[var11].length; var12++) {
                ㅤࣾࣳࣼ.ㅤࣩࣸࣻ var13;
                int var14 = (var13 = ㅤࣣࣻ࣬[var11][var12]).color().applyAsInt(var3);
                int var15 = var6 + this.ㅤࣺࣦࣦ[var11][var12];
                int var16 = var25 + var11 * 10;
                if (var13.glyph() == null) {
                    ㅤࣦࣵࣥ(var1, var15, var16, var14);
                } else {
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var13.glyph(), var15, var16 + 1 - 1, 1, var14, var14, var3.helpDesc(), var14);
                }
            }
        }

        var1.flush();

        for (int var26 = 0; var26 < ㅤ࣮࣮ࣷ; var26++) {
            var1.drawString(var4, this.ㅤ࣭ࣵࣥ[var26], var17, var8 + var26 * 10, var3.helpDesc(), false);
        }

        for (int var27 = 0; var27 < ㅤ࣯࣫ࣼ.length; var27++) {
            for (int var29 = 0; var29 < ㅤࣣࣻ࣬[var27].length; var29++) {
                var1.drawString(
                    var4, this.ㅤࣲࣦࣨ[var27][var29], var6 + this.ㅤࣺࣦࣦ[var27][var29] + ㅤࣣࣻ࣬[var27][var29].ㅤࣦࣵࣥ() + 3, var25 + var27 * 10, var3.helpDesc(), false
                );
            }
        }

        var7 = var21 + 6;
        var7 = ㅤࣦࣵࣥ(var1, var3, this.ㅤࣹࣷ࣪, var6, var5, var7);

        for (int var28 = 0; var28 < this.ㅤࣽࣾࣴ; var28++) {
            var1.drawString(var4, this.ㅤࣴࣽࣽ[var28], var6, var7, var3.helpKey(), false);
            var1.drawString(var4, this.ㅤࣹࣸࣾ[var28], var6 + this.ㅤ࣬ࣨࣥ, var7, var3.helpDesc(), false);
            var7 += 10;
        }

        var9.popPose();
    }

    private static int ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle.ㅤࣩࣸࣻ var1, FormattedCharSequence var2, int var3, int var4, int var5) {
        var0.drawString(UIText.font(), var2, var3, var5, var1.text(), false);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var3, var5 + 10, var4, var5 + 10 + 1, var1.separator());
        var0.flush();
        return var5 + 10 + 1 + 3;
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3, int var4) {
        if (var2 == 4) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, ㅤࣶࣤ࣫.ㅤࣱࣳࣥ, var3, var4, 1, var1.ㅤࣩ࣭ࣨ(), var1.ㅤࣶࣾࣷ(), var1.ㅤࣶࣻࣧ(), var1.ㅤࣶࣾࣷ());
        } else {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var3, var4, var3 + 8, var4 + 8, var1.ㅤࣶࣻࣧ());
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var3 + 1, var4 + 1, var3 + 8 - 1, var4 + 8 - 1, ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var1, ㅤࣺ࣪ࣼ[var2]));
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, int var3) {
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var1, var2 + 3, var1 + 6, var2 + 3 + 2, var3);
    }

    private static Component ㅤࣦࣵࣥ(Component var0) {
        return var0.copy().withStyle(ChatFormatting.GRAY);
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.isVisible() || !this.isMouseOverElement(var1, var3)) {
            return false;
        }

        if (this.ㅤࣦࣵࣥ(var1, var3)) {
            if (var5 == 0) {
                QuestBookSession.ㅤࣦࣵࣥ(!QuestBookSession.ㅤࣺ࣬ࣾ());
                playButtonClickSound();
            }

            return true;
        } else if (this.ㅤࣺ࣬ࣾ(var1, var3)) {
            if (var5 == 0) {
                this.ㅤࣲ࣮࣭.ㅤࣹࣦ࣪().ㅤ࣮࣭ࣺ();
                playButtonClickSound();
            }

            return true;
        } else {
            int var6;
            if ((var6 = this.ㅤ࣮࣭ࣺ(var1, var3)) >= 0) {
                if (var5 == 0) {
                    RulePreset var8 = ㅤ࣯ࣸࣨ[var6];
                    ClientQuestData.ㅤࣦࣵࣥ(ClientQuestData.ㅤࣦࣵࣥ() == var8 ? null : var8);
                    playButtonClickSound();
                }

                return true;
            } else {
                int var7 = this.ㅤࣦࣨࣻ(var1, var3);
                if (var5 == 0 && var7 >= 0) {
                    switch (var7) {
                        case 0:
                            if (this.ㅤࣱࣲࣼ > 0) {
                                QuestNetwork.ㅤࣺ࣬ࣾ();
                                playButtonClickSound();
                            }
                            break;
                        case 1:
                            QuestNetwork.ㅤࣦࣵࣥ(!this.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(this.ㅤࣲ࣮࣭.ㅤࣺ࣬ࣾ()).ㅤࣺ࣬ࣾ());
                            playButtonClickSound();
                            break;
                        case 2:
                            this.ㅤࣲ࣮࣭.ㅤࣩ࣭ࣨ();
                            playButtonClickSound();
                            break;
                        case 3:
                            this.ㅤࣲ࣮࣭.ㅤࣦࣵࣥ((String)null);
                            playButtonClickSound();
                    }

                    return true;
                } else {
                    return true;
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseWheelMove(double var1, double var3, double var5) {
        return this.isVisible() && this.isMouseOverElement(var1, var3);
    }

    record ㅤࣩࣸࣻ(QuestLang label, @Nullable ㅤࣶࣤ࣫.ㅤࣩࣸࣻ glyph, ToIntFunction<QuestBookStyle.ㅤࣩࣸࣻ> color) {
        ㅤࣩࣸࣻ(QuestLang label, ㅤࣶࣤ࣫.ㅤࣩࣸࣻ glyph, ToIntFunction<QuestBookStyle.ㅤࣩࣸࣻ> color) {
            this.label = label;
            this.glyph = glyph;
            this.color = color;
        }

        int ㅤࣦࣵࣥ() {
            return this.glyph == null ? 6 : 8;
        }
    }
}
