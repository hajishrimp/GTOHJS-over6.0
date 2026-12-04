package com.gtolib;

import com.mojang.logging.LogUtils;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.Signal;
import com.suried.gtoutils.schedule.SharedPool.Pooled;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class ㅤ࣯ࣨࣳ<S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ> {
    static final int ㅤࣦࣵࣥ = 5;
    private static final Logger ㅤࣦࣨࣻ = LogUtils.getLogger();
    private final ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ<S> ㅤ࣯ࣴ࣪;
    private final ㅤࣷࣷࣧ ㅤࣱࣳࣥ;
    private final S ㅤࣥࣼࣷ;
    final Signal ㅤࣺ࣬ࣾ = new Signal();
    final Signal ㅤ࣮࣭ࣺ = new Signal();
    @Nullable
    private ㅤ࣬ࣷࣾ ㅤࣹࣳࣷ;
    private boolean ㅤࣲ࣯ࣣ;

    private ㅤ࣯ࣨࣳ(ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ<S> var1, ㅤࣷࣷࣧ var2, S var3) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
        this.ㅤࣥࣼࣷ = (S)var3;
    }

    static ㅤ࣯ࣨࣳ<?> ㅤࣦࣵࣥ(Pooled var0, ㅤ࣯ࣨࣳ.ㅤࣩࣸࣻ var1) {
        return ㅤࣦࣵࣥ(var0, var1.bound(), var1.params());
    }

    private static <S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ> ㅤ࣯ࣨࣳ<S> ㅤࣦࣵࣥ(Pooled var0, ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ<S> var1, ㅤࣷࣷࣧ var2) {
        Scope var3 = var0.scope();
        ㅤ࣯ࣨࣳ var5 = new ㅤ࣯ࣨࣳ<>(var1, var2, var1.source().ㅤࣦࣵࣥ(var3, var1.context(), var1.channel(), var2));
        int var4 = Math.max(5, var1.channel().period());
        var3.when(var0::demanded, var3x -> {
            var5.ㅤࣺ࣬ࣾ();
            var3x.repeat(Cadence.every(var4), var5::ㅤࣺ࣬ࣾ);
            Signal var4x;
            if ((var4x = var1.source().ㅤ࣮࣭ࣺ(var1.context(), var1.channel())) != null) {
                var3x.listen(var4x, var5::ㅤ࣮࣭ࣺ);
            }
        });
        return var5;
    }

    @Nullable
    public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    void ㅤࣺ࣬ࣾ() {
        ㅤ࣬ࣷࣾ var1;
        try {
            var1 = this.ㅤ࣯ࣴ࣪.source().ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪.context(), this.ㅤ࣯ࣴ࣪.channel(), this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ);
            if (this.ㅤࣲ࣯ࣣ) {
                this.ㅤࣲ࣯ࣣ = false;
            }
        } catch (RuntimeException var3) {
            var1 = null;
            this.ㅤࣦࣵࣥ("sample", var3);
        }

        if (!Objects.equals(var1, this.ㅤࣹࣳࣷ)) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣺ࣬ࣾ.emit();
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        ㅤ࣬ࣷࣾ var1 = this.ㅤࣹࣳࣷ;
        this.ㅤࣺ࣬ࣾ();
        if (!Objects.equals(var1, this.ㅤࣹࣳࣷ)) {
            this.ㅤ࣮࣭ࣺ.emit();
        }
    }

    public boolean ㅤࣦࣵࣥ(float var1, float var2) {
        try {
            var4 = this.ㅤ࣯ࣴ࣪.source().ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪.context(), this.ㅤ࣯ࣴ࣪.channel(), this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, var1, var2);
        } catch (RuntimeException var3) {
            var4 = false;
            this.ㅤࣦࣵࣥ("interact", var3);
        }

        if (var4) {
            this.ㅤࣺ࣬ࣾ();
        }

        return var4;
    }

    private void ㅤࣦࣵࣥ(String var1, RuntimeException var2) {
        if (!this.ㅤࣲ࣯ࣣ) {
            this.ㅤࣲ࣯ࣣ = true;
            ㅤࣦࣨࣻ.error("Monitor source {} channel {} failed to {}", new Object[]{this.ㅤ࣯ࣴ࣪.source().ㅤࣦࣵࣥ(), this.ㅤ࣯ࣴ࣪.channel().id(), var1, var2});
        }
    }

    public record ㅤࣩࣸࣻ(ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ<?> bound, ㅤࣷࣷࣧ params) {
        public ㅤࣩࣸࣻ(ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ<?> bound, ㅤࣷࣷࣧ params) {
            this.bound = bound;
            this.params = params;
        }
    }
}
