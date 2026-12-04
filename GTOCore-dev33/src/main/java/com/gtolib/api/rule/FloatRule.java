package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import java.math.BigDecimal;
import org.jetbrains.annotations.Nullable;

public final class FloatRule extends ㅤࣣ࣫ࣳ<Float> {
    private final float ㅤࣲࣦࣻ;
    private final float ㅤ࣭ࣤࣳ;
    private final float ㅤࣰࣥࣳ;
    public final float ㅤࣦࣵࣥ;
    public final float ㅤࣺ࣬ࣾ;
    private float ㅤ࣭ࣩࣶ;

    FloatRule(FloatRule.ㅤࣩࣸࣻ var1) {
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
            float var6;
            if (!((var6 = this.ㅤࣦࣵࣥ(var4)) >= this.ㅤࣦࣵࣥ) || !(var6 <= this.ㅤࣺ࣬ࣾ)) {
                throw new IllegalArgumentException(this.ㅤ࣮࣭ࣺ + " default out of range");
            }
        }
    }

    public float ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.FLOAT;
    }

    public Float ㅤࣦࣵࣥ(RulePreset var1) {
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

    public Float ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    void ㅤࣦࣵࣥ(Float var1) {
        this.ㅤ࣭ࣩࣶ = var1;
    }

    public String ㅤࣺ࣬ࣾ(Float var1) {
        return var1.toString();
    }

    public Float ㅤࣦࣵࣥ(String var1) {
        float var2;
        if ((var2 = Float.parseFloat(var1.trim())) >= this.ㅤࣦࣵࣥ && var2 <= this.ㅤࣺ࣬ࣾ) {
            return var2;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    Float ㅤࣦࣵࣥ(Object var1) {
        float var3;
        if (var1 instanceof Float) {
            Float var2;
            var3 = var2 = (Float)var1;
        } else {
            if (!(var1 instanceof Double)) {
                return null;
            }

            Double var4;
            var3 = (var4 = (Double)var1).floatValue();
        }

        return var3 >= this.ㅤࣦࣵࣥ && var3 <= this.ㅤࣺ࣬ࣾ ? var3 : null;
    }

    @Override
    public String ㅤ࣯ࣴ࣪() {
        return new BigDecimal(Float.toString(this.ㅤࣦࣵࣥ)).stripTrailingZeros().toPlainString()
            + " ~ "
            + new BigDecimal(Float.toString(this.ㅤࣺ࣬ࣾ)).stripTrailingZeros().toPlainString();
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<FloatRule, FloatRule.ㅤࣩࣸࣻ> {
        float ㅤࣹࣳࣷ;
        float ㅤࣲ࣯ࣣ;
        float ㅤࣲࣦࣻ;
        float ㅤ࣭ࣤࣳ = -3.4028235E38F;
        float ㅤࣰࣥࣳ = 3.4028235E38F;

        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        public FloatRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(float var1, float var2, float var3) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var2;
            this.ㅤࣲࣦࣻ = var3;
            return this;
        }

        public FloatRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(float var1, float var2) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var2;
            return this;
        }

        protected FloatRule ㅤࣦࣵࣥ() {
            return new FloatRule(this);
        }
    }
}
