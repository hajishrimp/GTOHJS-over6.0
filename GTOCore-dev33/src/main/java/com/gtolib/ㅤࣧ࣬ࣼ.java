package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.integration.modules.emi.EmiStackHelper;
import com.gtolib.api.machine.impl.CraftingStationMachine;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIContainer;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣧ࣬ࣼ {
    @Nullable
    private static KeyCounter ㅤࣦࣵࣥ;
    private static ObjectArrayList<EmiStack> ㅤࣺ࣬ࣾ = new ObjectArrayList(0);

    private ㅤࣧ࣬ࣼ() {
    }

    public static void ㅤࣦࣵࣥ(EmiPlayerInventory var0) {
        AbstractContainerScreen var1;
        if ((var1 = EmiApi.getHandledScreen()) != null) {
            AbstractContainerMenu var4;
            if ((var4 = var1.getMenu()) instanceof ModularUIContainer) {
                ModularUIContainer var5 = (ModularUIContainer)var4;
                IUIHolder var2;
                if ((var2 = var5.getModularUI().holder) instanceof CraftingStationMachine) {
                    CraftingStationMachine var6 = (CraftingStationMachine)var2;
                    Map var8 = var0.inventory;
                    ObjectListIterator var3 = ㅤࣦࣵࣥ(var6.ㅤ࣯ࣴ࣪()).iterator();

                    while (var3.hasNext()) {
                        EmiStack var7 = (EmiStack)var3.next();
                        var8.merge(var7, var7, (var0x, var1x) -> var0x.copy().setAmount(var0x.getAmount() + var1x.getAmount()));
                    }
                }
            }
        }
    }

    @NotNull
    private static ObjectArrayList<EmiStack> ㅤࣦࣵࣥ(@NotNull KeyCounter var0) {
        if (var0 == ㅤࣦࣵࣥ) {
            return ㅤࣺ࣬ࣾ;
        }

        ObjectArrayList var1 = new ObjectArrayList(var0.size());
        Iterator var2 = var0.iterator();

        while (var2.hasNext()) {
            Entry var3;
            AEKey var4 = (AEKey)(var3 = (Entry)var2.next()).getKey();
            long var5 = var3.getLongValue();
            EmiStack var7;
            if (var4 != null && var5 > 0L && (var7 = EmiStackHelper.toEmiStack(new GenericStack(var4, var5))) != null && !var7.isEmpty()) {
                var1.add(var7);
            }
        }

        ㅤࣦࣵࣥ = var0;
        ㅤࣺ࣬ࣾ = var1;
        return var1;
    }
}
