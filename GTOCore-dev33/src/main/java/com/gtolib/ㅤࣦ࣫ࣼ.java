package com.gtolib;

import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

@DataGeneratorScanned
public class ㅤࣦ࣫ࣼ {
    @RegisterLanguage(cn = "\u901a\u914d\u7b26", en = "Wildcard")
    public static final String ㅤࣦࣵࣥ = "gtocore.aekey.tag_prefix";

    public static Component ㅤࣦࣵࣥ(boolean var0, TagPrefix var1, FluidStorageKey var2) {
        MutableComponent var4;
        if (var0) {
            String var3 = String.format("gtocore.any.%s", var2.getResourceLocation().getPath());
            if (Language.getInstance().has(var3)) {
                var4 = Component.translatable(var3);
            } else {
                var4 = Component.translatable(var2.getTranslationKeyFor(null), new Object[]{Component.translatable("text.apotheosis.anything")});
            }
        } else {
            String var5 = String.format("gtocore.any.%s", var1.getLowerCaseName());
            if (Language.getInstance().has(var5)) {
                var4 = Component.translatable(var5);
            } else {
                var4 = Component.translatable(var1.getUnlocalizedName(), new Object[]{Component.translatable("text.apotheosis.anything")});
            }
        }

        return Component.translatable("gtocore.aekey.tag_prefix").append("-").append(var4);
    }
}
