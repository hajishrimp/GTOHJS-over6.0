package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.common.quest.hot.QuestEditQueue;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestHot.Result;
import com.gtocore.common.quest.hot.QuestHot.TableRow;
import com.gtocore.common.quest.hot.QuestHot.TableView;
import com.gtocore.common.quest.hot.QuestKinds.Input;
import com.gtocore.common.quest.hot.QuestKinds.RewardKind;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣲ࣪ࣴ extends ㅤࣱࣾ࣪ implements ㅤࣲ࣫ࣷ {
    private static final int ㅤ࣭ࣩࣶ = 14;
    private static final int ㅤࣹࣦ࣪ = 20;
    private static final int ㅤࣲࣶࣥ = 46;
    private static final int ㅤࣩࣴࣻ = 60;
    private static final int ㅤ࣮ࣽࣨ = 380;
    private static final long ㅤࣹ࣪ࣵ = 5000L;
    private static final byte ㅤ࣫ࣼࣴ = 1;
    private static final byte ㅤࣱࣾࣧ = 2;
    private static final byte ㅤࣰࣶࣷ = 3;
    private static final byte ㅤࣩ࣭ࣨ = 4;
    private static final byte ㅤ࣬ࣾࣨ = 5;
    private static final byte ㅤࣲ࣮ࣤ = 6;
    private static final byte ㅤࣶࣵࣤ = 7;
    private final UIElement ㅤࣲࣦࣵ;
    private final String ㅤࣶࣾࣷ;
    private final Consumer<Result> ㅤ࣬ࣻࣤ;
    private final ObjectArrayList<ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ> ㅤࣶࣻࣧ = new ObjectArrayList();
    private final ObjectArrayList<RewardKind> ㅤࣳࣥࣸ = new ObjectArrayList();
    @Nullable
    private TableView ㅤࣺ࣪ࣼ;
    private int ㅤࣶࣹࣳ = -1;
    private boolean ㅤ࣯࣫ࣼ;
    @Nullable
    private EditBox ㅤࣣࣻ࣬;
    private byte ㅤࣩࣨࣴ;
    private int ㅤ࣮࣮ࣷ;
    private Component ㅤࣲࣹ࣬ = Component.empty();
    private boolean ㅤࣾࣼࣼ;
    private long ㅤ࣮ࣩࣳ;

    ㅤࣲ࣪ࣴ(ㅤࣰࣲ࣫ var1, UIElement var2, String var3, Consumer<Result> var4) {
        super(var1, QuestScreenLang.ㅤ࣯ࣾࣽ.ㅤࣦࣵࣥ(var3));
        this.ㅤࣲࣦࣵ = var2;
        this.ㅤࣶࣾࣷ = var3;
        this.ㅤ࣬ࣻࣤ = var4;
        RewardKind[] var6;
        int var7 = (var6 = RewardKind.values()).length;

        for (int var8 = 0; var8 < var7; var8++) {
            RewardKind var5;
            if ((var5 = var6[var8]).input() != Input.TABLE) {
                this.ㅤࣳࣥࣸ.add(var5);
            }
        }

        this.ㅤࣺ࣬ࣾ(0, 0, Math.min(var1.ㅤ࣯ࣴ࣪() - 20, 380), Math.min(var1.ㅤࣱࣳࣥ() - 16, 320));
        this.ㅤࣦࣨࣻ((var1.ㅤ࣯ࣴ࣪() - this.ㅤࣲ࣯ࣣ) / 2, (var1.ㅤࣱࣳࣥ() - this.ㅤࣲࣦࣻ) / 2);
        this.ㅤࣲࣶࣥ();
    }

    @Nullable
    @Override
    public UIElement ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        this.ㅤࣶࣹࣳ = -1;
        UIElement var1 = this.ㅤࣲࣦࣵ;
        ㅤࣲ࣫ࣷ var2;
        return !(this.ㅤࣲࣦࣵ instanceof ㅤࣲ࣫ࣷ) || (var2 = (ㅤࣲ࣫ࣷ)var1).ㅤࣺ࣬ࣾ();
    }

    @Override
    public void d_() {
        this.ㅤࣩࣴࣻ();
    }

    private void ㅤࣲࣶࣥ() {
        this.ㅤࣶࣹࣳ = QuestEditQueue.version();
        this.ㅤࣺ࣪ࣼ = QuestHot.table(this.ㅤࣶࣾࣷ);
        boolean var1;
        if ((var1 = this.ㅤࣺ࣪ࣼ == null || this.ㅤࣺ࣪ࣼ.pending()) && !this.ㅤ࣯࣫ࣼ) {
            QuestHot.flushNow();
        }

        this.ㅤ࣯࣫ࣼ = var1;
        if (this.ㅤࣺ࣪ࣼ != null) {
            this.ㅤࣦࣵࣥ(QuestScreenLang.ㅤ࣯ࣾࣽ.ㅤࣦࣵࣥ(this.ㅤࣺ࣪ࣼ.title()));
        }
    }

    private void ㅤࣦࣵࣥ(Result var1) {
        this.ㅤ࣬ࣻࣤ.accept(var1);
        if (!var1.message().isEmpty()) {
            this.ㅤࣲࣹ࣬ = Component.literal(var1.message());
            this.ㅤࣾࣼࣼ = !var1.ok();
            this.ㅤ࣮ࣩࣳ = System.currentTimeMillis() + 5000L;
        }

        this.ㅤࣶࣹࣳ = -1;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 16;
    }

    @Override
    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        int var7 = var5 + this.ㅤࣲࣦࣻ - 6 - 14;
        boolean var8;
        Component var9 = (var8 = System.currentTimeMillis() < this.ㅤ࣮ࣩࣳ) ? this.ㅤࣲࣹ࣬ : QuestScreenLang.ㅤࣰࣺࣾ.ㅤ࣮࣭ࣺ();
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4 + 2 + 4, var4 + this.ㅤࣲ࣯ࣣ - 2 - 4, var7 - 1);
        var1.drawString(
            UIText.font(),
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var9, this.ㅤࣲ࣯ࣣ - 12),
            var4 + 2 + 4,
            UIText.centerY(var7 + 1, 14),
            !var8 ? var3.ㅤ࣯ࣴ࣪() : (this.ㅤࣾࣼࣼ ? var3.ㅤ࣯࣫ࣼ() : var3.ㅤࣦࣨࣻ()),
            false
        );
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        if (this.ㅤࣶࣹࣳ != QuestEditQueue.version()) {
            this.ㅤࣲࣶࣥ();
        }

        this.ㅤࣶࣻࣧ.clear();
        Font var17 = UIText.font();
        int var7 = var4 + 2 + 4;
        int var8 = this.ㅤ࣭ࣩࣶ() - 2 - 8;
        int var9 = var5;
        TableView var10 = this.ㅤࣺ࣪ࣼ;
        if (this.ㅤࣺ࣪ࣼ == null) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣩࣧ࣫.ㅤ࣮࣭ࣺ(), var7, var9 + 4, var8);
            this.ㅤࣰࣥࣳ = 0;
        } else {
            boolean var11 = !var10.pending();
            var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣹࣸࣸ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
            int var12 = Math.max(var17.width(QuestScreenLang.ㅤࣶࣳࣧ.ㅤ࣮࣭ࣺ()), var17.width(QuestScreenLang.ㅤࣣࣾࣧ.ㅤ࣮࣭ࣺ())) + 6;
            var1.drawString(var17, QuestScreenLang.ㅤࣶࣳࣧ.ㅤ࣮࣭ࣺ(), var7, UIText.centerY(var9, 14), var3.ㅤ࣯ࣴ࣪(), false);
            this.ㅤࣦࣵࣥ(
                var1, var3, Component.literal(var10.titleText()), false, (byte)1, 0, var10.titleEditable(), var4, var5, var7 + var12, var9, var8 - var12, var6
            );
            var9 += 18;
            var1.drawString(var17, QuestScreenLang.ㅤࣣࣾࣧ.ㅤ࣮࣭ࣺ(), var7, UIText.centerY(var9, 14), var3.ㅤ࣯ࣴ࣪(), false);
            this.ㅤࣦࣵࣥ(var1, var3, Component.literal(Long.toString(var10.lootSize())), true, (byte)2, 0, true, var4, var5, var7 + var12, var9, 46, var6);
            var12 = var7 + var12 + 46 + 12;
            var1.drawString(var17, QuestScreenLang.ㅤࣲ࣭ࣹ.ㅤ࣮࣭ࣺ(), var12, UIText.centerY(var9, 14), var3.ㅤ࣯ࣴ࣪(), false);
            this.ㅤࣦࣵࣥ(
                var1,
                var3,
                Component.literal(Long.toString(var10.emptyWeight())),
                true,
                (byte)3,
                0,
                true,
                var4,
                var5,
                var12 + var17.width(QuestScreenLang.ㅤࣲ࣭ࣹ.ㅤ࣮࣭ࣺ()) + 6,
                var9,
                46,
                var6
            );
            var9 += 18;
            var9 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣶࣴࣨ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
            if (!var11) {
                var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤࣩࣧ࣫.ㅤ࣮࣭ࣺ(), var7, var9, var8);
            }

            if (var10.rows().isEmpty()) {
                var9 = ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, QuestScreenLang.ㅤ࣯ࣹࣧ.ㅤ࣮࣭ࣺ(), var7, var9, var8);
            }

            long var15 = this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ();

            for (TableRow var26 : var10.rows()) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var7, var9 + 1, 18, 18);
                if (var26.live() != null) {
                    QuestIconRenderer.ㅤࣦࣵࣥ(var1, var26.live().ㅤ࣬ࣾࣨ(), var7 + 1, var9 + 2, 16.0F, var15);
                }

                int var13 = var7 + var8 - 12;
                int var14 = this.ㅤࣶࣻࣧ.size();
                this.ㅤࣶࣻࣧ.add(new ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ(var13 - var4, var9 + 4 - var5, 12, 12, (byte)(var11 ? 6 : 0), var26.index()));
                ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var13 + 2, var9 + 7, var14 == var6 && var11 ? var3.ㅤ࣯࣫ࣼ() : var3.ㅤ࣯ࣴ࣪());
                var13 -= 64;
                this.ㅤࣦࣵࣥ(var1, var3, QuestScreenLang.ㅤࣲ࣫ࣵ.ㅤࣦࣵࣥ(var26.weight()), true, (byte)5, var26.index(), var11, var4, var5, var13, var9 + 3, 60, var6);
                if (var26.counted()) {
                    var13 -= 50;
                    this.ㅤࣦࣵࣥ(
                        var1, var3, Component.literal("\u00d7" + var26.count()), true, (byte)4, var26.index(), var11, var4, var5, var13, var9 + 3, 46, var6
                    );
                }

                var1.drawString(var17, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var26.name(), Math.max(10, var13 - (var7 + 22) - 4)), var7 + 22, UIText.centerY(var9, 20), var3.ㅤࣦࣨࣻ(), false);
                var9 += 21;
            }

            int var24 = var17.width(QuestScreenLang.ㅤ࣯ࣷ࣪.ㅤ࣮࣭ࣺ()) + 10;
            var12 = this.ㅤࣶࣻࣧ.size();
            this.ㅤࣶࣻࣧ.add(new ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ(var7 - var4, var9 + 1 - var5, var24, 14, (byte)(var11 ? 7 : 0), 0));
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var7, var9 + 1, var24, 14, var11, var11 && var12 == var6);
            var1.drawString(var17, QuestScreenLang.ㅤ࣯ࣷ࣪.ㅤ࣮࣭ࣺ(), var7 + 5, UIText.centerY(var9 + 1, 14), ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var11), false);
            var9 += 20;
            this.ㅤࣰࣥࣳ = Math.max(0, var9 - var5 - this.ㅤࣰࣥࣳ());
            if (this.ㅤ࣭ࣤࣳ > this.ㅤࣰࣥࣳ) {
                this.ㅤ࣭ࣤࣳ = this.ㅤࣰࣥࣳ;
            }
        }
    }

    private void ㅤࣦࣵࣥ(
        GuiGraphics var1,
        ㅤࣰ࣭ࣼ var2,
        Component var3,
        boolean var4,
        byte var5,
        int var6,
        boolean var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int var13
    ) {
        Font var14 = UIText.font();
        int var15 = this.ㅤࣶࣻࣧ.size();
        this.ㅤࣶࣻࣧ.add(new ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ(var10 - var8, var11 - var9, var12, 14, var7 ? var5 : 0, var6));
        boolean var17 = this.ㅤࣣࣻ࣬ != null && this.ㅤࣩࣨࣴ == var5 && this.ㅤ࣮࣮ࣷ == var6;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var10 + 1, var11 + 1, var12 - 2, 12, var17);
        if (var17) {
            this.ㅤࣣࣻ࣬.setX(var10 + 3);
            this.ㅤࣣࣻ࣬.setY(UIText.centerY(var11, 14));
            this.ㅤࣣࣻ࣬.setWidth(var12 - 6);
            this.ㅤࣣࣻ࣬.setTextColor(var2.ㅤࣦࣨࣻ());
            this.ㅤࣣࣻ࣬.render(var1, 0, 0, 0.0F);
        } else {
            FormattedCharSequence var16 = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var3, var12 - 6);
            var1.drawString(
                var14, var16, var4 ? var10 + var12 - 3 - var14.width(var16) : var10 + 3, UIText.centerY(var11, 14), var7 ? var2.ㅤࣦࣨࣻ() : var2.ㅤࣱࣳࣥ(), false
            );
            if (var15 == var13 && var7) {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var10 + 1, var11 + 1, var12 - 2, 12);
            }
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        for (int var3 = 0; var3 < this.ㅤࣶࣻࣧ.size(); var3++) {
            ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ var4 = (ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ)this.ㅤࣶࣻࣧ.get(var3);
            if (ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var4.x, var4.y, var4.w, var4.h)) {
                return var3;
            }
        }

        return -1;
    }

    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (this.ㅤࣣࣻ࣬ != null && this.isMouseOverElement(var1, var3)) {
            this.ㅤࣩࣴࣻ();
        }

        return super.mouseClicked(var1, var3, var5);
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ var5 = (ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ)this.ㅤࣶࣻࣧ.get(var1);
        TableView var6 = this.ㅤࣺ࣪ࣼ;
        if (var5.action != 0 && var2 == 0 && var6 != null) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            switch (var5.action) {
                case 1:
                    this.ㅤࣦࣵࣥ(var5, var6.titleText(), false);
                    return;
                case 2:
                    this.ㅤࣦࣵࣥ(var5, Long.toString(var6.lootSize()), true);
                    return;
                case 3:
                    this.ㅤࣦࣵࣥ(var5, Long.toString(var6.emptyWeight()), true);
                    return;
                case 4:
                    this.ㅤࣦࣵࣥ(var5, Long.toString(((TableRow)var6.rows().get(var5.arg)).count()), true);
                    return;
                case 5:
                    this.ㅤࣦࣵࣥ(var5, Long.toString(((TableRow)var6.rows().get(var5.arg)).weight()), true);
                    return;
                case 6:
                    this.ㅤࣦࣵࣥ(QuestHot.removeTableEntry(this.ㅤࣶࣾࣷ, var5.arg));
                    return;
                case 7:
                    ㅤࣽࣻࣴ.ㅤࣦࣵࣥ(
                        this.ㅤࣹࣳࣷ, this, QuestScreenLang.ㅤ࣯࣯࣬.ㅤ࣮࣭ࣺ(), this.ㅤࣳࣥࣸ, (var1x, var2x) -> QuestHot.addTableEntry(this.ㅤࣶࣾࣷ, var1x, var2x), this::ㅤࣦࣵࣥ
                    );
            }
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ var1, String var2, boolean var3) {
        EditBox var4;
        (var4 = new EditBox(UIText.font(), 0, 0, 40, 9, Component.empty())).setBordered(false);
        var4.setMaxLength(var3 ? 9 : 64);
        if (var3) {
            var4.setFilter(var0 -> var0.chars().allMatch(Character::isDigit));
        }

        var4.setValue(var2);
        var4.setFocused(true);
        var4.setCanLoseFocus(false);
        var4.moveCursorToEnd();
        var4.setHighlightPos(0);
        this.ㅤࣣࣻ࣬ = var4;
        this.ㅤࣩࣨࣴ = var1.action;
        this.ㅤ࣮࣮ࣷ = var1.arg;
    }

    private void ㅤࣩࣴࣻ() {
        EditBox var1 = this.ㅤࣣࣻ࣬;
        this.ㅤࣣࣻ࣬ = null;
        if (var1 != null && !var1.getValue().isBlank()) {
            String var2 = var1.getValue();
            switch (this.ㅤࣩࣨࣴ) {
                case 1:
                    this.ㅤࣦࣵࣥ(QuestHot.setTableTitle(this.ㅤࣶࣾࣷ, var2));
                    return;
                case 2:
                    this.ㅤࣦࣵࣥ(QuestHot.setTableNumber(this.ㅤࣶࣾࣷ, "lootSize", Long.parseLong(var2)));
                    return;
                case 3:
                    this.ㅤࣦࣵࣥ(QuestHot.setTableNumber(this.ㅤࣶࣾࣷ, "emptyWeight", Long.parseLong(var2)));
                    return;
                case 4:
                    this.ㅤࣦࣵࣥ(QuestHot.setTableCount(this.ㅤࣶࣾࣷ, this.ㅤ࣮࣮ࣷ, Long.parseLong(var2)));
                    return;
                case 5:
                    this.ㅤࣦࣵࣥ(QuestHot.setTableWeight(this.ㅤࣶࣾࣷ, this.ㅤ࣮࣮ࣷ, Long.parseLong(var2)));
            }
        }
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (this.ㅤࣣࣻ࣬ != null) {
            if (var1 == 257 || var1 == 335) {
                this.ㅤࣩࣴࣻ();
            } else if (var1 == 256) {
                this.ㅤࣣࣻ࣬ = null;
            } else {
                this.ㅤࣣࣻ࣬.keyPressed(var1, var2, var3);
            }

            return true;
        } else if (Screen.hasControlDown() && !Screen.hasAltDown() && (var1 == 90 || var1 == 89)) {
            this.ㅤࣦࣵࣥ(var1 != 89 && !Screen.hasShiftDown() ? QuestHot.undo() : QuestHot.redo());
            return true;
        } else {
            return false;
        }
    }

    public boolean charTyped(char var1, int var2) {
        if (this.ㅤࣣࣻ࣬ == null) {
            return false;
        }

        this.ㅤࣣࣻ࣬.charTyped(var1, var2);
        return true;
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        if (var1 >= 0 && var1 < this.ㅤࣶࣻࣧ.size()) {
            switch (((ㅤࣲ࣪ࣴ.ㅤࣩࣸࣻ)this.ㅤࣶࣻࣧ.get(var1)).action) {
                case 4:
                    var2.add(QuestScreenLang.ㅤ࣯࣯ࣷ.ㅤ࣮࣭ࣺ());
                    break;
                case 5:
                    var2.add(QuestScreenLang.ㅤ࣮࣬ࣤ.ㅤ࣮࣭ࣺ());
                    break;
                case 6:
                    var2.add(QuestScreenLang.ㅤࣶࣥ࣫.ㅤ࣮࣭ࣺ());
            }

            return ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }
    }

    record ㅤࣩࣸࣻ(int x, int y, int w, int h, byte action, int arg) {
        ㅤࣩࣸࣻ(int x, int y, int w, int h, byte action, int arg) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.action = action;
            this.arg = arg;
        }
    }
}
