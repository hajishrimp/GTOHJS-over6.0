package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣱࣨࣸ extends ㅤࣱࣾ࣪ {
    private static final int ㅤ࣭ࣩࣶ = 18;
    private static final int ㅤࣹࣦ࣪ = 10;
    private static final int ㅤࣲࣶࣥ = 12;
    private static final int ㅤࣩࣴࣻ = 6;
    private static final int ㅤ࣮ࣽࣨ = 26;
    private static final int ㅤࣹ࣪ࣵ = 100;
    private static final int ㅤ࣫ࣼࣴ = 260;
    private final Quest ㅤࣱࣾࣧ;
    private final ObjectArrayList<ㅤࣱࣨࣸ.ㅤࣩࣸࣻ> ㅤࣰࣶࣷ = new ObjectArrayList();
    @Nullable
    private final FormattedCharSequence ㅤࣩ࣭ࣨ;
    @Nullable
    private final FormattedCharSequence ㅤ࣬ࣾࣨ;
    private final int ㅤࣲ࣮ࣤ;
    private final int ㅤࣶࣵࣤ;

    public ㅤࣱࣨࣸ(ㅤࣰࣲ࣫ var1, Quest var2, boolean var3, int var4, int var5) {
        super(var1, (var3 ? QuestDetailLang.ㅤ࣭ࣤࣳ : QuestDetailLang.ㅤࣰࣥࣳ).ㅤ࣮࣭ࣺ());
        this.ㅤࣱࣾࣧ = var2;
        Font var10 = UIText.font();
        int var6 = 0;
        int var7 = 0;
        if (var3) {
            ObjectList var8 = var2.ㅤࣶࣾࣷ();

            for (int var9 = 0; var9 < var8.size(); var9++) {
                if (!this.ㅤࣦࣵࣥ((QuestObject)var8.get(var9))) {
                    var7++;
                }
            }
        } else {
            ObjectList var16 = var2.ㅤ࣬ࣻࣤ();

            for (int var18 = 0; var18 < var16.size(); var18++) {
                if (!this.ㅤࣦࣵࣥ((QuestObject)var16.get(var18))) {
                    var7++;
                }
            }
        }

        int var17 = var3 ? ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2) : 0;
        this.ㅤࣩ࣭ࣨ = var17 > 0 ? QuestDetailLang.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(var17).withStyle(ChatFormatting.GOLD).getVisualOrderText() : null;
        this.ㅤ࣬ࣾࣨ = var7 > 0 ? QuestDetailLang.ㅤ࣬ࣾࣨ.ㅤࣦࣵࣥ(var7).withStyle(ChatFormatting.DARK_GRAY).getVisualOrderText() : null;
        int var19 = 0;
        if (this.ㅤࣩ࣭ࣨ != null) {
            var19 = Math.max(var19, var10.width(this.ㅤࣩ࣭ࣨ));
        }

        if (this.ㅤ࣬ࣾࣨ != null) {
            var19 = Math.max(var19, var10.width(this.ㅤ࣬ࣾࣨ));
        }

        for (int var12 = 0; var12 < this.ㅤࣰࣶࣷ.size(); var12++) {
            var6 = Math.max(var6, 26 + var10.width(((ㅤࣱࣨࣸ.ㅤࣩࣸࣻ)this.ㅤࣰࣶࣷ.get(var12)).ㅤ࣮࣭ࣺ));
        }

        this.ㅤࣲ࣮ࣤ = this.ㅤࣩ࣭ࣨ == null ? 0 : 12;
        int var13 = this.ㅤࣰࣶࣷ.size() * 18;
        this.ㅤࣶࣵࣤ = this.ㅤࣲ࣮ࣤ + var13 + (var13 > 0 ? 4 : 0);
        int var11 = this.ㅤ࣬ࣾࣨ == null ? this.ㅤࣲ࣮ࣤ + var13 : this.ㅤࣶࣵࣤ + 8;
        boolean var14 = this.ㅤࣰࣶࣷ.size() > 10;
        int var15 = Math.max(100, Math.max(var19 + 12, var6 + 4 + 2 + (var14 ? 3 : 0)));
        this.ㅤࣺ࣬ࣾ(var4, var5, var15, this.ㅤࣺ࣬ࣾ(var11 - (this.ㅤࣰࣶࣷ.size() - Math.min(this.ㅤࣰࣶࣷ.size(), 10)) * 18));
        this.ㅤࣰࣥࣳ = Math.max(0, var11 - this.ㅤࣰࣥࣳ());
    }

    private boolean ㅤࣦࣵࣥ(QuestObject var1) {
        ㅤࣱࣤࣸ var2 = this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ();
        Quest var3;
        MutableComponent var4;
        QuestIcon var8;
        if (var1 instanceof Quest) {
            Quest var5;
            var3 = var5 = (Quest)var1;
            var4 = ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var5);
            var8 = var5.ㅤࣩࣴࣻ();
        } else {
            if (!(var1 instanceof Task)) {
                if (var1 instanceof QuestChapter var6) {
                    if (!ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, var6)) {
                        return false;
                    }

                    var4 = ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var6);
                    var8 = var6.ㅤࣩࣴࣻ();
                    this.ㅤࣰࣶࣷ.add(new ㅤࣱࣨࣸ.ㅤࣩࣸࣻ(var1, var8, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var4, 260)));
                    return true;
                }

                return false;
            }

            Task var9;
            var4 = ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var3 = (var9 = (Task)var1).ㅤ࣬ࣻࣤ()).append(Component.literal(" / ").withStyle(ChatFormatting.DARK_GRAY)).append(var9.ㅤࣲࣦࣻ());
            var8 = var9.ㅤࣩࣴࣻ().ㅤࣦࣨࣻ() ? var3.ㅤࣩࣴࣻ() : var9.ㅤࣩࣴࣻ();
        }

        if (!ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var2, var3)) {
            return false;
        }

        if (var3.chapter() != this.ㅤࣱࣾࣧ.chapter()) {
            var4.append(Component.literal(" ")).append(QuestDetailLang.ㅤࣲ࣮ࣤ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var3.chapter())).withStyle(ChatFormatting.DARK_GRAY));
        }

        this.ㅤࣰࣶࣷ.add(new ㅤࣱࣨࣸ.ㅤࣩࣸࣻ(var1, var8, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var4, 260)));
        return true;
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var13 = UIText.font();
        long var8 = this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ();
        if (this.ㅤࣩ࣭ࣨ != null) {
            var1.drawString(var13, this.ㅤࣩ࣭ࣨ, var4 + 2 + 4, var5, var3.ㅤࣦࣨࣻ(), false);
        }

        int var7 = this.ㅤ࣭ࣩࣶ() - 2;

        for (int var10 = 0; var10 < this.ㅤࣰࣶࣷ.size(); var10++) {
            ㅤࣱࣨࣸ.ㅤࣩࣸࣻ var11 = (ㅤࣱࣨࣸ.ㅤࣩࣸࣻ)this.ㅤࣰࣶࣷ.get(var10);
            int var12 = var5 + this.ㅤࣲ࣮ࣤ + var10 * 18;
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var4 + 2, var12, var7, 18, false, var10 == var6);
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, var11.ㅤࣺ࣬ࣾ, var4 + 6, var12 + 1, 16.0F, var8);
            var1.drawString(var13, var11.ㅤ࣮࣭ࣺ, var4 + 26, UIText.centerY(var12, 18), var3.ㅤࣦࣨࣻ(), false);
        }

        if (this.ㅤ࣬ࣾࣨ != null) {
            var1.drawString(var13, this.ㅤ࣬ࣾࣨ, var4 + 2 + 4, var5 + this.ㅤࣶࣵࣤ, var3.ㅤ࣯ࣴ࣪(), false);
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        var1 = (var2 - this.ㅤࣲ࣮ࣤ) / 18;
        return var2 >= this.ㅤࣲ࣮ࣤ && var1 < this.ㅤࣰࣶࣷ.size() ? var1 : -1;
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
            ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ, ((ㅤࣱࣨࣸ.ㅤࣩࣸࣻ)this.ㅤࣰࣶࣷ.get(var1)).ㅤࣦࣵࣥ);
        }
    }

    static void ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, QuestObject var1) {
        if (var1 instanceof Quest var4) {
            var0.ㅤࣦࣵࣥ(var4);
        } else if (var1 instanceof Task var3) {
            var0.ㅤࣦࣵࣥ(var3.ㅤ࣬ࣻࣤ());
        } else {
            if (var1 instanceof QuestChapter var2) {
                var0.ㅤࣦࣵࣥ(var2, null);
            }
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        Quest var3;
        QuestObject var4;
        Task var6;
        if ((
                var3 = (var4 = ((ㅤࣱࣨࣸ.ㅤࣩࣸࣻ)this.ㅤࣰࣶࣷ.get(var1)).ㅤࣦࣵࣥ) instanceof Quest
                    ? (var3 = (Quest)var4)
                    : (var4 instanceof Task ? (var6 = (Task)var4).ㅤ࣬ࣻࣤ() : null)
            )
            != null) {
            ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(), this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ(), var3, this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ(), this.ㅤࣱࣾࣧ.chapter(), false);
        } else if (var4 instanceof QuestChapter) {
            QuestChapter var8;
            ObjectList var9 = (var8 = (QuestChapter)var4).ㅤࣱࣳࣥ();

            for (int var5 = 0; var5 < var9.size(); var5++) {
                ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, (Component)var9.get(var5));
            }
        }

        return ItemStack.EMPTY;
    }

    static final class ㅤࣩࣸࣻ {
        final QuestObject ㅤࣦࣵࣥ;
        final QuestIcon ㅤࣺ࣬ࣾ;
        final FormattedCharSequence ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(QuestObject var1, QuestIcon var2, FormattedCharSequence var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }
    }
}
