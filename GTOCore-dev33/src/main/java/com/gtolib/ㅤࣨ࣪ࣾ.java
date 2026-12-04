package com.gtolib;

import com.gtocore.integration.jech.PinYinUtils;

final class ㅤࣨ࣪ࣾ {
    private ㅤࣨ࣪ࣾ() {
    }

    static boolean ㅤࣦࣵࣥ(String var0) {
        for (int var1 = 0; var1 < var0.length(); var1++) {
            if (var0.charAt(var1) >= 11904) {
                return true;
            }
        }

        return false;
    }

    static boolean ㅤࣦࣵࣥ(String var0, String var1, boolean var2) {
        return var0.contains(var1) || var2 && PinYinUtils.match(var0, var1);
    }
}
