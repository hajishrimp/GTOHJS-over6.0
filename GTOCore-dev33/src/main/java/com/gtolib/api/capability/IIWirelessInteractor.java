package com.gtolib.api.capability;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.scope.TeamSignal;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.suried.gtoutils.level.LevelStore;
import com.suried.gtoutils.schedule.Scope;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceSet;
import it.unimi.dsi.fastutil.objects.ReferenceSets;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IIWirelessInteractor<T> {
    @Nullable
    Level getLevel();

    UUID getOwnerUUID();

    IIWirelessInteractor.NetCache<T> getNetCache();

    Class<T> getProviderClass();

    boolean testMachine(T var1);

    boolean firstTestMachine(T var1);

    default boolean cacheMiss() {
        return false;
    }

    default boolean testUUID(T var1) {
        UUID var2;
        return (var2 = TeamUtil.getTeamUUID(this.getOwnerUUID())) != null
            && var2.equals(TeamUtil.getTeamUUID(((IIWirelessInteractor.IWirelessProvider)var1).getOwnerUUID()));
    }

    default void removeNetMachineCache() {
        this.getNetCache().ㅤࣺ࣬ࣾ();
    }

    default Level getTargetLevel() {
        return this.getLevel();
    }

    @Nullable
    default T getNetMachine() {
        IIWirelessInteractor.NetCache var1;
        Object var2;
        if ((var2 = (var1 = this.getNetCache()).ㅤࣦࣵࣥ()) == null) {
            return IIWirelessInteractor.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(this, var1);
        }

        if (!((IIWirelessInteractor.IWirelessProvider)var2).isRemoved() && this.testMachine((T)var2)) {
            return (T)var2;
        }

        this.removeNetMachineCache();
        return null;
    }

    static <T> ReferenceSet<T> getMachineNet(Level var0, Class<T> var1) {
        Reference2ReferenceOpenHashMap var2;
        if ((var2 = (Reference2ReferenceOpenHashMap)IIWirelessInteractor.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ.getIfPresent(var0)) == null) {
            return ReferenceSets.emptySet();
        }

        IIWirelessInteractor.ㅤ࣯ࣩࣥ var3;
        return (ReferenceSet<T>)((var3 = (IIWirelessInteractor.ㅤ࣯ࣩࣥ)var2.get(var1)) == null ? ReferenceSets.emptySet() : var3);
    }

    static void addToNet(@NotNull Object var0, Class<?> var1) {
        IIWirelessInteractor.IWirelessProvider var2;
        if (!(var2 = (IIWirelessInteractor.IWirelessProvider)var0).isRemote()) {
            Level var3;
            if ((var3 = var2.getLevel()) != null) {
                IIWirelessInteractor.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var3, var0, var1);
            }
        }
    }

    static void removeFromNet(@NotNull Object var0, Class<?> var1) {
        IIWirelessInteractor.IWirelessProvider var2;
        if (!(var2 = (IIWirelessInteractor.IWirelessProvider)var0).isRemote()) {
            Level var3;
            if ((var3 = var2.getLevel()) != null) {
                IIWirelessInteractor.ㅤࣩࣶࣤ.ㅤࣺ࣬ࣾ(var3, var0, var1);
            }
        }
    }

    static void touch(@NotNull Object var0, Class<?> var1) {
        IIWirelessInteractor.IWirelessProvider var2;
        if (!(var2 = (IIWirelessInteractor.IWirelessProvider)var0).isRemote()) {
            Level var3;
            if ((var3 = var2.getLevel()) != null) {
                IIWirelessInteractor.ㅤࣩࣶࣤ.ㅤ࣮࣭ࣺ(var3, var0, var1);
            }
        }
    }

    static <M extends MetaMachine> void provide(Scope var0, Class<? super M> var1, M var2, BooleanSupplier var3) {
        var0.effectWhile(var3, () -> addToNet(var2, var1), () -> removeFromNet(var2, var1));
    }

    interface IWirelessProvider {
        boolean isRemoved();

        boolean isRemote();

        Level getLevel();

        UUID getOwnerUUID();
    }

    final class NetCache<T> {
        @Nullable
        private final Consumer<? super T> ㅤࣦࣵࣥ;
        @Nullable
        private T ㅤࣺ࣬ࣾ;
        private int ㅤ࣮࣭ࣺ;
        private int ㅤࣦࣨࣻ;
        @Nullable
        private UUID ㅤ࣯ࣴ࣪;

        public NetCache() {
            this(null);
        }

        public NetCache(@Nullable Consumer<? super T> var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        @Nullable
        public T ㅤࣦࣵࣥ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        public void ㅤࣦࣵࣥ(@Nullable T var1) {
            this.ㅤࣺ࣬ࣾ = (T)var1;
            this.ㅤ࣮࣭ࣺ = 0;
            if (this.ㅤࣦࣵࣥ != null) {
                this.ㅤࣦࣵࣥ.accept((T)var1);
            }
        }

        public void ㅤࣺ࣬ࣾ() {
            this.ㅤࣦࣵࣥ(null);
        }

        public void ㅤ࣮࣭ࣺ() {
            this.ㅤ࣮࣭ࣺ = 0;
        }

        boolean ㅤࣦࣵࣥ(int var1, int var2, @Nullable UUID var3) {
            return this.ㅤ࣮࣭ࣺ == var1 && this.ㅤࣦࣨࣻ == var2 && Objects.equals(this.ㅤ࣯ࣴ࣪, var3);
        }

        void ㅤࣺ࣬ࣾ(int var1, int var2, @Nullable UUID var3) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣦࣨࣻ = var2;
            this.ㅤ࣯ࣴ࣪ = var3;
        }
    }

    final class ㅤࣩࣶࣤ {
        static final LevelStore<Reference2ReferenceOpenHashMap<Class<?>, IIWirelessInteractor.ㅤ࣯ࣩࣥ<?>>> ㅤࣦࣵࣥ = LevelStore.create(
            Reference2ReferenceOpenHashMap::new
        );
        private static int ㅤࣺ࣬ࣾ;

        private ㅤࣩࣶࣤ() {
        }

        static void ㅤࣦࣵࣥ(Level var0, Object var1, Class<?> var2) {
            IIWirelessInteractor.ㅤ࣯ࣩࣥ var3;
            Reference2ReferenceOpenHashMap var4;
            if ((var3 = (IIWirelessInteractor.ㅤ࣯ࣩࣥ)(var4 = (Reference2ReferenceOpenHashMap)ㅤࣦࣵࣥ.get(var0)).get(var2)) == null) {
                var4.put(var2, var3 = new IIWirelessInteractor.ㅤ࣯ࣩࣥ());
            }

            if (var3.add(var1)) {
                var3.ㅤࣦࣵࣥ = ++ㅤࣺ࣬ࣾ;
            }
        }

        static void ㅤࣺ࣬ࣾ(Level var0, Object var1, Class<?> var2) {
            Reference2ReferenceOpenHashMap var3;
            if ((var3 = (Reference2ReferenceOpenHashMap)ㅤࣦࣵࣥ.getIfPresent(var0)) != null) {
                IIWirelessInteractor.ㅤ࣯ࣩࣥ var4;
                if ((var4 = (IIWirelessInteractor.ㅤ࣯ࣩࣥ)var3.get(var2)) != null && var4.remove(var1)) {
                    var4.ㅤࣦࣵࣥ = ++ㅤࣺ࣬ࣾ;
                }
            }
        }

        static void ㅤ࣮࣭ࣺ(Level var0, Object var1, Class<?> var2) {
            Reference2ReferenceOpenHashMap var3;
            if ((var3 = (Reference2ReferenceOpenHashMap)ㅤࣦࣵࣥ.getIfPresent(var0)) != null) {
                IIWirelessInteractor.ㅤ࣯ࣩࣥ var4;
                if ((var4 = (IIWirelessInteractor.ㅤ࣯ࣩࣥ)var3.get(var2)) != null && var4.contains(var1)) {
                    var4.ㅤࣦࣵࣥ = ++ㅤࣺ࣬ࣾ;
                }
            }
        }
    }

    final class ㅤ࣯ࣩࣥ<T> extends ReferenceOpenHashSet<T> {
        int ㅤࣦࣵࣥ;

        public int ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣵࣥ;
        }
    }

    final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        @Nullable
        static <T> T ㅤࣦࣵࣥ(IIWirelessInteractor<T> var0, IIWirelessInteractor.NetCache<T> var1) {
            Level var2;
            if ((var2 = var0.getTargetLevel()) == null) {
                return null;
            }

            ReferenceSet var8;
            if ((var8 = IIWirelessInteractor.getMachineNet(var2, var0.getProviderClass())).isEmpty()) {
                return null;
            }

            boolean var3 = var0.cacheMiss();
            int var4 = 0;
            int var5 = 0;
            UUID var6 = null;
            if (var3) {
                var4 = ((IIWirelessInteractor.ㅤ࣯ࣩࣥ)var8).ㅤࣦࣵࣥ;
                var5 = TeamSignal.ㅤࣦࣨࣻ();
                var6 = var0.getOwnerUUID();
                if (var1.ㅤࣦࣵࣥ(var4, var5, var6)) {
                    return null;
                }
            }

            ObjectIterator var9 = var8.iterator();

            while (var9.hasNext()) {
                Object var7;
                if (!((IIWirelessInteractor.IWirelessProvider)(var7 = var9.next())).isRemoved() && var0.firstTestMachine(var7)) {
                    var1.ㅤࣦࣵࣥ(var7);
                    return (T)var7;
                }
            }

            if (var3) {
                var1.ㅤࣺ࣬ࣾ(var4, var5, var6);
            }

            return null;
        }
    }
}
