package com.gtolib;

import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.quest.client.book.QuestIconRenderer;
import java.util.function.UnaryOperator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraft.client.gui.components.toasts.Toast.Visibility;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public final class ㅤ࣫࣬ࣳ implements Toast {
    private static final long ㅤࣦࣵࣥ = 5000L;
    private static final int ㅤࣺ࣬ࣾ = 8;
    private static final int ㅤ࣮࣭ࣺ = 30;
    private static final int ㅤࣦࣨࣻ = 6;
    private static final int ㅤ࣯ࣴ࣪ = 7;
    private static final int ㅤࣱࣳࣥ = 18;
    private static final int ㅤࣥࣼࣷ = -256;
    private static final int ㅤࣹࣳࣷ = -30465;
    private static final int ㅤࣲ࣯ࣣ = -1;
    private final FormattedCharSequence ㅤࣲࣦࣻ;
    private final FormattedCharSequence ㅤ࣭ࣤࣳ;
    private final QuestIcon ㅤࣰࣥࣳ;
    private final boolean ㅤ࣭ࣩࣶ;
    private boolean ㅤࣹࣦ࣪;

    private ㅤ࣫࣬ࣳ(Component var1, Component var2, QuestIcon var3, boolean var4) {
        byte var5 = 124;
        this.ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(var1, var5);
        this.ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(var2, var5);
        this.ㅤࣰࣥࣳ = var3;
        this.ㅤ࣭ࣩࣶ = var4;
    }

    public static void ㅤࣦࣵࣥ(QuestObject var0, Component var1, boolean var2) {
        ㅤࣦࣵࣥ(new ㅤ࣫࣬ࣳ(var1, var0.ㅤࣲࣦࣻ().copy(), var0.ㅤࣩࣴࣻ(), var2));
    }

    public static void ㅤࣦࣵࣥ(ItemStack var0, Component var1) {
        ㅤࣦࣵࣥ(
            new ㅤ࣫࣬ࣳ(QuestDetailLang.ㅤࣺࣴࣽ.ㅤ࣮࣭ࣺ(), var0.isEmpty() ? var1 : ㅤࣺ࣬ࣾ(var0, var1), var0.isEmpty() ? QuestIcon.EMPTY : QuestIcon.of(var0.copy()), false)
        );
    }

    private static Component ㅤࣺ࣬ࣾ(ItemStack var0, Component var1) {
        UnaryOperator var4 = var0.getRarity().getStyleModifier();
        ComponentContents var2;
        if ((var2 = var1.getContents()) instanceof TranslatableContents) {
            TranslatableContents var6 = (TranslatableContents)var2;
            Object var3;
            Object[] var7;
            if (QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ().equals(var6.getKey()) && (var7 = var6.getArgs()).length == 2 && (var3 = var7[0]) instanceof Component) {
                var1 = (Component)var3;
                return QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1.copy().withStyle(var4), var7[1]);
            }
        }

        return var1.copy().withStyle(var4);
    }

    private static void ㅤࣦࣵࣥ(ㅤ࣫࣬ࣳ var0) {
        Minecraft.getInstance().getToasts().addToast(var0);
    }

    private static FormattedCharSequence ㅤࣦࣵࣥ(Component var0, int var1) {
        Font var2;
        Object var3 = (var2 = Minecraft.getInstance().font).width(var0) <= var1
            ? var0
            : FormattedText.composite(new FormattedText[]{var2.substrByWidth(var0, var1 - var2.width("\u2026")), FormattedText.of("\u2026")});
        return Language.getInstance().getVisualOrder((FormattedText)var3);
    }

    @NotNull
    public Visibility render(@NotNull GuiGraphics var1, ToastComponent var2, long var3) {
        var1.blit(TEXTURE, 0, 0, 0, 0, this.width(), this.height());
        Font var5 = var2.getMinecraft().font;
        var1.drawString(var5, this.ㅤࣲࣦࣻ, 30, 7, this.ㅤ࣭ࣩࣶ ? -30465 : -256, false);
        var1.drawString(var5, this.ㅤ࣭ࣤࣳ, 30, 18, -1, false);
        QuestIconRenderer.ㅤࣦࣵࣥ(var1, this.ㅤࣰࣥࣳ, 8.0F, 8.0F, 16.0F, System.currentTimeMillis());
        if (this.ㅤ࣭ࣩࣶ && !this.ㅤࣹࣦ࣪ && var3 > 0L) {
            this.ㅤࣹࣦ࣪ = true;
            var2.getMinecraft().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, 1.0F, 1.0F));
        }

        return var3 >= 5000.0 * var2.getNotificationDisplayTimeMultiplier() ? Visibility.HIDE : Visibility.SHOW;
    }
}
