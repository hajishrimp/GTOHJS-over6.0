package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtocore.api.research.techtree.ui.TechTreeBrowser;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.ItemTask;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣦ࣮ࣨ {
    public static final int ㅤࣦࣵࣥ = 18;
    public static final int ㅤࣺ࣬ࣾ = 20;
    final Task ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ;
    int ㅤ࣯ࣴ࣪;
    private final ItemStack ㅤࣱࣳࣥ;
    @Nullable
    private Object ㅤࣥࣼࣷ;
    private boolean ㅤࣹࣳࣷ;
    @Nullable
    private String ㅤࣲ࣯ࣣ;
    private int ㅤࣲࣦࣻ;
    private long ㅤ࣭ࣤࣳ = -1L;
    private int ㅤࣰࣥࣳ = -1;
    private boolean ㅤ࣭ࣩࣶ;

    public ㅤࣦ࣮ࣨ(Task var1) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(var1);
    }

    public Task ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    static String ㅤࣦࣵࣥ(long var0) {
        return UIText.formatCompact(var0, 17);
    }

    private static ItemStack ㅤࣦࣵࣥ(Task var0) {
        if (!(var0 instanceof ItemTask) || (var0 = var0).ㅤࣰࣶࣷ() || var0.ㅤࣩ࣭ࣨ()) {
            return ItemStack.EMPTY;
        }

        ItemStack var1;
        if ((var1 = new ItemStack(var0.ㅤࣹ࣪ࣵ())).isEmpty()) {
            return var1;
        }

        CompoundTag var3;
        if ((var3 = var0.ㅤࣶࣵࣤ()) != null) {
            var1.setTag(var3.copy());
        }

        return var1;
    }

    int ㅤࣺ࣬ࣾ() {
        long var1;
        if ((var1 = this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ()) <= 1L) {
            return 0;
        }

        int var3 = UIText.width(ㅤࣦࣵࣥ(var1));
        return (var1 >= 1000L ? Math.max(var3, UIText.width(ㅤࣦࣵࣥ(999L))) : var3) + UIText.width("/") + var3;
    }

    void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var1) {
        long var2 = this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ();
        this.ㅤ࣭ࣩࣶ = var1.ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ);
        if (var2 <= 1L) {
            this.ㅤࣲ࣯ࣣ = null;
        } else {
            long var4;
            if ((var4 = this.ㅤ࣭ࣩࣶ ? var2 : Math.max(0L, Math.min(var1.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ), var2))) != this.ㅤ࣭ࣤࣳ
                || this.ㅤࣰࣥࣳ != UIText.generation()
                || this.ㅤࣲ࣯ࣣ == null) {
                this.ㅤ࣭ࣤࣳ = var4;
                this.ㅤࣰࣥࣳ = UIText.generation();
                this.ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(var4) + "/" + ㅤࣦࣵࣥ(var2);
                this.ㅤࣲࣦࣻ = UIText.width(this.ㅤࣲ࣯ࣣ);
            }
        }
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2) {
        return var1 >= this.ㅤࣦࣨࣻ && var2 >= this.ㅤ࣯ࣴ࣪ && var1 < this.ㅤࣦࣨࣻ + 18 && var2 < this.ㅤ࣯ࣴ࣪ + 18;
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, boolean var6, boolean var7, long var8) {
        var4 += this.ㅤࣦࣨࣻ;
        var5 += this.ㅤ࣯ࣴ࣪;
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4, var5, 18, 18);
        boolean var10;
        if (!(var10 = this.ㅤ࣮࣭ࣺ instanceof ㅤࣤࣥ࣪ && this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ().ㅤࣦࣨࣻ())) {
            QuestIconRenderer.ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ(), var4 + 1, var5 + 1, 16.0F, var8);
        } else if (this.ㅤ࣭ࣩࣶ) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, var4 + 4, var5 + 5);
        } else {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var4 + 4, var5 + 4, !var7);
        }

        PoseStack var13;
        (var13 = var1.pose()).pushPose();
        var13.translate(0.0F, 0.0F, 160.0F);
        if (var6) {
            var1.fill(var4 + 1, var5 + 1, var4 + 18 - 1, var5 + 18 - 1, var3.ㅤࣹࣳࣷ());
        }

        if (this.ㅤ࣭ࣩࣶ && !var10) {
            ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var2, var4, var5);
        }

        if (this.ㅤࣲ࣯ࣣ != null) {
            var1.drawString(UIText.font(), this.ㅤࣲ࣯ࣣ, var4 + 18 - this.ㅤࣲࣦࣻ, var5 + 10, this.ㅤ࣭ࣩࣶ ? var3.ㅤࣶࣹࣳ() : var3.ㅤࣺ࣪ࣼ(), true);
        }

        var13.popPose();
    }

    public void ㅤࣦࣵࣥ(List<Component> var1, ㅤࣱࣤࣸ var2, long var3, boolean var5) {
        if (this.ㅤ࣮࣭ࣺ.ㅤࣺ࣪ࣼ() == null && !this.ㅤࣱࣳࣥ.isEmpty()) {
            var1.addAll(Screen.getTooltipFromItem(Minecraft.getInstance(), this.ㅤࣱࣳࣥ));
        } else {
            ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ.ㅤࣲࣦࣻ());
        }

        Component var6;
        if ((var6 = this.ㅤ࣮࣭ࣺ.ㅤࣶࣹࣳ()) != null) {
            ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var1, var6);
        }

        Quest var18 = this.ㅤ࣮࣭ࣺ.ㅤ࣬ࣻࣤ();
        long var7 = this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ();
        long var9 = Math.min(var2.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ), var7);
        if (var7 > 1L && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, var18, var3)) {
            MutableComponent var11 = Component.literal(
                    (var5 ? Long.toString(var9) : UIText.formatCompact(var9, 64)) + " / " + (var5 ? Long.toString(var7) : UIText.formatCompact(var7, 64))
                )
                .withStyle(ChatFormatting.DARK_GREEN);
            if (var7 >= 100L) {
                var11.append(Component.literal(" [" + ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var2, (QuestObject)this.ㅤ࣮࣭ࣺ) + "%]").withStyle(ChatFormatting.DARK_GRAY));
            }

            var1.add(var11);
        }

        if (this.ㅤ࣮࣭ࣺ.ㅤࣳࣥࣸ()) {
            var1.add(QuestDetailLang.ㅤࣶࣶ࣫.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        }

        if (this.ㅤ࣮࣭ࣺ instanceof ㅤࣰࣶ࣫) {
            var1.add(QuestDetailLang.ㅤ࣭ࣵࣥ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        }

        Task var12 = this.ㅤ࣮࣭ࣺ;
        if (this.ㅤ࣮࣭ࣺ instanceof ItemTask) {
            ItemTask var13 = (ItemTask)var12;
            var1.add((var13.ㅤࣹࣦ࣪() ? QuestDetailLang.ㅤࣦ࣯࣫ : QuestDetailLang.ㅤࣴࣽࣽ).ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            if (var13.ㅤ࣬ࣾࣨ()) {
                var1.add(QuestDetailLang.ㅤࣹࣸࣾ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            }
        }

        if (this.ㅤ࣮࣭ࣺ.ㅤ࣯ࣴ࣪() && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var2, this.ㅤ࣮࣭ࣺ, var3)) {
            QuestLang var17 = this.ㅤ࣮࣭ࣺ instanceof ItemTask ? QuestDetailLang.ㅤࣴ࣫ࣧ : QuestDetailLang.ㅤ࣭ࣺࣧ;
            var1.add(var17.ㅤ࣮࣭ࣺ().copy().withStyle(new ChatFormatting[]{ChatFormatting.YELLOW, ChatFormatting.UNDERLINE}));
        } else {
            Task var14 = this.ㅤ࣮࣭ࣺ;
            if (!(this.ㅤ࣮࣭ࣺ instanceof ItemTask)) {
                if (this.ㅤ࣮࣭ࣺ instanceof ㅤࣩࣸࣤ) {
                    var1.add(QuestDetailLang.ㅤࣹࣴࣼ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                }
            } else {
                ItemTask var15;
                QuestLang var16 = !(var15 = (ItemTask)var14).ㅤࣰࣶࣷ() && !var15.ㅤࣩ࣭ࣨ() ? QuestDetailLang.ㅤࣱࣲࣼ : QuestDetailLang.ㅤࣲ࣭࣫;
                var1.add(var16.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            }
        }
    }

    public ItemStack ㅤ࣮࣭ࣺ() {
        return this.ㅤࣱࣳࣥ;
    }

    public void ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var1, int var2, int var3) {
        ㅤࣱࣤࣸ var4 = var1.ㅤࣦࣵࣥ();
        if (this.ㅤ࣮࣭ࣺ.ㅤ࣯ࣴ࣪() && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var4, this.ㅤ࣮࣭ࣺ, var1.ㅤࣥࣼࣷ())) {
            QuestNetwork.ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ.ㅤࣲࣵࣴ());
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
        } else {
            Task var5 = this.ㅤ࣮࣭ࣺ;
            if (this.ㅤ࣮࣭ࣺ instanceof ㅤࣩࣸࣤ) {
                ㅤࣩࣸࣤ var9 = (ㅤࣩࣸࣤ)var5;
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                TechTreeBrowser.request(var9.ㅤ࣭ࣤࣳ());
            } else {
                Task var6 = this.ㅤ࣮࣭ࣺ;
                if (this.ㅤ࣮࣭ࣺ instanceof ItemTask) {
                    ItemTask var7 = (ItemTask)var6;
                    if (!this.ㅤࣱࣳࣥ.isEmpty()) {
                        EmiApi.displayRecipes(EmiStack.of(this.ㅤࣱࣳࣥ));
                    } else {
                        ObjectArrayList var8;
                        if (!(var8 = ㅤࣦࣵࣥ(var7)).isEmpty()) {
                            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
                            var1.ㅤࣦࣵࣥ(new ㅤࣷࣧ࣫(var1, QuestDetailLang.ㅤ࣭࣫࣫.ㅤ࣮࣭ࣺ(), var8, var2, var3));
                        }
                    }
                }
            }
        }
    }

    static ObjectArrayList<EmiStack> ㅤࣦࣵࣥ(ItemTask var0) {
        ObjectArrayList var1 = new ObjectArrayList();
        TagKey var2 = var0.ㅤࣱࣾࣧ();
        if (var0.ㅤࣰࣶࣷ() && var2 != null) {
            for (Holder var6 : BuiltInRegistries.ITEM.getTagOrEmpty(var2)) {
                var1.add(EmiStack.of((ItemLike)var6.value()));
            }
        } else {
            ObjectList var3 = var0.ㅤ࣫ࣼࣴ();

            for (int var5 = 0; var5 < var3.size(); var5++) {
                var1.add(EmiStack.of((ItemLike)var3.get(var5)));
            }
        }

        return var1;
    }

    @Nullable
    public Object ㅤࣦࣨࣻ() {
        if (this.ㅤࣹࣳࣷ) {
            return this.ㅤࣥࣼࣷ;
        }

        this.ㅤࣹࣳࣷ = true;
        if (!this.ㅤࣱࣳࣥ.isEmpty()) {
            this.ㅤࣥࣼࣷ = EmiStack.of(this.ㅤࣱࣳࣥ);
        } else {
            Task var2 = this.ㅤ࣮࣭ࣺ;
            if (this.ㅤ࣮࣭ࣺ instanceof ItemTask) {
                ItemTask var1;
                TagKey var4 = (var1 = (ItemTask)var2).ㅤࣱࣾࣧ();
                if (var1.ㅤࣰࣶࣷ() && var4 != null) {
                    this.ㅤࣥࣼࣷ = EmiIngredient.of(var4);
                } else if (var1.ㅤࣩ࣭ࣨ() && !var1.ㅤ࣫ࣼࣴ().isEmpty()) {
                    ObjectArrayList var5 = new ObjectArrayList(var1.ㅤ࣫ࣼࣴ().size());

                    for (int var3 = 0; var3 < var1.ㅤ࣫ࣼࣴ().size(); var3++) {
                        var5.add(EmiStack.of((ItemLike)var1.ㅤ࣫ࣼࣴ().get(var3)));
                    }

                    this.ㅤࣥࣼࣷ = EmiIngredient.of(var5);
                }
            }
        }

        return this.ㅤࣥࣼࣷ;
    }
}
