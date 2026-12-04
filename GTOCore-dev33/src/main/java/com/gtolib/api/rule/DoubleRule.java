package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import java.math.BigDecimal;
import org.jetbrains.annotations.Nullable;

public final class DoubleRule extends ㅤࣣ࣫ࣳ<Double> {
    private final double ㅤࣲࣦࣻ;
    private final double ㅤ࣭ࣤࣳ;
    private final double ㅤࣰࣥࣳ;
    public final double ㅤࣦࣵࣥ;
    public final double ㅤࣺ࣬ࣾ;
    private double ㅤ࣭ࣩࣶ;

    DoubleRule(DoubleRule.ㅤࣩࣸࣻ var1) {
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
            double var5;
            if (!((var5 = this.ㅤࣦࣵࣥ(var4)) >= this.ㅤࣦࣵࣥ) || !(var5 <= this.ㅤࣺ࣬ࣾ)) {
                throw new IllegalArgumentException(this.ㅤ࣮࣭ࣺ + " default out of range");
            }
        }
    }

    public double ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.DOUBLE;
    }

    public Double ㅤࣦࣵࣥ(RulePreset var1) {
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

    public Double ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    void ㅤࣦࣵࣥ(Double var1) {
        this.ㅤ࣭ࣩࣶ = var1;
    }

    public String ㅤࣺ࣬ࣾ(Double var1) {
        return var1.toString();
    }

    public Double ㅤࣦࣵࣥ(String var1) {
        double var2;
        if ((var2 = Double.parseDouble(var1.trim())) >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ) {
            return var2;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    Double ㅤࣦࣵࣥ(Object var1) {
        double var2;
        if (var1 instanceof Double) {
            Double var4;
            var2 = var4 = (Double)var1;
        } else {
            if (!(var1 instanceof Float)) {
                return null;
            }

            Float var5;
            var2 = (var5 = (Float)var1).floatValue();
        }

        return var2 >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ ? var2 : null;
    }

    @Override
    public String ㅤ࣯ࣴ࣪() {
        return BigDecimal.valueOf(this.ㅤࣦࣵࣥ).stripTrailingZeros().toPlainString() + " ~ " + BigDecimal.valueOf(this.ㅤࣺ࣬ࣾ).stripTrailingZeros().toPlainString();
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<DoubleRule, DoubleRule.ㅤࣩࣸࣻ> {
        double ㅤࣹࣳࣷ;
        double ㅤࣲ࣯ࣣ;
        double ㅤࣲࣦࣻ;
        double ㅤ࣭ࣤࣳ = -1.7976931348623157E308;
        double ㅤࣰࣥࣳ = 1.7976931348623157E308;

        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        public DoubleRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1, double var3, double var5) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var3;
            this.ㅤࣲࣦࣻ = var5;
            return this;
        }

        public DoubleRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1, double var3) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var3;
            return this;
        }

        protected DoubleRule ㅤࣦࣵࣥ() {
            return new DoubleRule(this);
        }
    }
}
