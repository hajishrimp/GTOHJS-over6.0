package com.gtolib;

import com.gtolib.quest.client.book.QuestBookStyle;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣷࣧ࣫ extends ㅤࣱࣾ࣪ {
    private static final int ㅤ࣭ࣩࣶ = 9;
    private static final int ㅤࣹࣦ࣪ = 6;
    private final ObjectArrayList<EmiStack> ㅤࣲࣶࣥ;
    private final int ㅤࣩࣴࣻ;
    private final int ㅤ࣮ࣽࣨ;

    ㅤࣷࣧ࣫(ㅤࣰࣲ࣫ var1, Component var2, ObjectArrayList<EmiStack> var3, int var4, int var5) {
        super(var1, var2);
        this.ㅤࣲࣶࣥ = var3;
        this.ㅤࣩࣴࣻ = Math.max(1, Math.min(9, var3.size()));
        int var7 = (var3.size() + this.ㅤࣩࣴࣻ - 1) / this.ㅤࣩࣴࣻ;
        int var9 = this.ㅤࣩࣴࣻ * 18;
        int var10 = var7 * 18;
        int var6 = Math.min(var7, 6) * 18;
        int var8 = var9 + 12 + (var7 > 6 ? 3 : 0);
        this.ㅤ࣮࣭ࣺ(var4, var5, var8, this.ㅤࣺ࣬ࣾ(var6));
        this.ㅤࣰࣥࣳ = Math.max(0, var10 - this.ㅤࣰࣥࣳ());
        this.ㅤ࣮ࣽࣨ = 6 + Math.max(0, (this.ㅤ࣭ࣩࣶ() - 2 - 8 - var9) / 2);
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 18;
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        int var11 = var4 + this.ㅤ࣮ࣽࣨ;
        PoseStack var12 = var1.pose();
        int var7 = this.ㅤ࣭ࣤࣳ / 18 * this.ㅤࣩࣴࣻ;

        for (int var8 = Math.min(this.ㅤࣲࣶࣥ.size(), ((this.ㅤ࣭ࣤࣳ + this.ㅤࣰࣥࣳ()) / 18 + 1) * this.ㅤࣩࣴࣻ); var7 < var8; var7++) {
            int var9 = var11 + var7 % this.ㅤࣩࣴࣻ * 18;
            int var10 = var5 + var7 / this.ㅤࣩࣴࣻ * 18;
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var9, var10, 18, 18);
            ((EmiStack)this.ㅤࣲࣶࣥ.get(var7)).render(var1, var9 + 1, var10 + 1, 0.0F);
            if (var7 == var6) {
                var12.pushPose();
                var12.translate(0.0F, 0.0F, 160.0F);
                var1.fill(var9 + 1, var10 + 1, var9 + 18 - 1, var10 + 18 - 1, var3.ㅤࣹࣳࣷ());
                var12.popPose();
            }
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        if ((var1 = var1 - this.ㅤ࣮ࣽࣨ) >= 0 && var2 >= 0) {
            var1 /= 18;
            var2 /= 18;
            if (var1 >= this.ㅤࣩࣴࣻ) {
                return -1;
            }

            int var5;
            return (var5 = var2 * this.ㅤࣩࣴࣻ + var1) < this.ㅤࣲࣶࣥ.size() ? var5 : -1;
        } else {
            return -1;
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            EmiApi.displayRecipes((EmiIngredient)this.ㅤࣲࣶࣥ.get(var1));
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        ItemStack var3;
        EmiStack var4;
        if ((var3 = (var4 = (EmiStack)this.ㅤࣲࣶࣥ.get(var1)).getItemStack()).isEmpty()) {
            var2.addAll(var4.getTooltipText());
            return ItemStack.EMPTY;
        } else {
            var2.addAll(Screen.getTooltipFromItem(Minecraft.getInstance(), var3));
            return var3;
        }
    }

    @Nullable
    @Override
    protected Object ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣲࣶࣥ.get(var1);
    }
}
