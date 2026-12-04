package com.gtolib;

import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ㅤࣲࣩࣹ {
    private ㅤࣲࣩࣹ() {
    }

    public static List<Component> ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<?>... var0) {
        ArrayList var6;
        (var6 = new ArrayList<>(Arrays.asList(var0))).sort(Comparator.comparing(var0x -> !var0x.ㅤࣱࣳࣥ()));
        ArrayList var1 = new ArrayList();
        Iterator var7 = var6.iterator();

        while (var7.hasNext()) {
            ㅤࣣ࣫ࣳ var2;
            ㅤࣣ࣫ࣳ var10000 = var2 = (ㅤࣣ࣫ࣳ)var7.next();
            String var3 = var10000.ㅤࣥࣼࣷ(var10000.ㅤࣦࣨࣻ());
            Object[] var9 = new Object[]{var3, var3, var3, var3};
            MutableComponent var4 = Component.empty();
            if (var2.ㅤࣱࣳࣥ()) {
                var4.append(ㅤࣦࣵࣥ(var2));
            }

            ㅤࣴࣧࣼ var5;
            if ((var5 = var2.ㅤࣥࣼࣷ != null ? var2.ㅤࣥࣼࣷ : var2.ㅤ࣯ࣴ࣪).ㅤࣦࣵࣥ()) {
                var4.append(var5.ㅤࣦࣵࣥ(var9).withStyle(ChatFormatting.AQUA));
            } else {
                var4.append(var5.ㅤࣦࣵࣥ().append(" : %s".formatted(var9)).withStyle(ChatFormatting.AQUA));
            }

            var1.add(Tips.stat(var4));

            for (ㅤࣴࣧࣼ var10 : var2.ㅤࣹࣳࣷ) {
                var1.add(Tips.feature(var10.ㅤࣦࣵࣥ(var9)));
            }
        }

        return var1;
    }

    private static MutableComponent ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<?> var0) {
        RulePreset var1 = RuleManager.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ().ㅤࣺ࣬ࣾ();
        return Objects.equals(var0.ㅤࣦࣨࣻ(), var0.ㅤࣺ࣬ࣾ(var1))
            ? Component.translatable("gtocore.rule.tag", new Object[]{var1.ㅤ࣯ࣴ࣪()}).withStyle(var1.tooltipColor)
            : Component.translatable("gtocore.rule.tag", new Object[]{Component.translatable("gtocore.rule.custom")}).withStyle(ChatFormatting.GOLD);
    }
}
