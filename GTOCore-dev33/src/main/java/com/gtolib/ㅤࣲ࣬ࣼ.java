package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIClip;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestGroup;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣲ࣬ࣼ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 200;
    private static final int ㅤࣺ࣬ࣾ = 300;
    private static final int ㅤ࣮࣭ࣺ = 24;
    private static final int ㅤࣦࣨࣻ = 8;
    private static final int ㅤ࣯ࣴ࣪ = 2;
    private static final int ㅤࣱࣳࣥ = 17;
    private static final int ㅤࣥࣼࣷ = 13;
    private static final int ㅤࣹࣳࣷ = 2;
    private static final int ㅤࣲ࣯ࣣ = 1;
    private static final int ㅤࣲࣦࣻ = 4;
    private static final int ㅤ࣭ࣤࣳ = 14;
    private static final int ㅤࣰࣥࣳ = 3;
    private static final int ㅤ࣭ࣩࣶ = 4;
    private static final int ㅤࣹࣦ࣪ = 18;
    private static final int ㅤࣲࣶࣥ = 3;
    private static final int ㅤࣩࣴࣻ = 10;
    private static final int ㅤ࣮ࣽࣨ = 6;
    private static final int ㅤࣹ࣪ࣵ = 4;
    private static final int ㅤ࣫ࣼࣴ = 16;
    private static final int ㅤࣱࣾࣧ = 13;
    private static final int ㅤࣰࣶࣷ = 33;
    private static final int ㅤࣩ࣭ࣨ = 8;
    private static final int ㅤ࣬ࣾࣨ = 2;
    private static final int ㅤࣲ࣮ࣤ = 2;
    private static final int ㅤࣶࣵࣤ = 64;
    private static ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ @Nullable [] ㅤࣲࣦࣵ;
    @Nullable
    private static Language ㅤࣶࣾࣷ;
    private final ㅤࣰࣲ࣫ ㅤ࣬ࣻࣤ;
    private final ObjectArrayList<ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ> ㅤࣶࣻࣧ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ> ㅤࣳࣥࣸ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ> ㅤࣺ࣪ࣼ = new ObjectArrayList();
    private final EditBox ㅤࣶࣹࣳ;
    private final FormattedCharSequence ㅤ࣯࣫ࣼ;
    private final int ㅤࣣࣻ࣬;
    private final List<Component> ㅤࣩࣨࣴ = ObjectLists.singleton(QuestDetailLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ());
    private final FormattedCharSequence ㅤ࣮࣮ࣷ;
    private final FormattedCharSequence ㅤࣲࣹ࣬;
    private FormattedCharSequence ㅤࣾࣼࣼ = FormattedCharSequence.EMPTY;
    private final int ㅤ࣮ࣩࣳ;
    private final int ㅤࣥࣨࣻ;
    private int ㅤ࣯ࣸࣨ;
    private int ㅤࣼࣨࣽ;
    private int ㅤࣣࣸࣴ = -1;
    private int ㅤࣦࣻࣧ;
    private boolean ㅤࣲ࣮࣭ = true;
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣧࣼࣤ;
    private int ㅤࣰࣹࣳ = -1;
    private long ㅤࣲࣺ࣬ = -9223372036854775808L;

    ㅤࣲ࣬ࣼ(ㅤࣰࣲ࣫ var1, @Nullable String var2) {
        this.ㅤ࣬ࣻࣤ = var1;
        this.setClientSideWidget();
        ㅤࣱࣤࣸ var3 = var1.ㅤࣦࣵࣥ();
        ObjectList var4 = QuestBook.ㅤ࣯ࣴ࣪();

        for (int var5 = 0; var5 < var4.size(); var5++) {
            if (ㅤࣦࣵࣥ((QuestGroup)var4.get(var5))) {
                this.ㅤࣦࣵࣥ(var3, ((QuestGroup)var4.get(var5)).ㅤࣲ࣯ࣣ());
            }
        }

        ObjectList var10 = QuestBook.chapters();

        for (int var8 = 0; var8 < var10.size(); var8++) {
            QuestChapter var6;
            if (!ㅤࣦࣵࣥ((var6 = (QuestChapter)var10.get(var8)).ㅤࣥࣼࣷ())) {
                this.ㅤࣦࣵࣥ(var3, var6);
            }
        }

        this.ㅤ࣮ࣩࣳ = Math.max(120, Math.min(300, var1.ㅤ࣯ࣴ࣪() - 16));
        int var9 = var1.ㅤࣱࣳࣥ() - 24 - 8 - ㅤࣺ࣬ࣾ() - 4 - 3 - 10;
        this.ㅤࣥࣨࣻ = Math.max(3, var9 / 18);
        Font var11 = UIText.font();
        int var7 = this.ㅤ࣮࣭ࣺ() - 6;
        this.ㅤ࣯࣫ࣼ = QuestScreenLang.ㅤࣲ࣯ࣻ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣣࣻ࣬ = var11.width(this.ㅤ࣯࣫ࣼ);
        this.ㅤ࣮࣮ࣷ = QuestScreenLang.ㅤࣩࣷࣤ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣲࣹ࣬ = QuestScreenLang.ㅤࣺ࣯ࣤ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣶࣹࣳ = new EditBox(var11, 0, 0, var7, 9, Component.empty());
        this.ㅤࣶࣹࣳ.setBordered(false);
        this.ㅤࣶࣹࣳ.setMaxLength(64);
        this.ㅤࣶࣹࣳ.setCanLoseFocus(false);
        this.ㅤࣶࣹࣳ.setFocused(true);
        this.ㅤࣶࣹࣳ.setValue(var2 != null ? var2 : QuestBookSession.ㅤࣦࣨࣻ());
        this.ㅤࣶࣹࣳ.moveCursorToEnd();
        this.ㅤࣶࣹࣳ.setHighlightPos(0);
        this.ㅤࣶࣹࣳ.setResponder(this::ㅤࣦࣵࣥ);
        this.ㅤࣦࣵࣥ(this.ㅤࣶࣹࣳ.getValue());
    }

    private void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1, ObjectList<QuestChapter> var2) {
        for (int var3 = 0; var3 < var2.size(); var3++) {
            this.ㅤࣦࣵࣥ(var1, (QuestChapter)var2.get(var3));
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1, QuestChapter var2) {
        if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var2)) {
            ObjectList var3 = var2.ㅤࣹࣳࣷ();

            for (int var4 = 0; var4 < var3.size(); var4++) {
                Quest var5 = (Quest)var3.get(var4);
                if (ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var1, var5)) {
                    this.ㅤࣶࣻࣧ.add(ㅤࣦࣵࣥ(var5, var2));
                }
            }
        }
    }

    private static ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Quest var0, QuestChapter var1) {
        Language var2 = Language.getInstance();
        ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ[] var3 = ㅤࣲࣦࣵ;
        int var4 = QuestBook.ㅤࣥࣼࣷ().size();
        if (var3 == null || var3.length != var4 || ㅤࣶࣾࣷ != var2) {
            ㅤࣲࣦࣵ = var3 = new ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ[var4];
            ㅤࣶࣾࣷ = var2;
        }

        ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ var6;
        if ((var6 = var3[var0.ㅤࣲࣵࣴ()]) != null && var6.quest == var0) {
            return var6;
        }

        String var7 = var0.ㅤࣲࣦࣻ().getString();
        String var9 = var0.ㅤࣹࣦ࣪() ? var0.ㅤ࣭ࣩࣶ().getString() : "";
        String var5;
        String var10 = (var5 = var7.toLowerCase(Locale.ROOT)) + "\n" + var9.toLowerCase(Locale.ROOT);
        ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ var8 = new ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ(var0, var10, var0.ㅤࣲࣦࣻ(), var7, var5.length() == var7.length() ? var5 : null, var1.ㅤࣲࣦࣻ());
        var3[var0.ㅤࣲࣵࣴ()] = var8;
        return var8;
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣲࣦࣵ = null;
        ㅤࣶࣾࣷ = null;
    }

    private static boolean ㅤࣦࣵࣥ(QuestGroup var0) {
        return "main".equals(var0.ㅤࣦࣨࣻ()) || "tech_tree".equals(var0.ㅤࣦࣨࣻ());
    }

    private static int ㅤࣺ࣬ࣾ() {
        return 44;
    }

    private int ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮ࣩࣳ - 12;
    }

    private int ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ() - (this.ㅤࣺ࣪ࣼ.size() > this.ㅤࣼࣨࣽ ? 3 : 0);
    }

    private void ㅤࣦࣵࣥ(String var1) {
        QuestBookSession.ㅤࣦࣵࣥ(var1);
        this.ㅤࣺ࣪ࣼ.clear();
        this.ㅤࣳࣥࣸ.clear();
        this.ㅤࣦࣻࣧ = 0;
        var1 = var1.strip().toLowerCase(Locale.ROOT);
        this.ㅤࣲ࣮࣭ = var1.isEmpty();
        int var2 = 0;
        if (!this.ㅤࣲ࣮࣭) {
            for (int var3 = 0; var3 < this.ㅤࣶࣻࣧ.size(); var3++) {
                ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ var4;
                if ((var4 = (ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ)this.ㅤࣶࣻࣧ.get(var3)).haystack.contains(var1) && var2++ < 200) {
                    this.ㅤࣳࣥࣸ.add(var4);
                }
            }
        }

        this.ㅤࣼࣨࣽ = Math.min(this.ㅤࣳࣥࣸ.size(), this.ㅤࣥࣨࣻ);
        this.ㅤࣺ࣬ࣾ(var1);
        this.ㅤࣳࣥࣸ.clear();
        this.ㅤࣣࣸࣴ = this.ㅤࣺ࣪ࣼ.isEmpty() ? -1 : 0;
        this.ㅤࣧࣼࣤ = null;
        this.ㅤࣾࣼࣼ = this.ㅤࣺ࣪ࣼ.isEmpty()
            ? FormattedCharSequence.EMPTY
            : ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var2 > 200 ? QuestScreenLang.ㅤࣱࣶࣳ.ㅤࣦࣵࣥ(var2, 200) : QuestScreenLang.ㅤࣱ࣭ࣻ.ㅤࣦࣵࣥ(var2), this.ㅤ࣮࣭ࣺ());
        int var7 = this.ㅤࣲ࣮࣭ ? 0 : Math.max(1, this.ㅤࣼࣨࣽ);
        this.ㅤ࣯ࣸࣨ = ㅤࣺ࣬ࣾ() + (var7 > 0 ? 4 + var7 * 18 : 0) + (this.ㅤࣺ࣪ࣼ.isEmpty() ? 0 : 13);
        int var8 = (this.ㅤ࣬ࣻࣤ.ㅤ࣯ࣴ࣪() - this.ㅤ࣮ࣩࣳ) / 2;
        int var6 = Math.max(8, Math.min(24, this.ㅤ࣬ࣻࣤ.ㅤࣱࣳࣥ() - 8 - this.ㅤ࣯ࣸࣨ));
        this.layout(var3x -> var3x.positionType(TaffyPosition.ABSOLUTE).left(var8).top(var6).size(this.ㅤ࣮ࣩࣳ, this.ㅤ࣯ࣸࣨ));
    }

    private void ㅤࣺ࣬ࣾ(String var1) {
        Font var2 = UIText.font();
        int var3;
        int var4 = ((var3 = this.ㅤ࣮࣭ࣺ() - (this.ㅤࣳࣥࣸ.size() > this.ㅤࣼࣨࣽ ? 3 : 0)) << 1) / 5;
        int var5 = 0;

        for (int var6 = 0; var6 < this.ㅤࣳࣥࣸ.size(); var6++) {
            var5 = Math.max(var5, Math.min(var4, var2.width(((ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var6)).chapter)));
        }

        int var16 = var3 - 33 - 8 - var5 - 2;
        var3 = var2.width("\u2026");

        for (int var15 = 0; var15 < this.ㅤࣳࣥࣸ.size(); var15++) {
            ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ var7;
            FormattedCharSequence var8 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((var7 = (ㅤࣲ࣬ࣼ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var15)).chapter, var5);
            int var9 = var2.width(var7.title) > var16;
            FormattedCharSequence var10 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var7.title, var16);
            var9 = var9 ? var16 - var3 : var16;
            int var11 = 0;
            int var12 = 0;
            byte var13;
            if ((var13 = (byte)(var7.lowerTitle == null ? -1 : var7.lowerTitle.indexOf(var1))) >= 0
                && (var11 = var2.width(var7.plainTitle.substring(0, var13))) < var9) {
                var12 = var2.width(var2.plainSubstrByWidth(var7.plainTitle.substring(var13, var13 + var1.length()), var9 - var11));
            }

            this.ㅤࣺ࣪ࣼ.add(new ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ(var7.quest, var10, var8, var2.width(var8), var11, var12));
        }
    }

    private void ㅤ࣯ࣴ࣪() {
        ㅤࣱࣤࣸ var1 = this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ();
        long var2;
        long var4 = (var2 = this.ㅤ࣬ࣻࣤ.ㅤࣥࣼࣷ()) / 1000L;
        if (var1 != this.ㅤࣧࣼࣤ || var1.ㅤࣲࣦࣻ() != this.ㅤࣰࣹࣳ || var4 != this.ㅤࣲࣺ࣬) {
            this.ㅤࣧࣼࣤ = var1;
            this.ㅤࣰࣹࣳ = var1.ㅤࣲࣦࣻ();
            this.ㅤࣲࣺ࣬ = var4;

            for (int var6 = 0; var6 < this.ㅤࣺ࣪ࣼ.size(); var6++) {
                ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ var5;
                (var5 = (ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(var6)).ㅤࣥࣼࣷ = ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(var1, var5.ㅤࣦࣵࣥ, var2);
            }
        }
    }

    private int ㅤࣱࣳࣥ() {
        return this.getPositionY() + 2 + 17 + 1 + 4 + 14 + 4;
    }

    private int ㅤࣥࣼࣷ() {
        return this.getPositionX() + this.ㅤ࣮ࣩࣳ - 2 - 2 - 13;
    }

    private int ㅤࣹࣳࣷ() {
        return this.getPositionY() + 2 + 2;
    }

    private boolean ㅤࣦࣵࣥ(double var1, double var3) {
        return ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((int)Math.floor(var1), (int)Math.floor(var3), this.ㅤࣥࣼࣷ(), this.ㅤࣹࣳࣷ(), 13, 13);
    }

    private int ㅤࣺ࣬ࣾ(double var1, double var3) {
        int var5 = this.getPositionX() + 2 + 4;
        int var6 = this.ㅤࣱࣳࣥ();
        if (!(var1 < var5) && !(var1 >= var5 + this.ㅤࣦࣨࣻ()) && !(var3 < var6) && !(var3 >= var6 + this.ㅤࣼࣨࣽ * 18)) {
            int var7;
            return (var7 = this.ㅤࣦࣻࣧ + (int)((var3 - var6) / 18.0)) < this.ㅤࣺ࣪ࣼ.size() ? var7 : -1;
        } else {
            return -1;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        this.ㅤࣶࣹࣳ.tick();
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        ㅤࣰ࣭ࣼ var5 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        Font var6 = UIText.font();
        int var7 = this.getPositionX();
        int var8 = this.getPositionY();
        int var9 = this.ㅤ࣮ࣩࣳ;
        this.ㅤࣶࣹࣳ.setTextColor(var5.ㅤࣦࣨࣻ());
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var7, var8, var9, this.ㅤ࣯ࣸࣨ, 17);
        int var10 = var7 + 2 + 4;
        int var11 = this.ㅤ࣮࣭ࣺ();
        var1.drawString(var6, this.ㅤ࣯࣫ࣼ, var7 + (var9 - this.ㅤࣣࣻ࣬) / 2, UIText.centerY(var8 + 2, 17), var5.ㅤࣦࣨࣻ(), false);
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, this.ㅤࣥࣼࣷ(), this.ㅤࣹࣳࣷ(), this.ㅤࣦࣵࣥ(var2, var3));
        var7 = var8 + 2 + 17 + 1 + 4;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var10, var7, var11, 14);
        var8 = this.ㅤࣱࣳࣥ();
        var9 = this.ㅤࣦࣨࣻ();
        int var12 = this.ㅤࣼࣨࣽ * 18;
        int var13 = this.ㅤࣺ࣬ࣾ(var2, var3);
        this.ㅤ࣯ࣴ࣪();

        for (int var14 = 0; var14 < this.ㅤࣼࣨࣽ; var14++) {
            int var15 = this.ㅤࣦࣻࣧ + var14;
            int var16 = var8 + var14 * 18;
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var10, var16, var9, 18, var15 == this.ㅤࣣࣸࣴ, var15 == var13);
            int var17 = var16 + 6;
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var10 + 4, var17, var10 + 4 + 6, var17 + 6, var5.ㅤࣦࣵࣥ(ㅤࣺࣸࣳ.ㅤࣦࣵࣥ(QuestBookStyle.ㅤࣦࣵࣥ(), ((ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(var15)).ㅤࣥࣼࣷ)));
        }

        int var35;
        if ((var35 = this.ㅤࣺ࣪ࣼ.size() - this.ㅤࣼࣨࣽ) > 0 && var12 > 0) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var10 + var11 - 2, var8, var12, this.ㅤࣦࣻࣧ * 18, var35 * 18);
        }

        var1.flush();
        int var37 = var7 + 3;
        this.ㅤࣶࣹࣳ.setX(var10 + 3);
        this.ㅤࣶࣹࣳ.setY(var37);
        this.ㅤࣶࣹࣳ.render(var1, var2, var3, var4);
        if (this.ㅤࣶࣹࣳ.getValue().isEmpty()) {
            var1.drawString(var6, this.ㅤ࣮࣮ࣷ, var10 + 3, var37, var5.ㅤࣱࣳࣥ(), false);
        }

        if (!this.ㅤࣲ࣮࣭ && this.ㅤࣺ࣪ࣼ.isEmpty()) {
            var1.drawString(var6, this.ㅤࣲࣹ࣬, var10 + 4, UIText.centerY(var8, 18), var5.ㅤ࣯ࣴ࣪(), false);
        }

        if (!this.ㅤࣺ࣪ࣼ.isEmpty()) {
            var1.drawString(var6, this.ㅤࣾࣼࣼ, var10, var8 + var12 + 3 + 1, var5.ㅤ࣯ࣴ࣪(), false);
        }

        if (this.ㅤࣼࣨࣽ != 0) {
            long var38 = this.ㅤ࣬ࣻࣤ.ㅤࣥࣼࣷ();
            UIClip.push(var1, var10, var8, var9, var12);

            for (int var18 = 0; var18 < this.ㅤࣼࣨࣽ; var18++) {
                ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ var20 = (ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(this.ㅤࣦࣻࣧ + var18);
                int var22 = var8 + var18 * 18;
                QuestIconRenderer.ㅤࣦࣵࣥ(var1, var20.ㅤࣦࣵࣥ.ㅤࣩࣴࣻ(), var10 + 13, var22 + 1, 16.0F, var38);
            }

            PoseStack var19;
            (var19 = var1.pose()).pushPose();
            var19.translate(0.0F, 0.0F, 160.0F);
            var3 = var10 + var9 - 2;
            int var23 = var5.ㅤࣩࣴࣻ();
            var7 = var5.ㅤࣹ࣪ࣵ();

            for (int var28 = 0; var28 < this.ㅤࣼࣨࣽ; var28++) {
                ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ var30;
                if ((var30 = (ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(this.ㅤࣦࣻࣧ + var28)).ㅤࣱࣳࣥ > 0) {
                    var12 = UIText.centerY(var8 + var28 * 18, 18);
                    var13 = var10 + 33 + var30.ㅤ࣯ࣴ࣪;
                    var35 = var12 + 8 + 1;
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var13 - 1, var12 - 1, var13 + var30.ㅤࣱࣳࣥ, var35, var23);
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var13 - 1, var35 - 1, var13 + var30.ㅤࣱࣳࣥ, var35, var7);
                }
            }

            var1.flush();

            for (int var29 = 0; var29 < this.ㅤࣼࣨࣽ; var29++) {
                ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ var31 = (ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(this.ㅤࣦࣻࣧ + var29);
                var12 = UIText.centerY(var8 + var29 * 18, 18);
                var1.drawString(var6, var31.ㅤࣺ࣬ࣾ, var10 + 33, var12, var5.ㅤࣦࣨࣻ(), false);
                var1.drawString(var6, var31.ㅤ࣮࣭ࣺ, var3 - var31.ㅤࣦࣨࣻ, var12, var5.ㅤ࣮ࣽࣨ(), false);
            }

            var19.popPose();
            UIClip.pop(var1);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInForeground(var1, var2, var3, var4);
        if (this.gui != null && this.gui.getModularUIGui() != null && this.ㅤࣦࣵࣥ(var2, var3)) {
            this.gui.getModularUIGui().setHoverTooltip(this.ㅤࣩࣨࣴ, ItemStack.EMPTY, null, null);
        }
    }

    private void ㅤࣦࣵࣥ(int var1) {
        if (!this.ㅤࣺ࣪ࣼ.isEmpty()) {
            this.ㅤࣣࣸࣴ = Math.max(0, Math.min(this.ㅤࣺ࣪ࣼ.size() - 1, var1));
            if (this.ㅤࣣࣸࣴ < this.ㅤࣦࣻࣧ) {
                this.ㅤࣦࣻࣧ = this.ㅤࣣࣸࣴ;
            } else {
                if (this.ㅤࣣࣸࣴ >= this.ㅤࣦࣻࣧ + this.ㅤࣼࣨࣽ) {
                    this.ㅤࣦࣻࣧ = this.ㅤࣣࣸࣴ - this.ㅤࣼࣨࣽ + 1;
                }
            }
        }
    }

    private void ㅤࣺ࣬ࣾ(int var1) {
        if (var1 >= 0 && var1 < this.ㅤࣺ࣪ࣼ.size()) {
            Quest var2 = ((ㅤࣲ࣬ࣼ.ㅤ࣯ࣩࣥ)this.ㅤࣺ࣪ࣼ.get(var1)).ㅤࣦࣵࣥ;
            playButtonClickSound();
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣨࣻ();
            this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var2);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean keyPressed(int var1, int var2, int var3) {
        switch (var1) {
            case 256:
                this.ㅤ࣬ࣻࣤ.ㅤࣦࣨࣻ();
                break;
            case 257:
            case 335:
                this.ㅤࣺ࣬ࣾ(this.ㅤࣣࣸࣴ);
                break;
            case 264:
                this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ + 1);
                break;
            case 265:
                this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ - 1);
                break;
            case 266:
                this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ - this.ㅤࣼࣨࣽ);
                break;
            case 267:
                this.ㅤࣦࣵࣥ(this.ㅤࣣࣸࣴ + this.ㅤࣼࣨࣽ);
                break;
            default:
                this.ㅤࣶࣹࣳ.keyPressed(var1, var2, var3);
        }

        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean charTyped(char var1, int var2) {
        this.ㅤࣶࣹࣳ.charTyped(var1, var2);
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        if (this.ㅤࣦࣵࣥ(var1, var3)) {
            if (var5 == 0) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                this.ㅤ࣬ࣻࣤ.ㅤࣦࣨࣻ();
            }

            return true;
        } else {
            int var6;
            if ((var6 = this.ㅤࣺ࣬ࣾ(var1, var3)) >= 0) {
                if (var5 == 0) {
                    this.ㅤࣺ࣬ࣾ(var6);
                }

                return true;
            } else {
                this.ㅤࣶࣹࣳ.mouseClicked(var1, var3, var5);
                return true;
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseWheelMove(double var1, double var3, double var5) {
        if (!this.isMouseOverElement(var1, var3)) {
            return false;
        }

        int var7 = Math.max(0, this.ㅤࣺ࣪ࣼ.size() - this.ㅤࣼࣨࣽ);
        if (var5 != 0.0 && var7 > 0) {
            this.ㅤࣦࣻࣧ = Math.max(0, Math.min(var7, this.ㅤࣦࣻࣧ - (int)Math.signum(var5)));
        }

        return true;
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤ࣯ࣩࣥ {
        final Quest ㅤࣦࣵࣥ;
        final FormattedCharSequence ㅤࣺ࣬ࣾ;
        final FormattedCharSequence ㅤ࣮࣭ࣺ;
        final int ㅤࣦࣨࣻ;
        final int ㅤ࣯ࣴ࣪;
        final int ㅤࣱࣳࣥ;
        byte ㅤࣥࣼࣷ;

        ㅤ࣯ࣩࣥ(Quest var1, FormattedCharSequence var2, FormattedCharSequence var3, int var4, int var5, int var6) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var6;
        }
    }

    record ㅤࣩࣸࣻ(Quest quest, String haystack, Component title, String plainTitle, @Nullable String lowerTitle, Component chapter) {
        ㅤࣩࣸࣻ(Quest quest, String haystack, Component title, String plainTitle, String lowerTitle, Component chapter) {
            this.quest = quest;
            this.haystack = haystack;
            this.title = title;
            this.plainTitle = plainTitle;
            this.lowerTitle = lowerTitle;
            this.chapter = chapter;
        }
    }
}
