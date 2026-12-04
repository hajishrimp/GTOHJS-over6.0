package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gtocore.common.quest.hot.QuestHot;
import com.gtocore.common.quest.hot.QuestKinds;
import com.gtocore.common.quest.hot.QuestHot.Result;
import com.gtocore.common.quest.hot.QuestKinds.Choice;
import com.gtocore.common.quest.hot.QuestKinds.Kind;
import com.gtolib.api.quest.QuestScreenLang;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
final class ㅤࣽࣻࣴ {
    private static final Object ㅤࣦࣵࣥ = new Object();

    private ㅤࣽࣻࣴ() {
    }

    static <K extends Kind> void ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, UIElement var1, Component var2, List<K> var3, BiFunction<K, Object, Result> var4, Consumer<Result> var5) {
        ObjectArrayList var6 = new ObjectArrayList(var3.size());

        for (Kind var7 : var3) {
            var6.add(new Choice(var7.label().ㅤ࣮࣭ࣺ(), var7.hint().ㅤ࣮࣭ࣺ().getString(), null, var7));
        }

        var0.ㅤࣦࣵࣥ(new ㅤ࣮ࣽ࣫(var0, var1, var2, var6, false, var4x -> {
            Kind var5x = (Kind)var4x.value();
            ㅤࣦࣵࣥ(var0, var1, var5x, var3xx -> var5.accept((Result)var4.apply(var5x, var3xx)), var5);
        }));
    }

    private static void ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, UIElement var1, Kind var2, Consumer<Object> var3, Consumer<Result> var4) {
        Component var5 = var2.label().ㅤ࣮࣭ࣺ();
        switch (var2.input()) {
            case NONE:
                var3.accept(null);
                return;
            case ITEM:
                var0.ㅤࣦࣵࣥ(new ㅤࣺࣼࣸ(var0, var1, var5, var3::accept));
                return;
            case BLOCK:
                var0.ㅤࣦࣵࣥ(ㅤࣺࣼࣸ.ㅤࣦࣵࣥ(var0, var1, var5, QuestKinds::isBlock, var3::accept));
                return;
            case ITEMS:
                var0.ㅤࣦࣵࣥ(ㅤࣺࣼࣸ.ㅤࣦࣵࣥ(var0, var1, var5, var3::accept));
                return;
            case STACK:
                var0.ㅤࣦࣵࣥ(ㅤࣺࣼࣸ.ㅤࣺ࣬ࣾ(var0, var1, var5, var3::accept));
                return;
            case LIST:
                var0.ㅤࣦࣵࣥ(new ㅤ࣮ࣽ࣫(var0, var1, var5, var2.choices(), true, var1x -> var3.accept(var1x.value())));
                return;
            case TEXT:
                var0.ㅤࣦࣵࣥ(ㅤ࣮ࣽ࣫.ㅤࣦࣵࣥ(var0, var1, var5, QuestScreenLang.ㅤࣹࣹ࣪.ㅤ࣮࣭ࣺ(), var3::accept));
                return;
            case TABLE:
                ObjectArrayList var6;
                (var6 = new ObjectArrayList()).add(new Choice(QuestScreenLang.ㅤࣩࣨࣧ.ㅤ࣮࣭ࣺ(), "", null, ㅤࣦࣵࣥ));
                var6.addAll(var2.choices());
                var0.ㅤࣦࣵࣥ(new ㅤ࣮ࣽ࣫(var0, var1, var5, var6, true, var4x -> {
                    if (var4x.value() != ㅤࣦࣵࣥ) {
                        var3.accept(var4x.value());
                    } else {
                        var0.ㅤࣦࣵࣥ(ㅤ࣮ࣽ࣫.ㅤࣦࣵࣥ(var0, var1, QuestScreenLang.ㅤ࣭ࣹࣻ.ㅤ࣮࣭ࣺ(), QuestScreenLang.ㅤࣹࣦࣷ.ㅤ࣮࣭ࣺ(), var4xx -> {
                            Result var5x;
                            if (!(var5x = QuestHot.createTable(var4xx)).ok()) {
                                var4.accept(var5x);
                            } else {
                                var3.accept(var4xx);
                                var0.ㅤࣦࣵࣥ(new ㅤࣲ࣪ࣴ(var0, var1, var4xx, var4));
                            }
                        }));
                    }
                }));
        }
    }
}
