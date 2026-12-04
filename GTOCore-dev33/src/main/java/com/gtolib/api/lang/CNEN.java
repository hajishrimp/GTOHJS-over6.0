package com.gtolib.api.lang;

import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import net.minecraft.network.chat.Component;

@DataGeneratorScanned
public record CNEN(String cn, String en) {
    @RegisterLanguage(cn = "\u62c6\u9664\u6a21\u5f0f", en = "Demolition Mode")
    public static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.auto_build.demolition_mode");
    @RegisterLanguage(cn = "\u6a21\u5757\u642d\u5efa", en = "Module Build")
    public static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.auto_build.module");
    @RegisterLanguage(cn = "\u955c\u50cf\u642d\u5efa", en = "Mirror Build")
    public static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.auto_build.flip");
    @RegisterLanguage(cn = "\u66ff\u6362\u6a21\u5f0f", en = "Replace Mode")
    public static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.auto_build.replace");
    @RegisterLanguage(
        cn = "\u66ff\u6362\u7b49\u7ea7\u65b9\u5757\u4e3a\u8bbe\u7f6e\u7684\u7b49\u7ea7\u65b9\u5757",
        en = "Replace Tier Block with the set block"
    )
    public static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.auto_build.replace.a");
    @RegisterLanguage(cn = "\u7b49\u7ea7\u65b9\u5757", en = "Tiered Block")
    public static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.auto_build.tier");

    public CNEN(String cn, String en) {
        this.cn = cn;
        this.en = en;
    }

    public static CNEN ㅤࣦࣵࣥ(String var0, String var1) {
        return new CNEN(var0, var1);
    }

    public static CNEN createToEnglishName(String var0, String var1) {
        return new CNEN(var1, FormattingUtil.toEnglishName(var0));
    }
}
