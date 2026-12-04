package com.gtolib;

import com.gtolib.api.rule.RuleGroup;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.api.rule.RuleRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public abstract class ㅤࣣ࣫ࣳ<T> {
    public final String ㅤ࣮࣭ࣺ;
    public final RuleGroup ㅤࣦࣨࣻ;
    public final ㅤࣴࣧࣼ ㅤ࣯ࣴ࣪;
    public final List<ㅤࣴࣧࣼ> ㅤࣱࣳࣥ;
    @Nullable
    public final ㅤࣴࣧࣼ ㅤࣥࣼࣷ;
    public final List<ㅤࣴࣧࣼ> ㅤࣹࣳࣷ;
    private final boolean ㅤࣦࣵࣥ;
    public int ㅤࣲ࣯ࣣ = -1;

    protected ㅤࣣ࣫ࣳ(ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<?, ?> var1) {
        this.ㅤ࣮࣭ࣺ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣦࣨࣻ = var1.ㅤࣺ࣬ࣾ;
        this.ㅤ࣯ࣴ࣪ = var1.ㅤ࣮࣭ࣺ;
        this.ㅤࣱࣳࣥ = List.copyOf(var1.ㅤࣦࣨࣻ);
        this.ㅤࣥࣼࣷ = var1.ㅤ࣯ࣴ࣪;
        this.ㅤࣹࣳࣷ = List.copyOf(var1.ㅤࣱࣳࣥ);
        this.ㅤࣦࣵࣥ = var1.ㅤࣥࣼࣷ;
    }

    public abstract ㅤࣩ࣮ࣼ ㅤࣺ࣬ࣾ();

    public abstract T ㅤࣺ࣬ࣾ(RulePreset var1);

    public abstract T ㅤࣦࣨࣻ();

    abstract void ㅤ࣯ࣴ࣪(T var1);

    public abstract String ㅤࣦࣨࣻ(T var1);

    public abstract T ㅤࣺ࣬ࣾ(String var1);

    @Nullable
    abstract T ㅤ࣮࣭ࣺ(Object var1);

    public MutableComponent ㅤࣺ࣬ࣾ(T var1) {
        return Component.literal(this.ㅤࣦࣨࣻ((T)var1));
    }

    @Nullable
    public String ㅤ࣯ࣴ࣪() {
        return null;
    }

    public final boolean ㅤࣱࣳࣥ() {
        Object var1;
        return !Objects.equals(var1 = this.ㅤࣺ࣬ࣾ(RulePreset.EASY), this.ㅤࣺ࣬ࣾ(RulePreset.NORMAL)) || !Objects.equals(var1, this.ㅤࣺ࣬ࣾ(RulePreset.EXPERT));
    }

    public final boolean ㅤ࣮࣭ࣺ(RulePreset var1) {
        return this.ㅤࣦࣵࣥ || var1.ㅤࣦࣵࣥ();
    }

    public final int ㅤࣥࣼࣷ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public final void ㅤࣱࣳࣥ(Object var1) {
        this.ㅤ࣯ࣴ࣪((T)var1);
    }

    public final String ㅤࣥࣼࣷ(Object var1) {
        return this.ㅤࣦࣨࣻ((T)var1);
    }

    public final MutableComponent ㅤࣹࣳࣷ(Object var1) {
        return this.ㅤࣺ࣬ࣾ((T)var1);
    }

    public final MutableComponent ㅤࣹࣳࣷ() {
        return this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
    }

    @Override
    public String toString() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public abstract static class ㅤࣩࣸࣻ<R extends ㅤࣣ࣫ࣳ<?>, B extends ㅤࣣ࣫ࣳ.ㅤࣩࣸࣻ<R, B>> {
        final String ㅤࣦࣵࣥ;
        RuleGroup ㅤࣺ࣬ࣾ;
        ㅤࣴࣧࣼ ㅤ࣮࣭ࣺ;
        final List<ㅤࣴࣧࣼ> ㅤࣦࣨࣻ = new ArrayList<>();
        ㅤࣴࣧࣼ ㅤ࣯ࣴ࣪;
        final List<ㅤࣴࣧࣼ> ㅤࣱࣳࣥ = new ArrayList<>();
        boolean ㅤࣥࣼࣷ;

        protected ㅤࣩࣸࣻ(String var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public B ㅤࣦࣵࣥ(RuleGroup var1) {
            this.ㅤࣺ࣬ࣾ = var1;
            return (B)this;
        }

        public B ㅤࣦࣵࣥ(String var1, String var2, String var3) {
            this.ㅤ࣮࣭ࣺ = RuleRegistry.ㅤࣦࣵࣥ(var1, var2, var3);
            return (B)this;
        }

        public B ㅤࣺ࣬ࣾ(String var1, String var2, String var3) {
            this.ㅤࣦࣨࣻ.add(RuleRegistry.ㅤࣦࣵࣥ(var1, var2, var3));
            return (B)this;
        }

        public B ㅤ࣮࣭ࣺ(String var1, String var2, String var3) {
            this.ㅤ࣯ࣴ࣪ = RuleRegistry.ㅤࣦࣵࣥ(var1, var2, var3);
            return (B)this;
        }

        public B ㅤࣦࣨࣻ(String var1, String var2, String var3) {
            this.ㅤࣱࣳࣥ.add(RuleRegistry.ㅤࣦࣵࣥ(var1, var2, var3));
            return (B)this;
        }

        public B ㅤ࣮࣭ࣺ() {
            this.ㅤࣥࣼࣷ = true;
            return (B)this;
        }

        protected abstract R ㅤࣺ࣬ࣾ();

        public final R ㅤࣦࣨࣻ() {
            Objects.requireNonNull(this.ㅤࣺ࣬ࣾ, this.ㅤࣦࣵࣥ);
            Objects.requireNonNull(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣵࣥ);
            ㅤࣣ࣫ࣳ var1;
            RuleRegistry.ㅤࣦࣵࣥ(var1 = this.ㅤࣺ࣬ࣾ());
            return (R)var1;
        }
    }
}
