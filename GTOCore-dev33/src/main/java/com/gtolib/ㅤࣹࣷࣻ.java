package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIClip;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.utils.UIPreferences;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestGroup;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookSession;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.List;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣹࣷࣻ extends UIElement {
    private static final String ㅤࣦࣵࣥ = "gtocore.questbook.chapter_panel.pinned";
    private static final String ㅤࣺ࣬ࣾ = "gtocore.questbook.chapter_panel.collapsed";
    private static final byte ㅤ࣮࣭ࣺ = 0;
    private static final byte ㅤࣦࣨࣻ = 1;
    private static final int ㅤ࣯ࣴ࣪ = 16;
    private static final int ㅤࣱࣳࣥ = 2;
    private static final int ㅤࣥࣼࣷ = 22;
    private static final int ㅤࣹࣳࣷ = 8;
    private static final int ㅤࣲ࣯ࣣ = 6;
    private static final int ㅤࣲࣦࣻ = 12;
    private static final int ㅤ࣭ࣤࣳ = 3;
    private static final int ㅤࣰࣥࣳ = 2;
    private static final int ㅤ࣭ࣩࣶ = 6;
    private static final int ㅤࣹࣦ࣪ = 3;
    private static final int ㅤࣲࣶࣥ = 4;
    private static final int ㅤࣩࣴࣻ = 8;
    private static final int ㅤ࣮ࣽࣨ = 4;
    private static final int ㅤࣹ࣪ࣵ = 6;
    private static final int ㅤ࣫ࣼࣴ = 200;
    private static final long ㅤࣱࣾࣧ = 400L;
    private static final byte ㅤࣰࣶࣷ = 0;
    private static final byte ㅤࣩ࣭ࣨ = 1;
    private static final byte ㅤ࣬ࣾࣨ = 2;
    private static final byte ㅤࣲ࣮ࣤ = 3;
    private final ㅤࣺࣷࣻ ㅤࣶࣵࣤ;
    private boolean ㅤࣲࣦࣵ;
    private final ObjectOpenHashSet<String> ㅤࣶࣾࣷ = new ObjectOpenHashSet();
    private boolean ㅤ࣬ࣻࣤ;
    private long ㅤࣶࣻࣧ = -1L;
    private final ObjectArrayList<ㅤࣹࣷࣻ.ㅤࣩࣸࣻ> ㅤࣳࣥࣸ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣹࣷࣻ.ㅤࣩࣸࣻ> ㅤࣺ࣪ࣼ = new ObjectArrayList();
    private final IntArrayList ㅤࣶࣹࣳ = new IntArrayList();
    private final IntArrayList ㅤ࣯࣫ࣼ = new IntArrayList();
    private int ㅤࣣࣻ࣬;
    private final Reference2ObjectOpenHashMap<QuestChapter, List<Component>> ㅤࣩࣨࣴ = new Reference2ObjectOpenHashMap();
    private final Reference2ObjectOpenHashMap<Object, Component> ㅤ࣮࣮ࣷ = new Reference2ObjectOpenHashMap();
    private FormattedCharSequence ㅤࣲࣹ࣬ = FormattedCharSequence.EMPTY;
    private int ㅤࣾࣼࣼ;
    private int ㅤ࣮ࣩࣳ;
    private int ㅤࣥࣨࣻ;
    private int ㅤ࣯ࣸࣨ;
    private boolean ㅤࣼࣨࣽ = true;
    private boolean ㅤࣣࣸࣴ = true;
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣦࣻࣧ;
    private int ㅤࣲ࣮࣭ = -1;
    private int ㅤࣧࣼࣤ = -1;
    @Nullable
    private QuestBookStyle ㅤࣰࣹࣳ;
    @Nullable
    private QuestChapter ㅤࣲࣺ࣬;
    private FormattedCharSequence ㅤࣰࣱࣽ = FormattedCharSequence.EMPTY;
    private String ㅤ࣪ࣴ࣪ = "";
    private int ㅤࣲࣵࣴ;
    private byte ㅤࣰࣦࣸ;
    private int ㅤࣣࣾࣤ;
    private final ObjectArrayList<Component> ㅤࣶࣶ࣫ = new ObjectArrayList();
    private final Component ㅤࣴ࣫ࣧ = QuestScreenLang.ㅤࣺࣦࣦ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY);

    ㅤࣹࣷࣻ(ㅤࣺࣷࣻ var1, int var2) {
        this.ㅤࣶࣵࣤ = var1;
        this.ㅤ࣯ࣸࣨ = var2;
        this.ㅤࣲࣦࣵ = Boolean.parseBoolean(UIPreferences.get("gtocore.questbook.chapter_panel.pinned", "true"));
        String var6;
        if (!(var6 = UIPreferences.get("gtocore.questbook.chapter_panel.collapsed", "")).isEmpty()) {
            String[] var7;
            int var3 = (var7 = var6.split(",")).length;

            for (int var4 = 0; var4 < var3; var4++) {
                String var5;
                if (!(var5 = var7[var4]).isBlank()) {
                    this.ㅤࣶࣾࣷ.add(var5.trim());
                }
            }
        }

        this.ㅤࣾࣼࣼ = QuestBookStyle.ㅤࣦࣵࣥ().ㅤ࣪ࣵࣻ();
        this.layout(var2x -> var2x.positionType(TaffyPosition.ABSOLUTE).left(0.0F).top(0.0F).size(this.ㅤࣾࣼࣼ, var2));
    }

    void ㅤࣦࣵࣥ(int var1) {
        this.ㅤ࣯ࣸࣨ = var1;
        this.layout(var2 -> var2.size(this.ㅤࣾࣼࣼ, var1));
        this.ㅤ࣭ࣤࣳ();
        this.ㅤࣼࣨࣽ = true;
        this.ㅤࣣࣸࣴ = true;
    }

    int ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣦࣵ && !this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ() ? this.ㅤࣾࣼࣼ : QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ();
    }

    private boolean ㅤ࣮࣭ࣺ() {
        return !this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ() && (this.ㅤࣲࣦࣵ || this.ㅤ࣬ࣻࣤ);
    }

    private int ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ() ? this.ㅤࣾࣼࣼ : QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ();
    }

    void ㅤࣺ࣬ࣾ() {
        this.ㅤࣼࣨࣽ = true;
        this.ㅤࣣࣸࣴ = true;
        this.ㅤ࣯ࣴ࣪();
    }

    void ㅤࣦࣵࣥ(boolean var1) {
        ㅤࣱࣤࣸ var2 = this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ();
        QuestBookStyle var3 = QuestBookStyle.ㅤࣦࣵࣥ();
        if (var1 || var2 != this.ㅤࣦࣻࣧ || var2.ㅤࣲࣦࣻ() != this.ㅤࣲ࣮࣭ || UIText.generation() != this.ㅤࣧࣼࣤ || var3 != this.ㅤࣰࣹࣳ) {
            this.ㅤࣦࣻࣧ = var2;
            this.ㅤࣲ࣮࣭ = var2.ㅤࣲࣦࣻ();
            this.ㅤࣧࣼࣤ = UIText.generation();
            this.ㅤࣰࣹࣳ = var3;
            this.ㅤࣦࣵࣥ(var2);
            this.ㅤ࣯ࣴ࣪();
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1) {
        QuestBookStyle var2 = QuestBookStyle.ㅤࣦࣵࣥ();
        Font var3 = UIText.font();
        UUID var4 = this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ();
        int var5 = var2.ㅤࣱ࣭ࣣ();
        this.ㅤࣳࣥࣸ.clear();
        this.ㅤࣺ࣪ࣼ.clear();
        this.ㅤࣶࣹࣳ.clear();
        this.ㅤ࣯࣫ࣼ.clear();
        int var6 = 0;
        ObjectList var7 = QuestBook.ㅤ࣯ࣴ࣪();

        for (int var8 = 0; var8 < var7.size(); var8++) {
            QuestGroup var9 = (QuestGroup)var7.get(var8);
            if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var9)) {
                byte var10 = 0;
                boolean var11 = false;
                Component var12 = null;
                if (!var9.ㅤࣱࣳࣥ()) {
                    ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var13;
                    (var13 = new ㅤࣹࣷࣻ.ㅤࣩࣸࣻ()).ㅤࣦࣵࣥ = 0;
                    var13.ㅤࣺ࣬ࣾ = var9;
                    var13.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ(var9, var9.ㅤࣹࣳࣷ());
                    var13.ㅤࣲࣦࣻ = this.ㅤࣶࣾࣷ.contains(var9.ㅤࣦࣨࣻ());
                    var13.ㅤࣰࣥࣳ = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var4, var9);
                    this.ㅤࣳࣥࣸ.add(var13);
                    var10 = 8;
                    var11 = var13.ㅤࣲࣦࣻ;
                    var12 = var13.ㅤࣱࣳࣥ;
                }

                boolean var26 = false;
                ObjectList var14 = var9.ㅤࣲ࣯ࣣ();

                for (int var15 = 0; var15 < var14.size(); var15++) {
                    QuestChapter var16 = (QuestChapter)var14.get(var15);
                    if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var16)) {
                        ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var17;
                        (var17 = new ㅤࣹࣷࣻ.ㅤࣩࣸࣻ()).ㅤࣦࣵࣥ = 1;
                        var17.ㅤࣺ࣬ࣾ = var9;
                        var17.ㅤ࣮࣭ࣺ = var16;
                        var17.ㅤࣦࣨࣻ = var10;
                        var17.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ(var16, var16.ㅤࣲࣦࣻ());
                        var17.ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(var1, var16);
                        var17.ㅤࣰࣥࣳ = ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, var4, var16);
                        var17.ㅤ࣭ࣩࣶ = var17.ㅤ࣭ࣤࣳ == 3;
                        var17.ㅤࣹࣳࣷ = var17.ㅤ࣭ࣩࣶ ? null : QuestScreenLang.ㅤ࣮ࣸࣥ.ㅤࣦࣵࣥ(ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var1, var16)).withStyle(ChatFormatting.GRAY);
                        if (!var11) {
                            this.ㅤࣳࣥࣸ.add(var17);
                        }

                        if (!var17.ㅤ࣭ࣩࣶ) {
                            if (!var26 && !this.ㅤࣺ࣪ࣼ.isEmpty()) {
                                this.ㅤ࣯࣫ࣼ.add(var6 + 3);
                                var6 += 7;
                            }

                            var26 = true;
                            var17.ㅤࣥࣼࣷ = (Component)(var12 == null ? var17.ㅤࣱࣳࣥ : QuestScreenLang.ㅤࣽࣾࣴ.ㅤࣦࣵࣥ(var12, var17.ㅤࣱࣳࣥ));
                            this.ㅤࣺ࣪ࣼ.add(var17);
                            this.ㅤࣶࣹࣳ.add(var6);
                            var6 += var5;
                        }
                    }
                }
            }
        }

        this.ㅤࣣࣻ࣬ = var6;
        Component var18 = this.ㅤࣦࣵࣥ(QuestBook.ㅤࣦࣨࣻ(), QuestBook.ㅤࣦࣨࣻ().ㅤࣲࣦࣻ());
        byte var19 = 16;
        int var20 = 22 + var3.width(var18) + var19;

        for (int var21 = 0; var21 < this.ㅤࣳࣥࣸ.size(); var21++) {
            ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var23 = (ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var21);
            var20 = Math.max(var20, ㅤࣦࣵࣥ(var23) + var3.width(var23.ㅤࣱࣳࣥ) + var19);
        }

        int var22;
        if ((var22 = Math.max(var2.ㅤ࣪ࣵࣻ(), Math.min(var2.ㅤ࣯ࣶࣴ(), var20))) != this.ㅤࣾࣼࣼ) {
            this.ㅤࣾࣼࣼ = var22;
            this.layout(var1x -> var1x.size(this.ㅤࣾࣼࣼ, this.ㅤ࣯ࣸࣨ));
        }

        this.ㅤࣲࣹ࣬ = ㅤࣦࣵࣥ(var18, this.ㅤࣾࣼࣼ - 22 - var19);

        for (int var24 = 0; var24 < this.ㅤࣺ࣪ࣼ.size(); var24++) {
            this.ㅤࣦࣵࣥ((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var24), var19);
        }

        for (int var25 = 0; var25 < this.ㅤࣳࣥࣸ.size(); var25++) {
            this.ㅤࣦࣵࣥ((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var25), var19);
        }

        this.ㅤ࣭ࣤࣳ();
    }

    private void ㅤ࣯ࣴ࣪() {
        QuestChapter var1 = this.ㅤࣶࣵࣤ.ㅤ࣮ࣽࣨ();
        this.ㅤࣲࣺ࣬ = var1;
        if (var1 == null) {
            this.ㅤࣣࣾࣤ = 0;
        } else {
            Font var2 = UIText.font();
            this.ㅤࣰࣦࣸ = ㅤࣦࣵࣥ(this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(), var1);
            this.ㅤࣰࣱࣽ = ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ(var1, var1.ㅤࣲࣦࣻ()), 200);
            this.ㅤࣲࣵࣴ = var2.width(this.ㅤࣰࣱࣽ);
            this.ㅤ࣪ࣴ࣪ = QuestScreenLang.ㅤ࣬ࣨࣥ.ㅤࣦࣵࣥ(ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(), var1)).getString();
            this.ㅤࣣࣾࣤ = 28 + this.ㅤࣲࣵࣴ + 6 + var2.width(this.ㅤ࣪ࣴ࣪) + 8;
        }
    }

    private static byte ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, QuestChapter var1) {
        if (!ㅤࣺࣷࣻ.ㅤࣦࣵࣥ(var0, var1)) {
            return 3;
        } else if (ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var0, var1) >= 100) {
            return 2;
        } else {
            return (byte)(var0.ㅤࣦࣵࣥ(var1) ? 1 : 0);
        }
    }

    private static int ㅤࣦࣵࣥ(QuestBookStyle.ㅤࣩࣸࣻ var0, byte var1) {
        switch (var1) {
            case 1:
                return var0.chapterInProgress();
            case 2:
                return var0.chapterCompleted();
            case 3:
                return var0.chapterEmpty();
            default:
                return var0.chapterNotStarted();
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var1, int var2) {
        var2 = this.ㅤࣾࣼࣼ - ㅤࣦࣵࣥ(var1) - var2;
        var1.ㅤࣲ࣯ࣣ = UIText.font().width(var1.ㅤࣱࣳࣥ) > var2;
        var1.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ, var2);
    }

    private static int ㅤࣦࣵࣥ(ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var0) {
        return var0.ㅤࣦࣵࣥ == 0 ? 22 : 22 + var0.ㅤࣦࣨࣻ;
    }

    private Component ㅤࣦࣵࣥ(Object var1, Component var2) {
        Component var3;
        if ((var3 = (Component)this.ㅤ࣮࣮ࣷ.get(var1)) == null) {
            var3 = var2;
            this.ㅤ࣮࣮ࣷ.put(var1, var3);
        }

        return var3;
    }

    private static FormattedCharSequence ㅤࣦࣵࣥ(Component var0, int var1) {
        Font var2;
        if ((var2 = UIText.font()).width(var0) <= var1) {
            return var0.getVisualOrderText();
        }

        int var3 = var2.width("\u2026");
        FormattedText var4 = var2.substrByWidth(var0, Math.max(0, var1 - var3));
        return Language.getInstance().getVisualOrder(FormattedText.composite(new FormattedText[]{var4, FormattedText.of("\u2026")}));
    }

    private int ㅤࣱࣳࣥ() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣱ࣭ࣣ();
    }

    private int ㅤࣥࣼࣷ() {
        return this.getPositionY() + this.ㅤࣱࣳࣥ() + 1;
    }

    private int ㅤࣹࣳࣷ() {
        return Math.max(0, this.ㅤ࣯ࣸࣨ - this.ㅤࣱࣳࣥ() - 1);
    }

    private int ㅤࣲ࣯ࣣ() {
        return Math.max(0, this.ㅤࣳࣥࣸ.size() * this.ㅤࣱࣳࣥ() - this.ㅤࣹࣳࣷ());
    }

    private int ㅤࣲࣦࣻ() {
        return Math.max(0, this.ㅤࣣࣻ࣬ - this.ㅤࣹࣳࣷ());
    }

    private void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣮ࣩࣳ = Math.max(0, Math.min(this.ㅤࣲ࣯ࣣ(), this.ㅤ࣮ࣩࣳ));
        this.ㅤࣥࣨࣻ = Math.max(0, Math.min(this.ㅤࣲࣦࣻ(), this.ㅤࣥࣨࣻ));
    }

    private void ㅤࣰࣥࣳ() {
        QuestChapter var1 = this.ㅤࣶࣵࣤ.ㅤ࣮ࣽࣨ();
        int var2 = this.ㅤࣱࣳࣥ();
        int var3 = this.ㅤࣹࣳࣷ();

        for (int var4 = 0; var4 < this.ㅤࣳࣥࣸ.size(); var4++) {
            if (((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var4)).ㅤ࣮࣭ࣺ == var1 && ((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var4)).ㅤࣦࣵࣥ == 1) {
                int var5;
                if ((var5 = var4 * var2) < this.ㅤ࣮ࣩࣳ) {
                    this.ㅤ࣮ࣩࣳ = var5;
                } else if (var5 + var2 > this.ㅤ࣮ࣩࣳ + var3) {
                    this.ㅤ࣮ࣩࣳ = var5 + var2 - var3;
                }

                this.ㅤ࣭ࣤࣳ();
                return;
            }
        }
    }

    private void ㅤ࣭ࣩࣶ() {
        QuestChapter var1 = this.ㅤࣶࣵࣤ.ㅤ࣮ࣽࣨ();
        int var2 = this.ㅤࣱࣳࣥ();
        int var3 = this.ㅤࣹࣳࣷ();

        for (int var4 = 0; var4 < this.ㅤࣺ࣪ࣼ.size(); var4++) {
            if (((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var4)).ㅤ࣮࣭ࣺ == var1) {
                int var5;
                if ((var5 = this.ㅤࣶࣹࣳ.getInt(var4)) < this.ㅤࣥࣨࣻ) {
                    this.ㅤࣥࣨࣻ = var5;
                } else if (var5 + var2 > this.ㅤࣥࣨࣻ + var3) {
                    this.ㅤࣥࣨࣻ = var5 + var2 - var3;
                }

                this.ㅤ࣭ࣤࣳ();
                return;
            }
        }
    }

    private int ㅤࣹࣦ࣪() {
        return this.getPositionX() + this.ㅤࣾࣼࣼ - 2 - 16;
    }

    private int ㅤࣲࣶࣥ() {
        return this.getPositionX() + this.ㅤࣾࣼࣼ - 12;
    }

    public boolean isMouseOverElement(double var1, double var3) {
        int var5 = this.getPositionX();
        int var6 = this.getPositionY();
        return var1 >= var5 && var1 < var5 + this.ㅤࣦࣨࣻ() && var3 >= var6 && var3 < var6 + this.getSizeHeight();
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        this.ㅤࣦࣵࣥ(var2, var3);
        PoseStack var5;
        (var5 = var1.pose()).pushPose();
        var5.translate(0.0F, 0.0F, 220.0F);
        if (this.ㅤ࣮࣭ࣺ()) {
            this.ㅤࣺ࣬ࣾ(var1, var2, var3);
        } else {
            this.ㅤࣦࣵࣥ(var1, var2, var3);
            this.ㅤࣦࣵࣥ(var1);
            if (this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ()) {
                this.ㅤࣺ࣬ࣾ(var1);
            }
        }

        var5.popPose();
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3) {
        QuestBookStyle var4;
        QuestBookStyle.ㅤࣩࣸࣻ var5 = (var4 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
        int var6 = this.getPositionX();
        int var7 = this.getPositionY();
        int var8 = this.getSizeHeight();
        int var9 = var4.ㅤࣺࣶࣻ();
        int var10 = this.ㅤࣱࣳࣥ();
        int var11 = var9 - 1;
        boolean var18 = !this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ() && !this.ㅤࣶࣵࣤ.ㅤࣲ࣮ࣤ() && this.isMouseOverElement(var2, var3);
        int var12 = this.ㅤࣥࣼࣷ();
        int var13 = this.ㅤࣹࣳࣷ();
        if (this.ㅤࣣࣸࣴ) {
            this.ㅤࣣࣸࣴ = false;
            this.ㅤ࣭ࣩࣶ();
        }

        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var7, var6 + var9, var7 + var8, var5.stripFill());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6 + var11, var7, var6 + var9, var7 + var8, var5.stripBorder());
        if (var18 && var3 < var7 + var10) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var7, var6 + var11, var7 + var10, var5.hoverFill());
        }

        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var7 + var10, var6 + var11, var7 + var10 + 1, var5.separator());
        var1.flush();
        long var15 = this.ㅤࣶࣵࣤ.ㅤࣥࣼࣷ();
        QuestIconRenderer.ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣦࣨࣻ().ㅤࣩࣴࣻ(), var6 + (var11 - 16) / 2, var7 + (var10 - 16) / 2, 16.0F, var15);
        var1.flush();
        QuestChapter var19 = this.ㅤࣶࣵࣤ.ㅤ࣮ࣽࣨ();
        UIClip.push(var1, var6, var12, var11, var13);

        for (int var20 = 0; var20 < this.ㅤࣺ࣪ࣼ.size(); var20++) {
            if ((var9 = var12 + this.ㅤࣶࣹࣳ.getInt(var20) - this.ㅤࣥࣨࣻ) + var10 > var12 && var9 < var12 + var13) {
                ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var14 = (ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var20);
                boolean var17 = var18 && var3 >= var9 && var3 < var9 + var10 && var3 >= var12 && var3 < var12 + var13;
                if (var14.ㅤ࣮࣭ࣺ == var19) {
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var6, var9, var11, var10);
                } else if (var17) {
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var9, var6 + var11, var9 + var10, var5.hoverFill());
                }
            }
        }

        for (int var21 = 0; var21 < this.ㅤ࣯࣫ࣼ.size(); var21++) {
            if ((var9 = var12 + this.ㅤ࣯࣫ࣼ.getInt(var21) - this.ㅤࣥࣨࣻ) >= var12 && var9 < var12 + var13) {
                ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6 + 4, var9, var6 + var11 - 4, var9 + 1, var5.separator());
            }
        }

        var1.flush();

        for (int var22 = 0; var22 < this.ㅤࣺ࣪ࣼ.size(); var22++) {
            QuestChapter var28;
            if ((var9 = var12 + this.ㅤࣶࣹࣳ.getInt(var22) - this.ㅤࣥࣨࣻ) + var10 > var12
                && var9 < var12 + var13
                && (var28 = ((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var22)).ㅤ࣮࣭ࣺ) != null) {
                QuestIconRenderer.ㅤࣦࣵࣥ(var1, var28.ㅤࣩࣴࣻ(), var6 + 2, var9 + (var10 - 16) / 2, 16.0F, var15);
            }
        }

        PoseStack var23;
        (var23 = var1.pose()).pushPose();
        var23.translate(0.0F, 0.0F, 160.0F);

        for (int var27 = 0; var27 < this.ㅤࣺ࣪ࣼ.size(); var27++) {
            int var29;
            if ((var29 = var12 + this.ㅤࣶࣹࣳ.getInt(var27) - this.ㅤࣥࣨࣻ) + var10 > var12 && var29 < var12 + var13 && ((ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var27)).ㅤࣰࣥࣳ) {
                ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var4, var6 + 2 + 16 + 1, var29 + (var10 - 16) / 2 - 1);
            }
        }

        var1.flush();
        var23.popPose();
        UIClip.pop(var1);
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1) {
        if (this.ㅤࣲࣺ࣬ != null && this.ㅤࣣࣾࣤ > 0) {
            QuestBookStyle var2;
            QuestBookStyle.ㅤࣩࣸࣻ var3 = (var2 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
            int var7 = this.getPositionX() + var2.ㅤࣺࣶࣻ();
            int var4 = this.getPositionY();
            int var5 = this.ㅤࣱࣳࣥ();
            int var6 = var3.separator();
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7, var4, var7 + this.ㅤࣣࣾࣤ, var4 + var5, var3.canvasTitleFill());
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7 + this.ㅤࣣࣾࣤ, var4, var7 + this.ㅤࣣࣾࣤ + 1, var4 + var5, var6);
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var7 - 1, var4 + var5, var7 + this.ㅤࣣࣾࣤ + 1, var4 + var5 + 1, var6);
            var1.flush();
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, this.ㅤࣲࣺ࣬.ㅤࣩࣴࣻ(), var7 + 8, var4 + (var5 - 16) / 2, 16.0F, this.ㅤࣶࣵࣤ.ㅤࣥࣼࣷ());
            int var8 = var7 + 8 + 16 + 4;
            var4 = UIText.centerY(var4, var5);
            Font var10 = UIText.font();
            var1.drawString(var10, this.ㅤࣰࣱࣽ, var8, var4, ㅤࣦࣵࣥ(var3, this.ㅤࣰࣦࣸ), false);
            var1.drawString(var10, this.ㅤ࣪ࣴ࣪, var8 + this.ㅤࣲࣵࣴ + 6, var4, var3.textSecondary(), false);
        }
    }

    private void ㅤࣺ࣬ࣾ(GuiGraphics var1) {
        QuestBookStyle var2 = QuestBookStyle.ㅤࣦࣵࣥ();
        int var3 = this.getPositionX();
        int var4 = this.getPositionY();
        int var5 = var2.ㅤࣺࣶࣻ();
        int var7 = var2.ㅤࣩࣴࣻ();
        PoseStack var6;
        (var6 = var1.pose()).pushPose();
        var6.translate(0.0F, 0.0F, 170.0F);
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3, var4, var3 + var5, var4 + this.getSizeHeight(), var7);
        if (this.ㅤࣲࣺ࣬ != null && this.ㅤࣣࣾࣤ > 0) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var3 + var5, var4, var3 + var5 + this.ㅤࣣࣾࣤ + 1, var4 + this.ㅤࣱࣳࣥ() + 1, var7);
        }

        var1.flush();
        var6.popPose();
    }

    private void ㅤࣺ࣬ࣾ(GuiGraphics var1, int var2, int var3) {
        QuestBookStyle var4;
        QuestBookStyle.ㅤࣩࣸࣻ var5 = (var4 = QuestBookStyle.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(QuestBookSession.ㅤࣺ࣬ࣾ());
        int var6 = this.getPositionX();
        int var7 = this.getPositionY();
        int var8 = this.getSizeHeight();
        int var9 = this.ㅤࣾࣼࣼ;
        int var10 = this.ㅤࣱࣳࣥ();
        int var11 = this.ㅤࣲࣶࣥ();
        if (this.ㅤࣼࣨࣽ) {
            this.ㅤࣼࣨࣽ = false;
            this.ㅤࣰࣥࣳ();
        }

        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var7, var6 + var9, var7 + var8, var5.panelFill());
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6 + var9 - 1, var7, var6 + var9, var7 + var8, var5.panelOutline());
        int var25 = var2 >= var6 && var2 < var6 + var9 && var3 >= var7 && var3 < var7 + var10;
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var7 + var10, var6 + var9 - 1, var7 + var10 + 1, var5.separator());
        var1.flush();
        ㅤࣩࣹࣾ.ㅤࣦࣵࣥ(var1, this.ㅤࣲࣦࣵ ? ㅤࣩࣹࣾ.ㅤ࣯ࣴ࣪ : ㅤࣩࣹࣾ.ㅤࣦࣨࣻ, this.ㅤࣹࣦ࣪(), var7 + (var10 - 16) / 2);
        QuestIconRenderer.ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣦࣨࣻ().ㅤࣩࣴࣻ(), var6 + 2, var7 + (var10 - 16) / 2, 16.0F, this.ㅤࣶࣵࣤ.ㅤࣥࣼࣷ());
        var1.drawString(UIText.font(), this.ㅤࣲࣹ࣬, var6 + 22, UIText.centerY(var7, var10), var25 ? var5.text() : var5.textSecondary(), false);
        var1.flush();
        var7 = this.ㅤࣥࣼࣷ();
        var25 = this.ㅤࣹࣳࣷ();
        UIClip.push(var1, var6, var7, var9 - 1, var25);
        QuestChapter var12 = this.ㅤࣶࣵࣤ.ㅤ࣮ࣽࣨ();
        long var16 = this.ㅤࣶࣵࣤ.ㅤࣥࣼࣷ();
        int var13 = (var10 - 8) / 2;
        int var14 = Math.max(0, this.ㅤ࣮ࣩࣳ / var10);

        for (int var15 = Math.min(this.ㅤࣳࣥࣸ.size() - 1, (this.ㅤ࣮ࣩࣳ + var25) / var10); var14 <= var15; var14++) {
            ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var18 = (ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var14);
            int var19 = var7 + var14 * var10 - this.ㅤ࣮ࣩࣳ;
            boolean var20 = var2 >= var6 && var2 < var6 + var9 - 1 && var3 >= var19 && var3 < var19 + var10 && var3 >= var7 && var3 < var7 + var25;
            if (var18.ㅤࣦࣵࣥ == 0) {
                if (var20) {
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var19, var6 + var9 - 2, var19 + var10, var5.hoverFill());
                }

                ㅤࣶࣤ࣫.ㅤࣩࣸࣻ var21 = var18.ㅤࣲࣦࣻ ? ㅤࣶࣤ࣫.ㅤࣹࣳࣷ : ㅤࣶࣤ࣫.ㅤࣲ࣯ࣣ;
                int var22 = var20 ? var5.text() : var5.chapterGroupText();
                ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var21, var6 + 6, var19 + (var10 - var21.ㅤࣺ࣬ࣾ()) / 2, 1, var22);
                if (var18.ㅤࣰࣥࣳ && var18.ㅤࣲࣦࣻ) {
                    ㅤࣦࣵࣥ(var1, var4, var11, var19 + var13);
                }

                var1.flush();
                var1.drawString(UIText.font(), var18.ㅤ࣯ࣴ࣪, var6 + 22, UIText.centerY(var19, var10), var22, false);
            } else {
                QuestChapter var27 = var18.ㅤ࣮࣭ࣺ;
                int var28 = var6 + var18.ㅤࣦࣨࣻ;
                if (var27 == var12) {
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var5, var6, var19, var9 - 2, var10);
                } else if (var20 && !var18.ㅤ࣭ࣩࣶ) {
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var6, var19, var6 + var9 - 2, var19 + var10, var5.hoverFill());
                }

                if (var18.ㅤࣰࣥࣳ) {
                    ㅤࣦࣵࣥ(var1, var4, var11, var19 + var13);
                }

                var1.flush();
                int var23 = var19 + (var10 - 16) / 2;
                if (var18.ㅤ࣭ࣩࣶ) {
                    QuestIconRenderer.ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣦࣨࣻ().ㅤࣩࣴࣻ(), var28 + 2, var23, 16.0F, var16, var4.ㅤࣦࣻࣾ());
                } else if (var27 != null) {
                    QuestIconRenderer.ㅤࣦࣵࣥ(var1, var27.ㅤࣩࣴࣻ(), var28 + 2, var23, 16.0F, var16);
                }

                var23 = ㅤࣦࣵࣥ(var5, var18.ㅤ࣭ࣤࣳ);
                if (!var18.ㅤ࣭ࣩࣶ && !var20 && var27 != var12) {
                    var23 = QuestBookStyle.ㅤࣦࣵࣥ(var23, var4.ㅤ࣭ࣾࣷ());
                }

                var1.drawString(UIText.font(), var18.ㅤ࣯ࣴ࣪, var28 + 22, UIText.centerY(var19, var10), var23, false);
            }
        }

        var1.flush();
        UIClip.pop(var1);
        ㅤࣦࣵࣥ(var1, var5, var6 + var9 - 1 - 2, var7, var25, this.ㅤ࣮ࣩࣳ, this.ㅤࣲ࣯ࣣ(), this.ㅤࣳࣥࣸ.size() * var10);
        var1.flush();
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle.ㅤࣩࣸࣻ var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var6 > 0 && var4 > 0 && var7 > 0) {
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2, var3, var2 + 2, var3 + var4, var1.scrollbarTrack());
            var7 = Math.max(6, (int)((long)var4 * var4 / var7));
            var3 += (int)((long)(var4 - var7) * var5 / var6);
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, var2, var3, var2 + 2, var3 + var7, var1.scrollbarThumb());
        }
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, QuestBookStyle var1, int var2, int var3) {
        ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var0, ㅤࣶࣤ࣫.ㅤࣱࣳࣥ, var2, var3, 1, var1.ㅤࣩ࣭ࣨ(), var1.ㅤࣶࣾࣷ(), var1.ㅤࣶࣻࣧ(), var1.ㅤࣶࣾࣷ());
    }

    private void ㅤࣦࣵࣥ(int var1, int var2) {
        if (this.ㅤࣲࣦࣵ || this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ()) {
            this.ㅤ࣬ࣻࣤ = false;
            this.ㅤࣶࣻࣧ = -1L;
        } else if (!this.ㅤࣶࣵࣤ.ㅤࣲ࣮ࣤ()) {
            int var3 = this.getPositionX();
            int var4 = this.getPositionY();
            boolean var5 = var1 >= var3 && var1 < var3 + QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺࣶࣻ() && var2 >= var4 && var2 < var4 + this.getSizeHeight();
            boolean var8 = var1 >= var3 && var1 < var3 + this.ㅤࣾࣼࣼ && var2 >= var4 && var2 < var4 + this.getSizeHeight();
            if (this.ㅤ࣬ࣻࣤ) {
                if (!var8) {
                    this.ㅤ࣬ࣻࣤ = false;
                    this.ㅤࣶࣻࣧ = -1L;
                }
            } else if (!var5) {
                this.ㅤࣶࣻࣧ = -1L;
            } else {
                long var6 = this.ㅤࣶࣵࣤ.ㅤࣥࣼࣷ();
                if (this.ㅤࣶࣻࣧ < 0L) {
                    this.ㅤࣶࣻࣧ = var6;
                }

                if (var6 - this.ㅤࣶࣻࣧ >= 400L) {
                    this.ㅤ࣬ࣻࣤ = true;
                }
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInForeground(GuiGraphics var1, int var2, int var3, float var4) {
        if (this.gui != null && this.gui.getModularUIGui() != null && !this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ() && !this.ㅤࣶࣵࣤ.ㅤࣲ࣮ࣤ() && this.isMouseOverElement(var2, var3)) {
            int var5 = this.getPositionY();
            int var8 = this.ㅤࣱࣳࣥ();
            this.ㅤࣶࣶ࣫.clear();
            if (!this.ㅤ࣮࣭ࣺ()) {
                if (var3 < var5 + var8) {
                    this.ㅤࣶࣶ࣫.add(QuestScreenLang.ㅤ࣮ࣦࣦ.ㅤ࣮࣭ࣺ());
                } else {
                    ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var6;
                    if ((var6 = this.ㅤࣺ࣬ࣾ(var3)) != null && var6.ㅤ࣮࣭ࣺ != null) {
                        this.ㅤࣶࣶ࣫.add(var6.ㅤࣥࣼࣷ);
                        this.ㅤࣶࣶ࣫.addAll(this.ㅤࣦࣵࣥ(var6.ㅤ࣮࣭ࣺ));
                        if (var6.ㅤࣹࣳࣷ != null) {
                            this.ㅤࣶࣶ࣫.add(var6.ㅤࣹࣳࣷ);
                        }
                    }
                }
            } else if (var3 < var5 + var8) {
                if (var2 >= this.getPositionX() + this.ㅤࣾࣼࣼ - 1 - 12) {
                    this.ㅤࣶࣶ࣫.add(this.ㅤࣲࣦࣵ ? QuestScreenLang.ㅤࣲࣦࣨ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣹࣷ࣪.ㅤ࣮࣭ࣺ());
                }
            } else {
                ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var7;
                if ((var7 = this.ㅤࣦࣵࣥ((double)var3)) != null) {
                    if (var7.ㅤࣲ࣯ࣣ) {
                        this.ㅤࣶࣶ࣫.add(var7.ㅤࣱࣳࣥ);
                    }

                    if (var7.ㅤࣦࣵࣥ == 1 && var7.ㅤ࣮࣭ࣺ != null) {
                        if (var7.ㅤ࣭ࣩࣶ) {
                            this.ㅤࣶࣶ࣫.add(this.ㅤࣴ࣫ࣧ);
                        } else {
                            this.ㅤࣶࣶ࣫.addAll(this.ㅤࣦࣵࣥ(var7.ㅤ࣮࣭ࣺ));
                            if (var7.ㅤࣹࣳࣷ != null) {
                                this.ㅤࣶࣶ࣫.add(var7.ㅤࣹࣳࣷ);
                            }
                        }
                    }
                }
            }

            if (!this.ㅤࣶࣶ࣫.isEmpty()) {
                this.gui.getModularUIGui().setHoverTooltip(this.ㅤࣶࣶ࣫, ItemStack.EMPTY, null, null);
            }
        }
    }

    private List<Component> ㅤࣦࣵࣥ(QuestChapter var1) {
        Object var2;
        if ((var2 = (List)this.ㅤࣩࣨࣴ.get(var1)) == null) {
            ObjectList var5;
            if ((var5 = var1.ㅤࣱࣳࣥ()).isEmpty()) {
                var2 = ObjectLists.emptyList();
            } else {
                ObjectArrayList var3 = new ObjectArrayList(var5.size());

                for (int var4 = 0; var4 < var5.size(); var4++) {
                    var3.add(((Component)var5.get(var4)).copy().withStyle(ChatFormatting.GRAY));
                }

                var2 = var3;
            }

            this.ㅤࣩࣨࣴ.put(var1, var2);
        }

        return (List<Component>)var2;
    }

    @Nullable
    private ㅤࣹࣷࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1) {
        int var3 = this.ㅤࣥࣼࣷ();
        if (!(var1 < var3) && !(var1 >= var3 + this.ㅤࣹࣳࣷ())) {
            int var4;
            return (var4 = (int)((var1 - var3 + this.ㅤ࣮ࣩࣳ) / this.ㅤࣱࣳࣥ())) >= 0 && var4 < this.ㅤࣳࣥࣸ.size() ? (ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣳࣥࣸ.get(var4) : null;
        } else {
            return null;
        }
    }

    @Nullable
    private ㅤࣹࣷࣻ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(double var1) {
        int var3 = this.ㅤࣥࣼࣷ();
        if (!(var1 < var3) && !(var1 >= var3 + this.ㅤࣹࣳࣷ())) {
            double var4 = var1 - var3 + this.ㅤࣥࣨࣻ;
            int var6 = this.ㅤࣱࣳࣥ();

            for (int var2 = 0; var2 < this.ㅤࣺ࣪ࣼ.size(); var2++) {
                var3 = this.ㅤࣶࣹࣳ.getInt(var2);
                if (var4 >= var3 && var4 < var3 + var6) {
                    return (ㅤࣹࣷࣻ.ㅤࣩࣸࣻ)this.ㅤࣺ࣪ࣼ.get(var2);
                }
            }

            return null;
        } else {
            return null;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (this.isVisible() && this.isMouseOverElement(var1, var3)) {
            int var6 = this.getPositionX();
            var6 = this.getPositionY();
            if (!this.ㅤ࣮࣭ࣺ()) {
                if (this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ() || var5 != 0) {
                    return true;
                }

                if (var3 < var6 + this.ㅤࣱࣳࣥ()) {
                    this.ㅤ࣬ࣻࣤ = true;
                    playButtonClickSound();
                    return true;
                }

                ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var9;
                if ((var9 = this.ㅤࣺ࣬ࣾ(var3)) != null && var9.ㅤ࣮࣭ࣺ != null) {
                    playButtonClickSound();
                    this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(var9.ㅤ࣮࣭ࣺ, null);
                }

                return true;
            } else if (var3 < var6 + this.ㅤࣱࣳࣥ()) {
                if (var5 == 0 && var1 >= this.ㅤࣹࣦ࣪() - 1) {
                    this.ㅤࣲࣦࣵ = !this.ㅤࣲࣦࣵ;
                    this.ㅤ࣬ࣻࣤ = !this.ㅤࣲࣦࣵ;
                    this.ㅤࣶࣻࣧ = -1L;
                    UIPreferences.put("gtocore.questbook.chapter_panel.pinned", Boolean.toString(this.ㅤࣲࣦࣵ));
                    playButtonClickSound();
                }

                return true;
            } else {
                ㅤࣹࣷࣻ.ㅤࣩࣸࣻ var7;
                if ((var7 = this.ㅤࣦࣵࣥ(var3)) != null && var5 == 0) {
                    if (var7.ㅤࣦࣵࣥ == 0 && var7.ㅤࣺ࣬ࣾ != null) {
                        String var8 = var7.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ();
                        if (!this.ㅤࣶࣾࣷ.remove(var8)) {
                            this.ㅤࣶࣾࣷ.add(var8);
                        }

                        UIPreferences.put("gtocore.questbook.chapter_panel.collapsed", String.join(",", this.ㅤࣶࣾࣷ));
                        playButtonClickSound();
                        this.ㅤࣦࣵࣥ(this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ());
                    } else if (var7.ㅤ࣮࣭ࣺ != null && !var7.ㅤ࣭ࣩࣶ) {
                        playButtonClickSound();
                        this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(var7.ㅤ࣮࣭ࣺ, null);
                    }

                    return true;
                } else {
                    return true;
                }
            }
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseWheelMove(double var1, double var3, double var5) {
        if (this.isVisible() && this.isMouseOverElement(var1, var3)) {
            if (var5 != 0.0 && !this.ㅤࣶࣵࣤ.ㅤ࣫ࣼࣴ()) {
                int var7 = (int)Math.signum(var5) * this.ㅤࣱࣳࣥ();
                if (this.ㅤ࣮࣭ࣺ()) {
                    this.ㅤ࣮ࣩࣳ -= var7;
                } else {
                    this.ㅤࣥࣨࣻ -= var7;
                }

                this.ㅤ࣭ࣤࣳ();
            }

            return true;
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
        return false;
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ {
        byte ㅤࣦࣵࣥ;
        @Nullable
        QuestGroup ㅤࣺ࣬ࣾ;
        @Nullable
        QuestChapter ㅤ࣮࣭ࣺ;
        int ㅤࣦࣨࣻ;
        FormattedCharSequence ㅤ࣯ࣴ࣪ = FormattedCharSequence.EMPTY;
        Component ㅤࣱࣳࣥ = Component.empty();
        Component ㅤࣥࣼࣷ = Component.empty();
        @Nullable
        Component ㅤࣹࣳࣷ;
        boolean ㅤࣲ࣯ࣣ;
        boolean ㅤࣲࣦࣻ;
        byte ㅤ࣭ࣤࣳ;
        boolean ㅤࣰࣥࣳ;
        boolean ㅤ࣭ࣩࣶ;
    }
}
