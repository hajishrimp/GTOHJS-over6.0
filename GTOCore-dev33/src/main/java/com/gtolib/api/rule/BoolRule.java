package com.gtolib.api.rule;

import com.gtolib.ㅤࣩ࣮ࣼ;
import com.gtolib.ㅤࣣ࣫ࣳ;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public final class BoolRule extends ㅤࣣ࣫ࣳ<Boolean> {
    private final boolean ㅤࣦࣵࣥ;
    private final boolean ㅤࣺ࣬ࣾ;
    private final boolean ㅤࣲࣦࣻ;
    private boolean ㅤ࣭ࣤࣳ;

    BoolRule(BoolRule.ㅤࣩࣸࣻ var1) {
        super(var1);
        this.ㅤࣦࣵࣥ = var1.ㅤࣹࣳࣷ;
        this.ㅤࣺ࣬ࣾ = var1.ㅤࣲ࣯ࣣ;
        this.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ;
        this.ㅤ࣭ࣤࣳ = this.ㅤࣺ࣬ࣾ;
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Override
    public ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ() {
        return ㅤࣩ࣮ࣼ.BOOL;
    }

    public Boolean ㅤࣦࣵࣥ(RulePreset var1) {
        switch (var1) {
            case EASY:
                return this.ㅤࣦࣵࣥ;
            case NORMAL:
            case CUSTOM:
                return this.ㅤࣺ࣬ࣾ;
            case EXPERT:
                return this.ㅤࣲࣦࣻ;
            default:
                throw new MatchException(null, null);
        }
    }

    public Boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    void ㅤࣦࣵࣥ(Boolean var1) {
        this.ㅤ࣭ࣤࣳ = var1;
    }

    public String ㅤࣺ࣬ࣾ(Boolean var1) {
        return var1.toString();
    }

    public Boolean ㅤࣦࣵࣥ(String var1) {
        String var2;
        if ((var2 = var1.trim()).equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        } else if (var2.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        } else {
            throw new IllegalArgumentException(var1);
        }
    }

    @Nullable
    Boolean ㅤࣦࣵࣥ(Object var1) {
        Boolean var2;
        return var1 instanceof Boolean ? (var2 = (Boolean)var1) : null;
    }

    public MutableComponent ㅤ࣮࣭ࣺ(Boolean var1) {
        return Component.translatable(var1 ? "gtocore.rule.on" : "gtocore.rule.off");
    }

    public static final class ㅤࣩࣸࣻ extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<BoolRule, BoolRule.ㅤࣩࣸࣻ> {
        boolean ㅤࣹࣳࣷ;
        boolean ㅤࣲ࣯ࣣ;
        boolean ㅤࣲࣦࣻ;

        ㅤࣩࣸࣻ(String var1) {
            super(var1);
        }

        public BoolRule.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(boolean var1, boolean var2, boolean var3) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var2;
            this.ㅤࣲࣦࣻ = var3;
            return this;
        }

        protected BoolRule ㅤࣦࣵࣥ() {
            return new BoolRule(this);
        }
    }
}
