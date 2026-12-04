package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestLang;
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
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣽࣸࣧ {
    public static final int ㅤࣦࣵࣥ = 18;
    private static final int ㅤ࣯ࣴ࣪ = 10;
    final Reward ㅤࣺ࣬ࣾ;
    int ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ;
    @Nullable
    private final String ㅤࣱࣳࣥ;
    private int ㅤࣥࣼࣷ;
    private int ㅤࣹࣳࣷ = -1;
    private final ItemStack ㅤࣲ࣯ࣣ;
    @Nullable
    private Object ㅤࣲࣦࣻ;

    public ㅤࣽࣸࣧ(Reward var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(var1);
        ItemReward var2;
        this.ㅤࣲ࣯ࣣ = var1 instanceof ItemReward ? (var2 = (ItemReward)var1).ㅤࣥࣼࣷ() : ItemStack.EMPTY;
    }

    public Reward ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Nullable
    private static String ㅤࣦࣵࣥ(Reward var0) {
        if (var0 instanceof ItemReward) {
            ItemReward var3;
            return (var3 = (ItemReward)var0).ㅤࣹࣳࣷ() > 1L ? ㅤࣦ࣮ࣨ.ㅤࣦࣵࣥ(var3.ㅤࣹࣳࣷ()) : null;
        } else if (var0 instanceof ㅤࣲ࣬࣪) {
            ㅤࣲ࣬࣪ var2;
            return "+" + ㅤࣦ࣮ࣨ.ㅤࣦࣵࣥ((var2 = (ㅤࣲ࣬࣪)var0).ㅤࣱࣳࣥ());
        } else {
            ㅤࣹࣽࣸ var1;
            return var0 instanceof ㅤࣹࣽࣸ ? "+" + ㅤࣦ࣮ࣨ.ㅤࣦࣵࣥ((var1 = (ㅤࣹࣽࣸ)var0).ㅤࣱࣳࣥ()) : null;
        }
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2) {
        return var1 >= this.ㅤ࣮࣭ࣺ && var2 >= this.ㅤࣦࣨࣻ && var1 < this.ㅤ࣮࣭ࣺ + 18 && var2 < this.ㅤࣦࣨࣻ + 18;
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣱࣤࣸ var3, UUID var4, int var5, int var6, boolean var7, long var8) {
        var5 += this.ㅤ࣮࣭ࣺ;
        var6 += this.ㅤࣦࣨࣻ;
        ㅤࣰ࣭ࣼ var10 = var2.ㅤࣺ࣬ࣾ();
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var10, var5, var6, 18, 18);
        QuestIconRenderer.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ.ㅤ࣬ࣾࣨ(), var5 + 1, var6 + 1, 16.0F, var8);
        boolean var15;
        boolean var11 = !(var15 = var3.ㅤࣦࣵࣥ(var4, this.ㅤࣺ࣬ࣾ)) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var3, var4, this.ㅤࣺ࣬ࣾ);
        PoseStack var12;
        (var12 = var1.pose()).pushPose();
        var12.translate(0.0F, 0.0F, 160.0F);
        if (var7) {
            var1.fill(var5 + 1, var6 + 1, var5 + 18 - 1, var6 + 18 - 1, var10.ㅤࣹࣳࣷ());
        }

        if (var15) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var5, var6);
        } else if (var11) {
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var2, var5, var6);
        }

        if (this.ㅤࣱࣳࣥ != null) {
            if (this.ㅤࣹࣳࣷ != UIText.generation()) {
                this.ㅤࣹࣳࣷ = UIText.generation();
                this.ㅤࣥࣼࣷ = UIText.width(this.ㅤࣱࣳࣥ);
            }

            var1.drawString(UIText.font(), this.ㅤࣱࣳࣥ, var5 + 18 - this.ㅤࣥࣼࣷ, var6 + 10, var10.ㅤࣺ࣪ࣼ(), true);
        }

        var12.popPose();
    }

    public void ㅤࣦࣵࣥ(List<Component> var1, ㅤࣱࣤࣸ var2, UUID var3) {
        if (this.ㅤࣺ࣬ࣾ.ㅤࣩ࣭ࣨ() == null && !this.ㅤࣲ࣯ࣣ.isEmpty()) {
            var1.addAll(Screen.getTooltipFromItem(Minecraft.getInstance(), this.ㅤࣲ࣯ࣣ));
        } else {
            ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ.ㅤࣰࣶࣷ());
        }

        ItemReward var4 = this.ㅤࣺ࣬ࣾ;
        if (this.ㅤࣺ࣬ࣾ instanceof ItemReward) {
            if ((var4 = var4).ㅤࣲ࣯ࣣ() > 0) {
                var1.add(QuestDetailLang.ㅤࣽࣾࣴ.ㅤࣦࣵࣥ(var4.ㅤࣹࣳࣷ(), var4.ㅤࣹࣳࣷ() + var4.ㅤࣲ࣯ࣣ()).withStyle(ChatFormatting.GRAY));
            } else if (var4.ㅤࣹࣳࣷ() > 1L) {
                var1.add(QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var4.ㅤࣥࣼࣷ().getHoverName(), var4.ㅤࣹࣳࣷ()).withStyle(ChatFormatting.GRAY));
            }

            if (var4.ㅤࣲࣦࣻ()) {
                var1.add(QuestDetailLang.ㅤ࣯ࣻࣽ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            }
        } else {
            TableReward var6 = this.ㅤࣺ࣬ࣾ;
            if (this.ㅤࣺ࣬ࣾ instanceof TableReward) {
                var6 = var6;
                ㅤࣦࣵࣥ(var1, var6);
            }
        }

        if (this.ㅤࣺ࣬ࣾ.ㅤࣲ࣮ࣤ()) {
            var1.add(QuestLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.BLUE));
            var1.add(QuestDetailLang.ㅤ࣮ࣸࣥ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.DARK_GRAY));
        } else {
            var1.add(QuestLang.ㅤࣶࣻࣧ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.BLUE));
            var1.add(QuestDetailLang.ㅤ࣮ࣦࣦ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.DARK_GRAY));
        }

        if (var2.ㅤࣦࣵࣥ(var3, this.ㅤࣺ࣬ࣾ)) {
            var1.add(QuestDetailLang.ㅤࣺࣦࣦ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GREEN));
        } else if (ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, this.ㅤࣺ࣬ࣾ)) {
            var1.add(QuestLang.ㅤࣰࣥࣳ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.RED));
        } else if (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, var3, this.ㅤࣺ࣬ࣾ)) {
            QuestLang var8 = this.ㅤࣺ࣬ࣾ() ? QuestDetailLang.ㅤࣲࣦࣨ : QuestDetailLang.ㅤࣹࣷ࣪;
            var1.add(var8.ㅤ࣮࣭ࣺ().copy().withStyle(new ChatFormatting[]{ChatFormatting.YELLOW, ChatFormatting.UNDERLINE}));
        } else {
            var1.add(QuestDetailLang.ㅤ࣬ࣨࣥ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        }
    }

    private static void ㅤࣦࣵࣥ(List<Component> var0, TableReward var1) {
        RewardTable var2 = var1.ㅤࣱࣳࣥ();
        QuestLang var5;
        if (var1.ㅤࣲࣦࣻ()) {
            var5 = QuestDetailLang.ㅤࣰ࣪࣫;
        } else if (var1.ㅤࣲ࣯ࣣ()) {
            var5 = QuestDetailLang.ㅤ࣮ࣶࣹ;
        } else if (var1.ㅤࣹࣳࣷ()) {
            var5 = QuestDetailLang.ㅤࣰ࣮ࣷ;
        } else {
            var5 = QuestDetailLang.ㅤࣩࣹࣴ;
        }

        var0.add(var5.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        if (!var2.ㅤࣲ࣯ࣣ()) {
            ObjectList var6;
            int var7 = Math.min((var6 = var2.ㅤࣲࣦࣻ()).size(), 10);

            for (int var3 = 0; var3 < var7; var3++) {
                MutableComponent var4;
                (var4 = Component.literal("- ").withStyle(ChatFormatting.DARK_GRAY)).append(((RewardTable.ㅤ࣯ࣩࣥ)var6.get(var3)).reward().ㅤࣰࣶࣷ());
                var0.add(var4);
            }

            if (var6.size() > var7) {
                var0.add(QuestDetailLang.ㅤࣩࣩࣦ.ㅤࣦࣵࣥ(var6.size() - var7).withStyle(ChatFormatting.DARK_GRAY));
            }
        }
    }

    boolean ㅤࣺ࣬ࣾ() {
        Reward var1 = this.ㅤࣺ࣬ࣾ;
        TableReward var2;
        return this.ㅤࣺ࣬ࣾ instanceof TableReward && (var2 = (TableReward)var1).ㅤࣲࣦࣻ();
    }

    public ItemStack ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public void ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var1, int var2, int var3) {
        ㅤࣱࣤࣸ var4 = var1.ㅤࣦࣵࣥ();
        UUID var5 = var1.ㅤࣺ࣬ࣾ();
        if (!var4.ㅤࣦࣵࣥ(var5, this.ㅤࣺ࣬ࣾ) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var4, var5, this.ㅤࣺ࣬ࣾ)) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            Reward var6 = this.ㅤࣺ࣬ࣾ;
            TableReward var7;
            if (this.ㅤࣺ࣬ࣾ instanceof TableReward && (var7 = (TableReward)var6).ㅤࣲࣦࣻ()) {
                var1.ㅤࣦࣵࣥ(new ㅤࣶࣴࣸ(var1, var7, var2, var3));
            } else {
                QuestNetwork.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣲࣵࣴ());
            }
        }
    }

    @Nullable
    public Object ㅤࣦࣨࣻ() {
        if (this.ㅤࣲࣦࣻ == null && !this.ㅤࣲ࣯ࣣ.isEmpty()) {
            this.ㅤࣲࣦࣻ = EmiStack.of(this.ㅤࣲ࣯ࣣ);
        }

        return this.ㅤࣲࣦࣻ;
    }
}
