package com.gtolib.api.player;

import com.gtolib.ㅤࣺࣩࣻ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Objects;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class OrganEffect {
    static final Object[] ㅤࣦࣵࣥ = new Object[0];
    private static final OrganEffect.ㅤ࣯ࣩࣥ[] ㅤࣺ࣬ࣾ = new OrganEffect.ㅤ࣯ࣩࣥ[0];
    static final ObjectArrayList<OrganEffect> ㅤ࣮࣭ࣺ;
    private static final ObjectList<OrganEffect> ㅤࣦࣨࣻ = ObjectLists.unmodifiable(ㅤ࣮࣭ࣺ = new ObjectArrayList());
    final String ㅤ࣯ࣴ࣪;
    private final OrganScope ㅤࣱࣳࣥ;
    private final OrganTier ㅤࣥࣼࣷ;
    @Nullable
    private final String ㅤࣹࣳࣷ;
    private final Reference2ObjectOpenHashMap<OrganTier, Object[]> ㅤࣲ࣯ࣣ;
    @Nullable
    private final String ㅤࣲࣦࣻ;
    private final Object[] ㅤ࣭ࣤࣳ;
    private final OrganEffect.ㅤ࣯ࣩࣥ[] ㅤࣰࣥࣳ;
    @Nullable
    private final OrganEffect.ㅤࣩࣶࣤ ㅤ࣭ࣩࣶ;

    OrganEffect(OrganEffect.ㅤࣩࣸࣻ var1) {
        this.ㅤ࣯ࣴ࣪ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣱࣳࣥ = Objects.requireNonNull(var1.ㅤ࣮࣭ࣺ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣥࣼࣷ = Objects.requireNonNull(var1.ㅤࣦࣨࣻ, var1.ㅤࣦࣵࣥ);
        this.ㅤࣹࣳࣷ = var1.ㅤ࣯ࣴ࣪;
        this.ㅤࣲ࣯ࣣ = new Reference2ObjectOpenHashMap(OrganTier.all().size());
        ObjectListIterator var2 = OrganTier.all().iterator();

        while (var2.hasNext()) {
            OrganTier var3 = (OrganTier)var2.next();
            this.ㅤࣲ࣯ࣣ.put(var3, var1.ㅤࣱࣳࣥ.apply(var3));
        }

        this.ㅤࣲࣦࣻ = var1.ㅤࣥࣼࣷ;
        this.ㅤ࣭ࣤࣳ = var1.ㅤࣹࣳࣷ;
        this.ㅤࣰࣥࣳ = (OrganEffect.ㅤ࣯ࣩࣥ[])var1.ㅤࣺ࣬ࣾ.toArray(ㅤࣺ࣬ࣾ);
        this.ㅤ࣭ࣩࣶ = var1.ㅤࣲ࣯ࣣ;
    }

    public static OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0) {
        return new OrganEffect.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<OrganEffect> all() {
        return ㅤࣦࣨࣻ;
    }

    public boolean ㅤࣦࣵࣥ(OrganInventory var1) {
        return OrganTier.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ), this.ㅤࣥࣼࣷ);
    }

    @Nullable
    OrganTier ㅤࣺ࣬ࣾ(OrganInventory var1) {
        OrganTier var2;
        return OrganTier.ㅤࣦࣵࣥ(var2 = var1.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ), this.ㅤࣥࣼࣷ) ? var2 : null;
    }

    void ㅤࣦࣵࣥ(OrganTier var1, float[] var2) {
        OrganEffect.ㅤ࣯ࣩࣥ[] var3 = this.ㅤࣰࣥࣳ;
        int var4 = this.ㅤࣰࣥࣳ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            OrganEffect.ㅤ࣯ࣩࣥ var6;
            int var7 = (var6 = var3[var5]).stat.ㅤࣺ࣬ࣾ();
            var2[var7] = var6.stat.ㅤࣦࣵࣥ(var2[var7], var6.value.of(var1));
        }
    }

    void ㅤࣦࣵࣥ(ServerPlayer var1, PlayerData var2, OrganTier var3) {
        if (this.ㅤ࣭ࣩࣶ != null) {
            this.ㅤ࣭ࣩࣶ.run(var1, var2, var3);
        }
    }

    public Component ㅤࣦࣵࣥ(OrganTier var1) {
        return Component.translatable(Objects.requireNonNull(this.ㅤࣹࣳࣷ, this.ㅤ࣯ࣴ࣪), (Object[])this.ㅤࣲ࣯ࣣ.get(var1));
    }

    @Override
    public String toString() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public OrganScope ㅤ࣮࣭ࣺ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public OrganTier ㅤࣦࣨࣻ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Nullable
    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣹࣳࣷ;
    }

    @Nullable
    @Generated
    public String ㅤࣱࣳࣥ() {
        return this.ㅤࣲࣦࣻ;
    }

    @Generated
    public Object[] ㅤࣥࣼࣷ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @FunctionalInterface
    public interface ㅤ࣮ࣤ࣪ {
        float of(OrganTier var1);
    }

    @FunctionalInterface
    public interface ㅤࣩࣶࣤ {
        void run(ServerPlayer var1, PlayerData var2, OrganTier var3);
    }

    record ㅤ࣯ࣩࣥ(ㅤࣺࣩࣻ stat, OrganEffect.ㅤ࣮ࣤ࣪ value) {
        ㅤ࣯ࣩࣥ(ㅤࣺࣩࣻ stat, OrganEffect.ㅤ࣮ࣤ࣪ value) {
            this.stat = stat;
            this.value = value;
        }
    }

    public static final class ㅤࣩࣸࣻ {
        final String ㅤࣦࣵࣥ;
        final ObjectArrayList<OrganEffect.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = new ObjectArrayList();
        OrganScope ㅤ࣮࣭ࣺ;
        OrganTier ㅤࣦࣨࣻ;
        String ㅤ࣯ࣴ࣪;
        Function<OrganTier, Object[]> ㅤࣱࣳࣥ = var0 -> OrganEffect.ㅤࣦࣵࣥ;
        String ㅤࣥࣼࣷ;
        Object[] ㅤࣹࣳࣷ = OrganEffect.ㅤࣦࣵࣥ;
        OrganEffect.ㅤࣩࣶࣤ ㅤࣲ࣯ࣣ;

        ㅤࣩࣸࣻ(String var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganScope var1) {
            this.ㅤ࣮࣭ࣺ = var1;
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganTier var1) {
            this.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, Object... var2) {
            this.ㅤ࣯ࣴ࣪ = var1;
            this.ㅤࣱࣳࣥ = var1x -> var2;
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, Function<OrganTier, Object[]> var2) {
            this.ㅤ࣯ࣴ࣪ = var1;
            this.ㅤࣱࣳࣥ = var2;
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1, Object... var2) {
            this.ㅤࣥࣼࣷ = var1;
            this.ㅤࣹࣳࣷ = var2;
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣺࣩࣻ var1, OrganEffect.ㅤ࣮ࣤ࣪ var2) {
            this.ㅤࣺ࣬ࣾ.add(new OrganEffect.ㅤ࣯ࣩࣥ(var1, var2));
            return this;
        }

        public OrganEffect.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganEffect.ㅤࣩࣶࣤ var1) {
            this.ㅤࣲ࣯ࣣ = var1;
            return this;
        }

        public OrganEffect ㅤࣦࣵࣥ() {
            ObjectListIterator var1 = OrganEffect.ㅤ࣮࣭ࣺ.iterator();

            while (var1.hasNext()) {
                if (((OrganEffect)var1.next()).ㅤ࣯ࣴ࣪.equals(this.ㅤࣦࣵࣥ)) {
                    throw new IllegalStateException("Duplicate organ effect " + this.ㅤࣦࣵࣥ);
                }
            }

            OrganEffect var3 = new OrganEffect(this);
            OrganEffect.ㅤ࣮࣭ࣺ.add(var3);
            return var3;
        }
    }
}
