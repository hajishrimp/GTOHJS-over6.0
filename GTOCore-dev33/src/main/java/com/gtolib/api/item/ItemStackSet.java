package com.gtolib.api.item;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKeyObjectMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class ItemStackSet implements Set<ItemStack> {
    private final AEKeyObjectMap<AEItemKey, ItemStack> ㅤࣦࣵࣥ = new AEKeyObjectMap();

    @Override
    public int size() {
        return this.ㅤࣦࣵࣥ.size();
    }

    @Override
    public boolean isEmpty() {
        return this.ㅤࣦࣵࣥ.isEmpty();
    }

    @Override
    public boolean contains(Object var1) {
        return var1 instanceof ItemStack var2 ? this.ㅤࣦࣵࣥ.containsKey(AEItemKey.of(var2)) : false;
    }

    @NotNull
    @Override
    public Iterator<ItemStack> iterator() {
        return this.ㅤࣦࣵࣥ.values().iterator();
    }

    @NotNull
    @Override
    public Object[] toArray() {
        return this.ㅤࣦࣵࣥ.values().toArray();
    }

    @NotNull
    @Override
    public <T> T[] toArray(@NotNull T[] var1) {
        return (T[])this.ㅤࣦࣵࣥ.values().toArray(var1);
    }

    public boolean add(ItemStack var1) {
        if (var1.isEmpty()) {
            return false;
        }

        AEItemKey var2 = AEItemKey.of(var1);
        ItemStack var3;
        if ((var3 = (ItemStack)this.ㅤࣦࣵࣥ.get(var2)) == null) {
            var3 = var1.copy();
            this.ㅤࣦࣵࣥ.put(var2, var3);
        } else {
            var3.setCount(var3.getCount() + var1.getCount());
        }

        return true;
    }

    @Override
    public boolean remove(Object var1) {
        return false;
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> var1) {
        return false;
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends ItemStack> var1) {
        var1.forEach(this::add);
        return true;
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> var1) {
        return false;
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> var1) {
        return false;
    }

    @Override
    public void clear() {
        this.ㅤࣦࣵࣥ.clear();
    }
}
