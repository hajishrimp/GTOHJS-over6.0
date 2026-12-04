package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.quest.QuestNetwork;
import com.gtolib.quest.client.book.QuestBookStyle;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
final class ㅤࣣࣶࣵ extends ㅤࣱࣾ࣪ {
    private static final int ㅤ࣭ࣩࣶ = 18;
    private static final int ㅤࣹࣦ࣪ = 2;
    private static final int ㅤࣲࣶࣥ = 8;
    private static final int ㅤࣩࣴࣻ = 140;
    private final Quest ㅤ࣮ࣽࣨ;
    private final FormattedCharSequence[] ㅤࣹ࣪ࣵ = new FormattedCharSequence[2];

    ㅤࣣࣶࣵ(ㅤࣰࣲ࣫ var1, Quest var2, int var3, int var4) {
        super(var1, QuestDetailLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var2)));
        this.ㅤ࣮ࣽࣨ = var2;
        this.ㅤࣹ࣪ࣵ[0] = QuestDetailLang.ㅤࣹࣦ࣪.ㅤ࣮࣭ࣺ().getVisualOrderText();
        this.ㅤࣹ࣪ࣵ[1] = QuestDetailLang.ㅤࣩࣴࣻ.ㅤ࣮࣭ࣺ().getVisualOrderText();
        Font var5;
        int var6 = Math.max((var5 = UIText.font()).width(this.ㅤࣹ࣪ࣵ[0]), var5.width(this.ㅤࣹ࣪ࣵ[1]));
        this.ㅤࣺ࣬ࣾ(var3, var4, Math.max(140, var6 + 8 + 4 + 2), this.ㅤࣺ࣬ࣾ(36));
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var10 = UIText.font();
        int var7 = this.ㅤ࣭ࣩࣶ() - 2;

        for (int var8 = 0; var8 < 2; var8++) {
            int var9 = var5 + var8 * 18;
            ㅤࣵࣽࣼ.ㅤ࣮࣭ࣺ(var1, var4 + 2, var9, var7, 18, false, var8 == var6);
            var1.drawString(var10, this.ㅤࣹ࣪ࣵ[var8], var4 + 8, UIText.centerY(var9, 18), var3.ㅤࣦࣨࣻ(), false);
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        var1 = var2 / 18;
        return var2 >= 0 && var1 < 2 ? var1 : -1;
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            QuestNetwork.ㅤࣦࣵࣥ(this.ㅤ࣮ࣽࣨ.ㅤࣲࣵࣴ(), var1 == 0);
            this.ㅤࣹࣳࣷ.ㅤࣦࣨࣻ();
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        var2.add((var1 == 0 ? QuestDetailLang.ㅤࣲࣶࣥ : QuestDetailLang.ㅤ࣮ࣽࣨ).ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        return ItemStack.EMPTY;
    }
}
