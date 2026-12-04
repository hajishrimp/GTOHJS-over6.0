package com.gtolib.api.rule;

public final class Rules {
    private Rules() {
    }

    public static RuleGroup group(String var0, String var1, String var2, String var3) {
        return RuleRegistry.ㅤࣦࣵࣥ(new RuleGroup(var0, RuleRegistry.ㅤࣦࣵࣥ(var1, var2, var3)));
    }

    public static BoolRule.ㅤࣩࣸࣻ boolRule(String var0) {
        return new BoolRule.ㅤࣩࣸࣻ(var0);
    }

    public static IntRule.ㅤࣩࣸࣻ intRule(String var0) {
        return new IntRule.ㅤࣩࣸࣻ(var0);
    }

    public static LongRule.ㅤࣩࣸࣻ longRule(String var0) {
        return new LongRule.ㅤࣩࣸࣻ(var0);
    }

    public static FloatRule.ㅤࣩࣸࣻ floatRule(String var0) {
        return new FloatRule.ㅤࣩࣸࣻ(var0);
    }

    public static DoubleRule.ㅤࣩࣸࣻ doubleRule(String var0) {
        return new DoubleRule.ㅤࣩࣸࣻ(var0);
    }

    public static TierRule.ㅤࣩࣸࣻ tierRule(String var0) {
        return new TierRule.ㅤࣩࣸࣻ(var0);
    }
}
