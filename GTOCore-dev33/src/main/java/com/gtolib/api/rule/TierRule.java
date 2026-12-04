package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public final class TierRule extends ㅤࣣ࣫ࣳ<RulePreset> {
    private RulePreset ㅤࣦࣵࣥ = RulePreset.NORMAL;

    TierRule(TierRule.ㅤࣩࣸࣻ var1) {
        super(var1);
    }

    public RulePreset ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ();
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣦࣵࣥ == RulePreset.EASY;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣦࣵࣥ == RulePreset.NORMAL;
    }

    public boolean ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ == RulePreset.EXPERT;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.TIER;
    }

    public RulePreset ㅤࣦࣵࣥ(RulePreset var1) {
        return var1.ㅤࣺ࣬ࣾ();
    }

    public RulePreset ㅤࣰࣥࣳ() {
        return this.ㅤࣦࣵࣥ;
    }

    void ㅤࣦࣨࣻ(RulePreset var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public String ㅤ࣯ࣴ࣪(RulePreset var1) {
        return var1.id;
    }

    public RulePreset ㅤࣦࣵࣥ(String var1) {
        RulePreset var2;
        if ((var2 = RulePreset.byId(var1.trim())) != null && !var2.ㅤࣦࣵࣥ()) {
            return var2;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    RulePreset ㅤࣦࣵࣥ(Object var1) {
        RulePreset var2;
        return var1 instanceof RulePreset && !(var2 = (RulePreset)var1).ㅤࣦࣵࣥ() ? var2 : null;
    }

    public MutableComponent ㅤࣱࣳࣥ(RulePreset var1) {
        return var1.ㅤ࣯ࣴ࣪();
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<TierRule, TierRule.ㅤࣩࣸࣻ> {
        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        protected TierRule ㅤࣦࣵࣥ() {
            return new TierRule(this);
        }
    }
}
