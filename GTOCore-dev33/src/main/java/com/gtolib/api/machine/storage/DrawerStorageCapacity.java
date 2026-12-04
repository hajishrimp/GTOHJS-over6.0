package com.gtolib.api.machine.storage;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gtolib.api.data.storage.CompartmentStorageRegistration;
import com.gtolib.api.data.storage.WoodenSuperStorageRegistration;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongMaps;
import it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import lombok.Generated;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public final class DrawerStorageCapacity {
    public static final int ㅤࣦࣵࣥ = 4;
    private final Reference2LongOpenHashMap<DrawerStorageCapacity.ㅤࣩࣸࣻ> ㅤࣺ࣬ࣾ = new Reference2LongOpenHashMap();
    private int ㅤ࣮࣭ࣺ;
    private int ㅤࣦࣨࣻ;
    private long ㅤ࣯ࣴ࣪;

    @Nullable
    public static DrawerStorageCapacity.ㅤࣩࣸࣻ get(Item var0) {
        return (DrawerStorageCapacity.ㅤࣩࣸࣻ)DrawerStorageCapacity.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.get(var0);
    }

    public void clear() {
        this.ㅤࣺ࣬ࣾ.clear();
        this.ㅤ࣮࣭ࣺ = 0;
        this.ㅤࣦࣨࣻ = 0;
        this.ㅤ࣯ࣴ࣪ = 0L;
    }

    public void add(DrawerStorageCapacity.ㅤࣩࣸࣻ var1, long var2) {
        if (var2 >= 1L) {
            this.ㅤࣺ࣬ࣾ.addTo(var1, var2);
            long var4 = Keys.multiply(4L, var2);
            if (var1.fluid()) {
                this.ㅤࣦࣨࣻ = Keys.saturatedInt(Keys.add(this.ㅤࣦࣨࣻ, var4));
            } else {
                this.ㅤ࣮࣭ࣺ = Keys.saturatedInt(Keys.add(this.ㅤ࣮࣭ࣺ, var4));
            }

            this.ㅤ࣯ࣴ࣪ = Keys.add(this.ㅤ࣯ࣴ࣪, var2);
        }
    }

    public long capacityOf(boolean var1, int var2, int var3) {
        if (var3 > 0 && var2 > 0) {
            double var4 = 0.0;
            ObjectIterator var6 = Reference2LongMaps.fastIterator(this.ㅤࣺ࣬ࣾ);

            while (var6.hasNext()) {
                Entry var7;
                DrawerStorageCapacity.ㅤࣩࣸࣻ var8;
                if ((var8 = (DrawerStorageCapacity.ㅤࣩࣸࣻ)(var7 = (Entry)var6.next()).getKey()).fluid() == var1) {
                    long var9 = var7.getLongValue();
                    var4 += (double)var8.capacity() * var9 * ㅤࣦࣵࣥ(var9, var3);
                }
            }

            double var11;
            return (var11 = var4 / var3 * var2) >= 9.223372036854776E18 ? 9223372036854775807L : (long)var11;
        } else {
            return 0L;
        }
    }

    public static double ㅤࣦࣵࣥ(long var0, int var2) {
        return Math.max(1.0, 2.0 * Math.sqrt((double)var0 / var2));
    }

    @Generated
    public int getItemTypes() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public int getFluidTypes() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public long getDrawerCount() {
        return this.ㅤ࣯ࣴ࣪;
    }

    static final class ㅤ࣯ࣩࣥ {
        static final Reference2ObjectOpenHashMap<Item, DrawerStorageCapacity.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = ㅤࣦࣵࣥ();

        private ㅤ࣯ࣩࣥ() {
        }

        private static Reference2ObjectOpenHashMap<Item, DrawerStorageCapacity.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ() {
            int var0 = 6 * CompartmentStorageRegistration.NORMAL_CHESTS.length + 6;
            Reference2ObjectOpenHashMap var2 = new Reference2ObjectOpenHashMap(var0);

            for (int var1 = 0; var1 < CompartmentStorageRegistration.NORMAL_CHESTS.length; var1++) {
                ㅤࣦࣵࣥ(
                    var2,
                    var1,
                    false,
                    false,
                    CompartmentStorageRegistration.NORMAL_CHESTS[var1],
                    CompartmentStorageRegistration.CHESTS[0][var1],
                    CompartmentStorageRegistration.CHESTS[1][var1]
                );
                ㅤࣦࣵࣥ(
                    var2,
                    var1,
                    true,
                    false,
                    CompartmentStorageRegistration.NORMAL_TANKS[var1],
                    CompartmentStorageRegistration.TANKS[0][var1],
                    CompartmentStorageRegistration.TANKS[1][var1]
                );
            }

            ㅤࣦࣵࣥ(
                var2,
                0,
                false,
                true,
                WoodenSuperStorageRegistration.CHEST,
                CompartmentStorageRegistration.WOODEN_CHEST_1X2,
                CompartmentStorageRegistration.WOODEN_CHEST_2X2
            );
            ㅤࣦࣵࣥ(
                var2,
                0,
                true,
                true,
                WoodenSuperStorageRegistration.TANK,
                CompartmentStorageRegistration.WOODEN_TANK_1X2,
                CompartmentStorageRegistration.WOODEN_TANK_2X2
            );
            return var2;
        }

        private static void ㅤࣦࣵࣥ(
            Reference2ObjectOpenHashMap<Item, DrawerStorageCapacity.ㅤࣩࣸࣻ> var0,
            int var1,
            boolean var2,
            boolean var3,
            @Nullable MachineDefinition var4,
            @Nullable MachineDefinition var5,
            @Nullable MachineDefinition var6
        ) {
            if (var4 != null) {
                long var7 = CompartmentStorageRegistration.ㅤࣦࣵࣥ(var1, var2, var3);
                var0.put(var4.asItem(), new DrawerStorageCapacity.ㅤࣩࣸࣻ(var2, var7));
                if (var5 != null) {
                    var0.put(var5.asItem(), new DrawerStorageCapacity.ㅤࣩࣸࣻ(var2, var7));
                }

                if (var6 != null) {
                    var0.put(var6.asItem(), new DrawerStorageCapacity.ㅤࣩࣸࣻ(var2, var7));
                }
            }
        }
    }

    public record ㅤࣩࣸࣻ(boolean fluid, long capacity) {
        public ㅤࣩࣸࣻ(boolean fluid, long capacity) {
            this.fluid = fluid;
            this.capacity = capacity;
        }
    }
}
