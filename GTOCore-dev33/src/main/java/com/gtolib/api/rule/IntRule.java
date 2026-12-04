package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import org.jetbrains.annotations.Nullable;

public final class IntRule extends ㅤࣣ࣫ࣳ<Integer> {
    private final int ㅤࣲࣦࣻ;
    private final int ㅤ࣭ࣤࣳ;
    private final int ㅤࣰࣥࣳ;
    public final int ㅤࣦࣵࣥ;
    public final int ㅤࣺ࣬ࣾ;
    private int ㅤ࣭ࣩࣶ;

    IntRule(IntRule.ㅤࣩࣸࣻ var1) {
        super(var1);
        this.ㅤࣲࣦࣻ = var1.ㅤࣹࣳࣷ;
        this.ㅤ࣭ࣤࣳ = var1.ㅤࣲ࣯ࣣ;
        this.ㅤࣰࣥࣳ = var1.ㅤࣲࣦࣻ;
        this.ㅤࣦࣵࣥ = var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣰࣥࣳ;
        this.ㅤ࣭ࣩࣶ = this.ㅤ࣭ࣤࣳ;
        RulePreset[] var5;
        int var2 = (var5 = RulePreset.values()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            RulePreset var4 = var5[var3];
            int var6;
            if ((var6 = this.ㅤࣦࣵࣥ(var4)) < this.ㅤࣦࣵࣥ || var6 > this.ㅤࣺ࣬ࣾ) {
                throw new IllegalArgumentException(this.ㅤ࣮࣭ࣺ + " default out of range");
            }
        }
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.INT;
    }

    public Integer ㅤࣦࣵࣥ(RulePreset var1) {
        switch (var1) {
            case EASY:
                return this.ㅤࣲࣦࣻ;
            case NORMAL:
            case CUSTOM:
                return this.ㅤ࣭ࣤࣳ;
            case EXPERT:
                return this.ㅤࣰࣥࣳ;
            default:
                throw new MatchException(null, null);
        }
    }

    public Integer ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    void ㅤࣦࣵࣥ(Integer var1) {
        this.ㅤ࣭ࣩࣶ = var1;
    }

    public String ㅤࣺ࣬ࣾ(Integer var1) {
        return var1.toString();
    }

    public Integer ㅤࣦࣵࣥ(String var1) {
        int var2;
        if ((var2 = Integer.parseInt(var1.trim())) >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ) {
            return var2;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    Integer ㅤࣦࣵࣥ(Object var1) {
        Integer var2;
        if (var1 instanceof Integer && var2 = (Integer)var1 >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ) {
            return var2;
        }

        Long var3;
        return var1 instanceof Long && var3 = (Long)var1 >= this.ㅤࣦࣵࣥ && var3 <= this.ㅤࣺ࣬ࣾ ? var3.intValue() : null;
    }

    @Override
    public String ㅤ࣯ࣴ࣪() {
        return Integer.toString(this.ㅤࣦࣵࣥ) + " ~ " + Integer.toString(this.ㅤࣺ࣬ࣾ);
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<IntRule, IntRule.ㅤࣩࣸࣻ> {
        int ㅤࣹࣳࣷ;
        int ㅤࣲ࣯ࣣ;
        int ㅤࣲࣦࣻ;
        int ㅤ࣭ࣤࣳ = -2147483648;
        int ㅤࣰࣥࣳ = 2147483647;

        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        public IntRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1, int var2, int var3) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var2;
            this.ㅤࣲࣦࣻ = var3;
            return this;
        }

        public IntRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1, int var2) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var2;
            return this;
        }

        protected IntRule ㅤࣦࣵࣥ() {
            return new IntRule(this);
        }
    }
}
