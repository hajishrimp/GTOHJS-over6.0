package com.gtolib;

import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import java.util.Arrays;
import java.util.Set;

public class ㅤ࣯ࣻࣥ {
    static Set<String> ㅤࣦࣵࣥ = new OpenCacheHashSet(
        Arrays.asList(
            "help",
            "list",
            "me",
            "tell",
            "teammsg",
            "trigger",
            "kick",
            "pardon",
            "pardon-ip",
            "setidletimeout",
            "whitelist",
            "jfr",
            "perf",
            "publish",
            "save-all",
            "save-off",
            "save-on",
            "stop",
            "restart",
            "seed",
            "reload",
            "save",
            "openpac",
            "openpac-claims",
            "spark",
            "backup",
            "ftbteams"
        )
    );

    public static boolean ㅤࣦࣵࣥ() {
        return ㅤࣥࣽࣾ.ㅤࣺ࣬ࣾ;
    }

    public static boolean ㅤࣦࣵࣥ(String var0) {
        return ㅤࣦࣵࣥ.contains(var0);
    }
}
