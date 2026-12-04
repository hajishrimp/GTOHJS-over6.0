package com.gtolib.api.adastra;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Objects;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class TravelSource {
    static final ObjectArrayList<TravelSource> ㅤ࣮࣭ࣺ;
    private static final ObjectList<TravelSource> ㅤࣦࣨࣻ = ObjectLists.unmodifiable(ㅤ࣮࣭ࣺ = new ObjectArrayList());
    static final Object2ObjectOpenHashMap<String, TravelSource> ㅤ࣯ࣴ࣪ = new Object2ObjectOpenHashMap();
    public static final TravelSource ROCKET = ㅤࣦࣵࣥ("rocket")
        .ㅤࣦࣵࣥ("\u706b\u7bad\u7b49\u7ea7\uff1aT%s", "Rocket tier: T%s")
        .ㅤࣦࣵࣥ("gtolib.travel_source.rocket")
        .ㅤࣦࣵࣥ();
    public static final TravelSource SPACE_ELEVATOR = ㅤࣦࣵࣥ("space_elevator")
        .ㅤࣦࣵࣥ("\u592a\u7a7a\u7535\u68af\uff1aT%s", "Space Elevator: T%s")
        .ㅤࣦࣵࣥ("gtolib.travel_source.space_elevator")
        .ㅤࣦࣵࣥ();
    private final String ㅤࣱࣳࣥ;
    private final String ㅤࣥࣼࣷ;
    private final String ㅤࣹࣳࣷ;
    private final String ㅤࣲ࣯ࣣ;

    TravelSource(TravelSource.ㅤࣩࣸࣻ var1) {
        this.ㅤࣱࣳࣥ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣥࣼࣷ = Objects.requireNonNull(var1.ㅤࣺ࣬ࣾ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣹࣳࣷ = Objects.requireNonNull(var1.ㅤ࣮࣭ࣺ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣲ࣯ࣣ = Objects.requireNonNull(var1.ㅤࣦࣨࣻ, var1.ㅤࣦࣵࣥ);
    }

    public static TravelSource.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0) {
        return new TravelSource.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<TravelSource> all() {
        return ㅤࣦࣨࣻ;
    }

    @Nullable
    public static TravelSource ㅤࣺ࣬ࣾ(String var0) {
        return (TravelSource)ㅤ࣯ࣴ࣪.get(var0);
    }

    @Override
    public String toString() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public String ㅤ࣮࣭ࣺ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Generated
    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public static final class ㅤࣩࣸࣻ {
        final String ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        String ㅤࣦࣨࣻ;

        ㅤࣩࣸࣻ(String var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public TravelSource.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2) {
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤ࣮࣭ࣺ = var2;
            return this;
        }

        public TravelSource.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
            this.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public TravelSource ㅤࣦࣵࣥ() {
            TravelSource var1 = new TravelSource(this);
            if (TravelSource.ㅤ࣯ࣴ࣪.putIfAbsent(this.ㅤࣦࣵࣥ, var1) != null) {
                throw new IllegalStateException("Duplicate travel source " + this.ㅤࣦࣵࣥ);
            }

            TravelSource.ㅤ࣮࣭ࣺ.add(var1);
            return var1;
        }
    }
}
