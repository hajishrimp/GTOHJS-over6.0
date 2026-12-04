package com.gtolib;

import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.Scope.Trigger;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Objects;
import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦ࣮ࣽ {
    static final int ㅤࣦࣵࣥ = 4;
    private final Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤࣺ࣬ࣾ = new Int2ObjectOpenHashMap();
    private final Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤ࣮࣭ࣺ = new Int2ObjectOpenHashMap();
    private final Consumer<Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ>> ㅤࣦࣨࣻ;
    private final Trigger ㅤ࣯ࣴ࣪;

    public ㅤࣦ࣮ࣽ(Scope var1, Consumer<Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ>> var2) {
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var1.trigger(4, this::ㅤࣦࣵࣥ);
    }

    void ㅤࣦࣵࣥ(int var1, @Nullable ㅤ࣬ࣷࣾ var2) {
        if (var2 != null) {
            if (Objects.equals(this.ㅤࣺ࣬ࣾ.get(var1), var2)) {
                this.ㅤ࣮࣭ࣺ.remove(var1);
            } else {
                this.ㅤ࣮࣭ࣺ.put(var1, var2);
                this.ㅤ࣯ࣴ࣪.fire();
            }
        }
    }

    void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣺ࣬ࣾ.remove(var1);
        this.ㅤ࣮࣭ࣺ.remove(var1);
    }

    @Nullable
    ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(int var1) {
        return (ㅤ࣬ࣷࣾ)this.ㅤࣺ࣬ࣾ.get(var1);
    }

    public void ㅤࣦࣵࣥ() {
        if (!this.ㅤ࣮࣭ࣺ.isEmpty()) {
            this.ㅤࣺ࣬ࣾ.putAll(this.ㅤ࣮࣭ࣺ);
            this.ㅤࣦࣨࣻ.accept(this.ㅤ࣮࣭ࣺ);
            this.ㅤ࣮࣭ࣺ.clear();
        }
    }

    Int2ObjectOpenHashMap<ㅤ࣬ࣷࣾ> ㅤࣺ࣬ࣾ() {
        Int2ObjectOpenHashMap var1;
        (var1 = this.ㅤࣺ࣬ࣾ.clone()).putAll(this.ㅤ࣮࣭ࣺ);
        return var1;
    }
}
