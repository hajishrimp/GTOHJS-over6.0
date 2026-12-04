package com.gtolib.api.rule;

import com.gregtechceu.gtceu.GTCEu;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣴࣧࣼ;
import com.gtolib.api.lang.CNEN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public final class RuleRegistry {
    public static final Map<String, CNEN> LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null;
    private static final List<ㅤࣣ࣫ࣳ<?>> ㅤࣺ࣬ࣾ;
    private static final List<ㅤࣣ࣫ࣳ<?>> ㅤ࣮࣭ࣺ = Collections.unmodifiableList(ㅤࣺ࣬ࣾ = new ArrayList<>());
    private static final List<RuleGroup> ㅤࣦࣨࣻ;
    private static final List<RuleGroup> ㅤ࣯ࣴ࣪ = Collections.unmodifiableList(ㅤࣦࣨࣻ = new ArrayList<>());
    private static final Map<String, ㅤࣣ࣫ࣳ<?>> ㅤࣱࣳࣥ = new HashMap<>();
    private static final Map<String, ㅤࣴࣧࣼ> ㅤࣥࣼࣷ = new HashMap<>();
    private static volatile boolean ㅤࣹࣳࣷ;

    private RuleRegistry() {
    }

    public static synchronized ㅤࣴࣧࣼ ㅤࣦࣵࣥ(String var0, String var1, String var2) {
        ㅤࣴࣧࣼ var3 = new ㅤࣴࣧࣼ(var0, var1, var2);
        ㅤࣴࣧࣼ var4;
        if ((var4 = ㅤࣥࣼࣷ.putIfAbsent(var0, var3)) != null && !var4.equals(var3)) {
            throw new IllegalStateException("Conflicting rule text " + var0);
        }

        if (LANG != null) {
            LANG.put(var0, new CNEN(var1, var2));
        }

        return var3;
    }

    static synchronized RuleGroup ㅤࣦࣵࣥ(RuleGroup var0) {
        if (ㅤࣹࣳࣷ) {
            throw new IllegalStateException("Rule registry is frozen: " + var0.id());
        }

        Iterator var1 = ㅤࣦࣨࣻ.iterator();

        while (var1.hasNext()) {
            if (((RuleGroup)var1.next()).id().equals(var0.id())) {
                throw new IllegalStateException("Duplicate rule group " + var0.id());
            }
        }

        ㅤࣦࣨࣻ.add(var0);
        return var0;
    }

    public static synchronized void ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<?> var0) {
        if (ㅤࣹࣳࣷ) {
            throw new IllegalStateException("Rule registry is frozen: " + var0.ㅤ࣮࣭ࣺ);
        }

        if (!ㅤࣦࣨࣻ.contains(var0.ㅤࣦࣨࣻ)) {
            throw new IllegalStateException("Unregistered rule group for " + var0.ㅤ࣮࣭ࣺ);
        }

        if (ㅤࣱࣳࣥ.putIfAbsent(var0.ㅤ࣮࣭ࣺ, var0) != null) {
            throw new IllegalStateException("Duplicate rule " + var0.ㅤ࣮࣭ࣺ);
        }

        var0.ㅤࣲ࣯ࣣ = ㅤࣺ࣬ࣾ.size();
        ㅤࣺ࣬ࣾ.add(var0);
    }

    static synchronized void ㅤࣦࣵࣥ() {
        ㅤࣹࣳࣷ = true;
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        return ㅤࣹࣳࣷ;
    }

    public static List<ㅤࣣ࣫ࣳ<?>> ㅤ࣮࣭ࣺ() {
        return ㅤ࣮࣭ࣺ;
    }

    public static List<RuleGroup> ㅤࣦࣨࣻ() {
        return ㅤ࣯ࣴ࣪;
    }

    @Nullable
    public static ㅤࣣ࣫ࣳ<?> ㅤࣦࣵࣥ(String var0) {
        return ㅤࣱࣳࣥ.get(var0);
    }

    public static int ㅤ࣯ࣴ࣪() {
        return ㅤࣺ࣬ࣾ.size();
    }
}
