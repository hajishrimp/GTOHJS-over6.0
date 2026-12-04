package com.gtolib.utils;

import com.google.common.base.Equivalence;
import com.google.common.collect.Streams;
import com.gto.datasynclib.util.ItemStackHashStrategy;
import com.gtolib.api.network.NetworkPack;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;

public final class SortUtils {
    private static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerC2S("containerSort", (var0, var1) -> {
        AbstractContainerMenu var2;
        if ((var2 = var0.containerMenu) instanceof ModularUIContainer) {
            ModularUIContainer var3;
            ㅤࣦࣵࣥ(var3 = (ModularUIContainer)var2);
        }
    });
    private static final Equivalence<ItemStack> ㅤ࣮࣭ࣺ = new Equivalence<ItemStack>() {
        @ParametersAreNonnullByDefault
        protected boolean ㅤࣦࣵࣥ(ItemStack var1, ItemStack var2) {
            return ItemStackHashStrategy.ITEM_AND_TAG.equals(var1, var2);
        }

        protected int ㅤࣦࣵࣥ(@NotNull ItemStack var1) {
            return ItemStackHashStrategy.ITEM_AND_TAG.hashCode(var1);
        }
    };

    private static <T extends Collection<ItemStack>> T ㅤࣦࣵࣥ(Iterable<ItemStack> var0, Supplier<T> var1) {
        return Streams.stream(var0)
            .collect(Collectors.groupingBy(ㅤ࣮࣭ࣺ::wrap, LinkedHashMap::new, Collectors.toList()))
            .values()
            .stream()
            .flatMap(Collection::stream)
            .collect(Collectors.toCollection(var1));
    }

    private static List<ItemStack> ㅤࣦࣵࣥ(Iterable<ItemStack> var0) {
        var0 = ㅤࣦࣵࣥ(var0, ArrayList::new);
        ItemStackHandler var1 = new ItemStackHandler(var0.size());
        int var2 = 0;
        Iterator var5 = var0.iterator();

        while (var5.hasNext()) {
            ItemStack var3 = ((ItemStack)var5.next()).copy();

            while (!(var3 = var1.insertItem(var2, var3, false)).isEmpty()) {
                var2++;
            }
        }

        return IntStream.range(0, var1.getSlots())
            .<ItemStack>mapToObj(var1::getStackInSlot)
            .filter(var0x -> !var0x.isEmpty())
            .collect(Collectors.toCollection(ArrayList::new));
    }

    public static void sort() {
        ㅤࣺ࣬ࣾ.send();
    }

    public static void ㅤࣦࣵࣥ(ModularUIContainer var0) {
        List var1;
        List var6;
        (var1 = ㅤࣦࣵࣥ(() -> var0x.stream().<ItemStack>map(Slot::getItem).filter(var0xx -> !var0xx.isEmpty()).iterator()))
            .sort(Comparator.comparing(var0x -> RegistriesUtils.getIdLocation(var0x.getItem())));
        Iterator var2 = var6.iterator();

        for (ItemStack var4 : var1) {
            Slot var5 = null;

            while (var2.hasNext() && !(var5 = (Slot)var2.next()).mayPlace(var4)) {
            }

            if (var5 == null || !var5.mayPlace(var4)) {
                return;
            }
        }

        var6.forEach(var0x -> var0x.set(ItemStack.EMPTY));
        var2 = var6.iterator();

        for (ItemStack var9 : var1) {
            Slot var10 = null;

            while (var2.hasNext() && !(var10 = (Slot)var2.next()).mayPlace(var9)) {
            }

            assert var10 != null;
            var10.set(var9);
        }
    }
}
