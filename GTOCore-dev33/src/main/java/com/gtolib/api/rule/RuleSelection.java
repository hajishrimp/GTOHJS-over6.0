package com.gtolib.api.rule;

import com.gtolib.ㅤࣣ࣫ࣳ;
import com.gtolib.ㅤࣱࣾ࣫;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import org.jetbrains.annotations.Nullable;

public final class RuleSelection {
    private RulePreset ㅤࣦࣵࣥ;
    private final Map<ㅤࣣ࣫ࣳ<?>, Object> ㅤࣺ࣬ࣾ = new LinkedHashMap<>();

    public RuleSelection(RulePreset var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public static RuleSelection ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0) {
        RuleSelection var1 = new RuleSelection(var0.ㅤࣦࣵࣥ());

        for (ㅤࣣ࣫ࣳ var3 : var0.ㅤࣺ࣬ࣾ()) {
            var1.ㅤࣺ࣬ࣾ.put(var3, var0.ㅤࣺ࣬ࣾ(var3));
        }

        return var1;
    }

    public RuleSelection ㅤࣦࣵࣥ() {
        RuleSelection var1;
        (var1 = new RuleSelection(this.ㅤࣦࣵࣥ)).ㅤࣺ࣬ࣾ.putAll(this.ㅤࣺ࣬ࣾ);
        return var1;
    }

    public RulePreset ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    public void ㅤࣦࣵࣥ(RulePreset var1) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ.entrySet().removeIf(var1x -> !var1x.getKey().ㅤ࣮࣭ࣺ(var1) || Objects.equals(var1x.getValue(), var1x.getKey().ㅤࣺ࣬ࣾ(var1)));
    }

    public <T> T ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var1) {
        Object var2;
        return (T)((var2 = this.ㅤࣺ࣬ࣾ.get(var1)) == null ? var1.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ) : var2);
    }

    public boolean ㅤࣺ࣬ࣾ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣺ࣬ࣾ.containsKey(var1);
    }

    public <T> void ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var1, T var2) {
        this.ㅤࣺ࣬ࣾ(var1, var2);
    }

    public void ㅤࣺ࣬ࣾ(ㅤࣣ࣫ࣳ<?> var1, Object var2) {
        if (!var1.ㅤ࣮࣭ࣺ(this.ㅤࣦࣵࣥ)) {
            throw new IllegalArgumentException(var1.ㅤ࣮࣭ࣺ + " follows the preset and cannot be changed");
        }

        if (Objects.equals(var2, var1.ㅤࣺ࣬ࣾ(this.ㅤࣦࣵࣥ))) {
            this.ㅤࣺ࣬ࣾ.remove(var1);
        } else {
            this.ㅤࣺ࣬ࣾ.put(var1, Objects.requireNonNull(var2));
        }
    }

    public void ㅤ࣮࣭ࣺ(ㅤࣣ࣫ࣳ<?> var1) {
        this.ㅤࣺ࣬ࣾ.remove(var1);
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣺ࣬ࣾ.clear();
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ.size();
    }

    @Nullable
    public Object ㅤࣦࣨࣻ(ㅤࣣ࣫ࣳ<?> var1) {
        return this.ㅤࣺ࣬ࣾ.get(var1);
    }

    public ㅤࣱࣾ࣫ ㅤ࣯ࣴ࣪() {
        ㅤࣱࣾ࣫ var1 = ㅤࣱࣾ࣫.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ);

        for (Entry var3 : this.ㅤࣺ࣬ࣾ.entrySet()) {
            var1 = ㅤࣦࣵࣥ(var1, (ㅤࣣ࣫ࣳ)var3.getKey(), var3.getValue());
        }

        return var1;
    }

    private static <T> ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0, ㅤࣣ࣫ࣳ<T> var1, Object var2) {
        return var0.ㅤࣦࣵࣥ(var1, var2);
    }

    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        } else {
            return var1 instanceof RuleSelection var2 ? this.ㅤࣦࣵࣥ == var2.ㅤࣦࣵࣥ && this.ㅤࣺ࣬ࣾ.equals(var2.ㅤࣺ࣬ࣾ) : false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * this.ㅤࣦࣵࣥ.hashCode() + this.ㅤࣺ࣬ࣾ.hashCode();
    }
}
