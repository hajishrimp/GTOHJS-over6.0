package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.GridSampler;
import com.suried.gtoutils.schedule.Scope;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣼࣨ {
    public static final int[] ㅤࣦࣵࣥ = new int[]{1, 60, 1200};
    public static final int ㅤࣺ࣬ࣾ = 60;
    private static final Map<ResourceLocation, ㅤࣰࣤࣻ<?>> ㅤ࣮࣭ࣺ = new LinkedHashMap<>();
    private static final Map<ResourceLocation, ㅤࣰࣤࣻ<?>> ㅤࣦࣨࣻ = new LinkedHashMap<>();

    private ㅤࣩࣼࣨ() {
    }

    public static Iterable<ㅤࣰࣤࣻ<?>> ㅤࣦࣵࣥ() {
        return ㅤ࣮࣭ࣺ.values();
    }

    @Nullable
    public static ㅤࣰࣤࣻ<?> ㅤࣦࣵࣥ(ResourceLocation var0) {
        return ㅤ࣮࣭ࣺ.get(var0);
    }

    @Nullable
    public static ㅤࣰࣤࣻ<?> ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var0, String var1) {
        return var0.ㅤࣦࣵࣥ() ? ㅤࣦࣵࣥ(var0.builtin()) : ㅤࣦࣵࣥ(var1);
    }

    @Nullable
    public static ㅤࣰࣤࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var0) {
        ㅤࣰࣤࣻ var1;
        return (var1 = ㅤࣦࣵࣥ(var0.source(), var0.channel())) == null ? null : var1.ㅤࣦࣵࣥ(var0.channel());
    }

    @Nullable
    public static ㅤࣰࣤࣻ<?> ㅤࣦࣵࣥ(String var0) {
        Iterator var1 = ㅤࣦࣨࣻ.values().iterator();

        while (var1.hasNext()) {
            ㅤࣰࣤࣻ var2;
            if ((var2 = (ㅤࣰࣤࣻ)var1.next()).ㅤࣦࣵࣥ(var0) != null) {
                return var2;
            }
        }

        return null;
    }

    public static <T extends ㅤࣰࣤࣻ<?>> T ㅤࣦࣵࣥ(T var0) {
        ㅤ࣮࣭ࣺ.put(var0.ㅤࣦࣵࣥ(), var0);
        return (T)var0;
    }

    public static <T extends ㅤࣰࣤࣻ<?>> T ㅤࣺ࣬ࣾ(T var0) {
        ㅤࣦࣨࣻ.put(var0.ㅤࣦࣵࣥ(), var0);
        return (T)var0;
    }

    public static final class ㅤࣩࣸࣻ implements ㅤࣰࣤࣻ.ㅤࣩࣶࣤ {
        public final ArrayList<BigInteger> ㅤࣺ࣬ࣾ = new ArrayList<>();
        public long ㅤ࣮࣭ࣺ = -9223372036854775808L;
        public long ㅤࣦࣨࣻ = -9223372036854775808L;
        @Nullable
        private GridSampler ㅤ࣯ࣴ࣪;

        public ㅤࣩࣸࣻ(Scope var1) {
            var1.onDispose(this::ㅤࣦࣵࣥ);
        }

        public void ㅤࣦࣵࣥ(BigInteger var1) {
            this.ㅤࣺ࣬ࣾ.add(var1);

            while (this.ㅤࣺ࣬ࣾ.size() > 60) {
                this.ㅤࣺ࣬ࣾ.remove(0);
            }
        }

        public GridSampler ㅤࣦࣵࣥ(EnergyAccount var1) {
            if (this.ㅤ࣯ࣴ࣪ == null || this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ() != var1) {
                this.ㅤࣦࣵࣥ();
                this.ㅤ࣯ࣴ࣪ = GridSampler.acquire(var1);
            }

            return this.ㅤ࣯ࣴ࣪;
        }

        public void ㅤࣦࣵࣥ() {
            if (this.ㅤ࣯ࣴ࣪ != null) {
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
            }

            this.ㅤ࣯ࣴ࣪ = null;
        }
    }
}
