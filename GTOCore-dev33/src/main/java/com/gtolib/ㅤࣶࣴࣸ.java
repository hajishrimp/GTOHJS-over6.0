package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.reward.ItemReward;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.reward.RewardTable;
import com.gtolib.api.quest.reward.TableReward;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣶࣴࣸ extends ㅤࣱࣾ࣪ {
    private static final int ㅤ࣭ࣩࣶ = 18;
    private static final int ㅤࣹࣦ࣪ = 8;
    private static final int ㅤࣲࣶࣥ = 12;
    private static final int ㅤࣩࣴࣻ = 16;
    private static final int ㅤ࣮ࣽࣨ = 12;
    private static final int ㅤࣹ࣪ࣵ = 6;
    private static final int ㅤ࣫ࣼࣴ = 26;
    private static final int ㅤࣱࣾࣧ = 8;
    private static final int ㅤࣰࣶࣷ = 140;
    private static final int ㅤࣩ࣭ࣨ = 220;
    private static final int ㅤ࣬ࣾࣨ = -100;
    private final TableReward ㅤࣲ࣮ࣤ;
    private final FormattedCharSequence[] ㅤࣶࣵࣤ;
    private final FormattedCharSequence[] ㅤࣲࣦࣵ;
    private final int[] ㅤࣶࣾࣷ;
    private final Object[] ㅤ࣬ࣻࣤ;
    private final FormattedCharSequence ㅤࣶࣻࣧ;
    private final FormattedCharSequence ㅤࣳࣥࣸ;
    private final int ㅤࣺ࣪ࣼ;
    private int ㅤࣶࣹࣳ = -1;

    public ㅤࣶࣴࣸ(ㅤࣰࣲ࣫ var1, TableReward var2, int var3, int var4) {
        super(var1, QuestDetailLang.ㅤࣲ࣯ࣻ.ㅤ࣮࣭ࣺ());
        this.ㅤࣲ࣮ࣤ = var2;
        ObjectList var12;
        int var13 = (var12 = var2.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ()).size();
        this.ㅤࣶࣵࣤ = new FormattedCharSequence[var13];
        this.ㅤࣲࣦࣵ = new FormattedCharSequence[var13];
        this.ㅤࣶࣾࣷ = new int[var13];
        this.ㅤ࣬ࣻࣤ = new Object[var13];
        Font var5 = UIText.font();
        Component var6 = QuestDetailLang.ㅤࣩࣷࣤ.ㅤ࣮࣭ࣺ();
        this.ㅤࣶࣻࣧ = var6.getVisualOrderText();
        Component var7 = QuestDetailLang.ㅤࣰࣨ࣪.ㅤ࣮࣭ࣺ();
        this.ㅤࣳࣥࣸ = var7.getVisualOrderText();
        this.ㅤࣺ࣪ࣼ = var5.width(var7);
        int var14 = Math.max(12 + var5.width(var6), 36 + this.ㅤࣺ࣪ࣼ);
        int var15 = 0;

        for (int var8 = 0; var8 < var13; var8++) {
            Reward var9 = ((RewardTable.ㅤ࣯ࣩࣥ)var12.get(var8)).reward();
            MutableComponent var10 = null;
            Component var17;
            if (var9 instanceof ItemReward var11 && var9.ㅤࣩ࣭ࣨ() == null && !var11.ㅤࣥࣼࣷ().isEmpty()) {
                var17 = var11.ㅤࣥࣼࣷ().getHoverName();
                if (var11.ㅤࣲ࣯ࣣ() > 0) {
                    var10 = QuestDetailLang.ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var11.ㅤࣹࣳࣷ(), var11.ㅤࣹࣳࣷ() + var11.ㅤࣲ࣯ࣣ());
                } else if (var11.ㅤࣹࣳࣷ() > 1L) {
                    var10 = QuestDetailLang.ㅤࣲࣴࣷ.ㅤࣦࣵࣥ(var11.ㅤࣹࣳࣷ());
                }
            } else {
                var17 = var9.ㅤࣰࣶࣷ();
            }

            this.ㅤࣶࣵࣤ[var8] = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var17, 220);
            int var19 = 26 + var5.width(this.ㅤࣶࣵࣤ[var8]) + 4 + 2;
            if (var10 != null) {
                this.ㅤࣲࣦࣵ[var8] = var10.getVisualOrderText();
                this.ㅤࣶࣾࣷ[var8] = var5.width(var10);
                var19 += 8 + this.ㅤࣶࣾࣷ[var8];
            }

            var15 = Math.max(var15, var19);
        }

        int var16 = var13 * 18;
        int var18 = Math.max(140, Math.max(var14, var15 + (var13 > 8 ? 3 : 0)));
        this.ㅤ࣮࣭ࣺ(var3, var4, var18, this.ㅤࣺ࣬ࣾ(Math.min(var13, 8) * 18));
        this.ㅤࣰࣥࣳ = Math.max(0, var16 - this.ㅤࣰࣥࣳ());
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 12;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 20;
    }

    private int ㅤࣲࣶࣥ() {
        return 6;
    }

    private int ㅤࣩࣴࣻ() {
        return this.ㅤࣲࣦࣻ - 6 - 16;
    }

    private int ㅤ࣮ࣽࣨ() {
        return this.ㅤࣲ࣯ࣣ - 12;
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var7 = UIText.font();
        ObjectList var8 = this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ();
        long var9 = this.ㅤࣹࣳࣷ.ㅤࣥࣼࣷ();
        int var11;
        int var12 = (var11 = var4 + this.ㅤ࣭ࣩࣶ()) - 4;
        PoseStack var13 = var1.pose();
        int var14 = this.ㅤ࣭ࣤࣳ / 18;

        for (int var15 = Math.min(var8.size(), (this.ㅤ࣭ࣤࣳ + this.ㅤࣰࣥࣳ()) / 18 + 1); var14 < var15; var14++) {
            int var16 = var5 + var14 * 18;
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var4 + 2, var16, var11 - var4 - 2, 18, var14 == this.ㅤࣶࣹࣳ, var14 == var6);
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, ((RewardTable.ㅤ࣯ࣩࣥ)var8.get(var14)).reward().ㅤ࣬ࣾࣨ(), var4 + 6, var16 + 1, 16.0F, var9);
            int var17 = UIText.centerY(var16, 18);
            var1.drawString(var7, this.ㅤࣶࣵࣤ[var14], var4 + 26, var17, var3.ㅤࣦࣨࣻ(), false);
            FormattedCharSequence var18;
            if ((var18 = this.ㅤࣲࣦࣵ[var14]) != null) {
                var1.drawString(var7, var18, var12 - this.ㅤࣶࣾࣷ[var14], var17, var3.ㅤ࣯ࣴ࣪(), false);
            }

            if (var14 == this.ㅤࣶࣹࣳ) {
                var13.pushPose();
                var13.translate(0.0F, 0.0F, 160.0F);
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var4 + 6 - 1, var16);
                var13.popPose();
            }
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var8 = UIText.font();
        var1.drawString(var8, this.ㅤࣶࣻࣧ, var4 + 2 + 4, var5 + this.ㅤࣲ࣯ࣣ() + 4, var3.ㅤ࣯ࣴ࣪(), false);
        boolean var9 = this.ㅤࣶࣹࣳ >= 0;
        var4 += this.ㅤࣲࣶࣥ();
        var5 += this.ㅤࣩࣴࣻ();
        int var7 = this.ㅤ࣮ࣽࣨ();
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var4, var5, var7, 16, var9, var6 == -100);
        var1.drawString(var8, this.ㅤࣳࣥࣸ, var4 + (var7 - this.ㅤࣺ࣪ࣼ) / 2, UIText.centerY(var5, 16), ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var9), false);
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        if (var2 < 0) {
            return -1;
        } else {
            return (var1 = var2 / 18) < this.ㅤࣶࣵࣤ.length ? var1 : -1;
        }
    }

    @Override
    protected int ㅤࣺ࣬ࣾ(int var1, int var2) {
        return ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣲࣶࣥ(), this.ㅤࣩࣴࣻ(), this.ㅤ࣮ࣽࣨ(), 16) ? -100 : -1;
    }

    private boolean ㅤࣹ࣪ࣵ() {
        ㅤࣱࣤࣸ var1;
        return !(var1 = this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ()).ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ(), this.ㅤࣲ࣮ࣤ) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var1, this.ㅤࣹࣳࣷ.ㅤࣺ࣬ࣾ(), this.ㅤࣲ࣮ࣤ);
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            if (!this.ㅤࣹ࣪ࣵ()) {
                this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
            } else if (this.ㅤࣶࣹࣳ != var1) {
                this.ㅤࣶࣹࣳ = var1;
                this.ㅤࣹࣦ࣪();
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            }
        }
    }

    @Override
    protected void ㅤ࣮࣭ࣺ(int var1, int var2) {
        if (var2 == 0 && var1 == -100 && this.ㅤࣶࣹࣳ >= 0) {
            if (this.ㅤࣹ࣪ࣵ()) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                QuestNetwork.ㅤࣦࣵࣥ(this.ㅤࣲ࣮ࣤ.ㅤࣲࣵࣴ(), this.ㅤࣶࣹࣳ);
            }

            this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        if (var1 == -100) {
            if (this.ㅤࣶࣹࣳ < 0) {
                var2.add(QuestDetailLang.ㅤࣺ࣯ࣤ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            }

            return ItemStack.EMPTY;
        } else {
            Reward var5 = ((RewardTable.ㅤ࣯ࣩࣥ)this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ().get(var1)).reward();
            ItemStack var3 = ItemStack.EMPTY;
            if (var5 instanceof ItemReward var4 && var5.ㅤࣩ࣭ࣨ() == null && !var4.ㅤࣥࣼࣷ().isEmpty()) {
                var2.addAll(Screen.getTooltipFromItem(Minecraft.getInstance(), var4.ㅤࣥࣼࣷ()));
                var3 = var4.ㅤࣥࣼࣷ();
            } else {
                ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var2, var5.ㅤࣰࣶࣷ());
            }

            var2.add(QuestDetailLang.ㅤࣹࣸࣸ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            return var3;
        }
    }

    @Nullable
    @Override
    protected Object ㅤࣦࣵࣥ(int var1) {
        Object var2;
        if ((var2 = this.ㅤ࣬ࣻࣤ[var1]) != null) {
            return var2;
        }

        Reward var3;
        if ((var3 = ((RewardTable.ㅤ࣯ࣩࣥ)this.ㅤࣲ࣮ࣤ.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ().get(var1)).reward()) instanceof ItemReward && !(var3 = var3).ㅤࣥࣼࣷ().isEmpty()) {
            var2 = EmiStack.of(var3.ㅤࣥࣼࣷ());
            this.ㅤ࣬ࣻࣤ[var1] = var2;
        }

        return var2;
    }
}
