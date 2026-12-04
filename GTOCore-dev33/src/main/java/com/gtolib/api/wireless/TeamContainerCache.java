package com.gtolib.api.wireless;

import com.gtolib.api.scope.TeamSignal;
import java.util.UUID;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;

public final class TeamContainerCache<T> {
    private final Function<UUID, T> ㅤࣦࣵࣥ;
    @Nullable
    private UUID ㅤࣺ࣬ࣾ;
    private int ㅤ࣮࣭ࣺ;
    @Nullable
    private T ㅤࣦࣨࣻ;

    public TeamContainerCache(Function<UUID, T> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    @Nullable
    public T ㅤࣦࣵࣥ(@Nullable UUID var1) {
        if (var1 == null) {
            return null;
        }

        Object var2 = this.ㅤࣦࣨࣻ;
        return (T)(this.ㅤࣦࣨࣻ == null || this.ㅤ࣮࣭ࣺ != TeamSignal.ㅤࣦࣨࣻ() || var1 != this.ㅤࣺ࣬ࣾ && !var1.equals(this.ㅤࣺ࣬ࣾ) ? this.ㅤࣺ࣬ࣾ(var1) : var2);
    }

    private T ㅤࣺ࣬ࣾ(UUID var1) {
        this.ㅤ࣮࣭ࣺ = TeamSignal.ㅤࣦࣨࣻ();
        this.ㅤࣺ࣬ࣾ = var1;
        Object var2 = this.ㅤࣦࣵࣥ.apply(var1);
        this.ㅤࣦࣨࣻ = (T)var2;
        return (T)var2;
    }
}
