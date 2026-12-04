package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.window.Popup;
import com.gregtechceu.gtceu.uipro.window.PopupCard;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.lowdragmc.lowdraglib.gui.widget.WidgetGroup;
import java.util.function.Predicate;
import net.minecraft.network.chat.Component;

public final class ㅤࣻࣴࣷ {
    private static final int ㅤࣦࣵࣥ = 10;

    private ㅤࣻࣴࣷ() {
    }

    public static int ㅤࣦࣵࣥ(UIElement var0) {
        int var1 = var0.getSizeWidth() - 8 - 10 - 10;
        return Math.max(168, var1);
    }

    public static Popup ㅤࣦࣵࣥ(ㅤࣲࣳࣾ var0, int var1, Component var2, final Predicate<ㅤࣰࣻ࣪> var3, final ㅤࣻࣴࣷ.ㅤࣩࣸࣻ var4) {
        ㅤࣹࣷࣤ.ㅤࣩࣸࣻ var5 = new ㅤࣹࣷࣤ.ㅤࣩࣸࣻ() {
            @Override
            public boolean ㅤࣦࣵࣥ(ㅤࣰࣻ࣪ var1) {
                return var3.test(var1);
            }

            @Override
            public Component ㅤࣺ࣬ࣾ(ㅤࣰࣻ࣪ var1) {
                return Component.translatable("gtocore.monitor.editor.no_space", new Object[]{var1.minWidth(), var1.minHeight()});
            }

            @Override
            public void ㅤࣦࣵࣥ(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2x) {
                var4.choose(var1, var2x);
            }
        };
        return Popup.of(() -> Component.translatable("gtocore.monitor.editor.add"), var4x -> var4x.addChild(new ㅤࣹࣷࣤ(var0, var1, var5, var2)))
            .setContentWidth(var1);
    }

    static int ㅤࣦࣵࣥ(Widget var0) {
        for (WidgetGroup var1 = var0.getParent(); var1 != null; var1 = var1.getParent()) {
            if (var1 instanceof PopupCard) {
                PopupCard var2;
                return (var2 = (PopupCard)var1).getContentLimit();
            }
        }

        return 0;
    }

    public interface ㅤࣩࣸࣻ {
        void choose(ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var1, ㅤࣰࣻ࣪ var2);
    }
}
