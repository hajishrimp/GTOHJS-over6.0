package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import org.jetbrains.annotations.Nullable;

public final class LongRule extends ㅤࣣ࣫ࣳ<Long> {
    private final long ㅤࣲࣦࣻ;
    private final long ㅤ࣭ࣤࣳ;
    private final long ㅤࣰࣥࣳ;
    public final long ㅤࣦࣵࣥ;
    public final long ㅤࣺ࣬ࣾ;
    private long ㅤ࣭ࣩࣶ;

    LongRule(LongRule.ㅤࣩࣸࣻ var1) {
        super(var1);
        this.ㅤࣲࣦࣻ = var1.ㅤࣹࣳࣷ;
        this.ㅤ࣭ࣤࣳ = var1.ㅤࣲ࣯ࣣ;
        this.ㅤࣰࣥࣳ = var1.ㅤࣲࣦࣻ;
        this.ㅤࣦࣵࣥ = var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣰࣥࣳ;
        this.ㅤ࣭ࣩࣶ = this.ㅤ࣭ࣤࣳ;
        RulePreset[] var7;
        int var2 = (var7 = RulePreset.values()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            RulePreset var4 = var7[var3];
            long var5;
            if ((var5 = this.ㅤࣦࣵࣥ(var4)) < this.ㅤࣦࣵࣥ || var5 > this.ㅤࣺ࣬ࣾ) {
                throw new IllegalArgumentException(this.ㅤ࣮࣭ࣺ + " default out of range");
            }
        }
    }

    public long ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.LONG;
    }

    public Long ㅤࣦࣵࣥ(RulePreset var1) {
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

    public Long ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    void ㅤࣦࣵࣥ(Long var1) {
        this.ㅤ࣭ࣩࣶ = var1;
    }

    public String ㅤࣺ࣬ࣾ(Long var1) {
        return var1.toString();
    }

    public Long ㅤࣦࣵࣥ(String var1) {
        long var2;
        if ((var2 = Long.parseLong(var1.trim())) >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ) {
            return var2;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    Long ㅤࣦࣵࣥ(Object var1) {
        long var2;
        if (var1 instanceof Long) {
            Long var4;
            var2 = var4 = (Long)var1;
        } else {
            if (!(var1 instanceof Integer)) {
                return null;
            }

            Integer var5;
            var2 = (var5 = (Integer)var1).intValue();
        }

        return var2 >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ ? var2 : null;
    }

    @Override
    public String ㅤ࣯ࣴ࣪() {
        return Long.toString(this.ㅤࣦࣵࣥ) + " ~ " + Long.toString(this.ㅤࣺ࣬ࣾ);
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<LongRule, LongRule.ㅤࣩࣸࣻ> {
        long ㅤࣹࣳࣷ;
        long ㅤࣲ࣯ࣣ;
        long ㅤࣲࣦࣻ;
        long ㅤ࣭ࣤࣳ = -9223372036854775808L;
        long ㅤࣰࣥࣳ = 9223372036854775807L;

        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        public LongRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(long var1, long var3, long var5) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var3;
            this.ㅤࣲࣦࣻ = var5;
            return this;
        }

        public LongRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(long var1, long var3) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var3;
            return this;
        }

        protected LongRule ㅤࣦࣵࣥ() {
            return new LongRule(this);
        }
    }
}
