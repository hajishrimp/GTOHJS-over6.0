package com.gtolib;

import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.api.data.chemical.material.GTOMaterialBuilder;

public final class ㅤࣺ࣪࣬ {
    private ㅤࣺ࣪࣬() {
    }

    public static GTOMaterialBuilder ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        return new GTOMaterialBuilder(var0).ㅤࣦࣵࣥ(var1, var2);
    }

    public static GTOMaterialBuilder ㅤࣦࣵࣥ(String var0, String var1) {
        return new GTOMaterialBuilder(var0).ㅤࣦࣵࣥ(FormattingUtil.toEnglishName(var0), var1);
    }
}
