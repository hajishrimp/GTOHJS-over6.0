package com.gtolib.emi;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.AEConfig;
import appeng.integration.modules.emi.EmiStackHelper;
import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.common.IClientRepo;
import dev.emi.emi.api.recipe.EmiPlayerInventory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public final class PatternTerminalEmiInventory {
    private PatternTerminalEmiInventory() {
    }

    public static EmiPlayerInventory of(AEBaseMenu var0, @Nullable IClientRepo var1) {
        List var2 = var0.getSlots(SlotSemantics.PLAYER_HOTBAR);
        List var8 = var0.getSlots(SlotSemantics.PLAYER_INVENTORY);
        boolean var3 = var1 != null && AEConfig.instance().isExposeNetworkInventoryExternal();
        ObjectArrayList var4 = new ObjectArrayList(var2.size() + var8.size());
        Iterator var13 = var2.iterator();

        while (var13.hasNext()) {
            Slot var5;
            if (!(var5 = (Slot)var13.next()).getItem().isEmpty()) {
                var4.add(EmiStack.of(var5.getItem()));
            }
        }

        Iterator var14 = var8.iterator();

        while (var14.hasNext()) {
            Slot var16;
            if (!(var16 = (Slot)var14.next()).getItem().isEmpty()) {
                var4.add(EmiStack.of(var16.getItem()));
            }
        }

        if (!var3) {
            return new EmiPlayerInventory(var4);
        }

        ObjectArrayList var15 = new ObjectArrayList(var4.size() + var1.getAllEntries().size());
        ObjectListIterator var17 = var4.iterator();

        while (var17.hasNext()) {
            EmiStack var9 = (EmiStack)var17.next();
            var15.add(var9.copy());
        }

        Iterator var18 = var1.getAllEntries().iterator();

        while (var18.hasNext()) {
            GridInventoryEntry var10;
            AEKey var12 = (var10 = (GridInventoryEntry)var18.next()).getWhat();
            long var6 = Math.max(var10.getStoredAmount(), var10.getRequestableAmount());
            EmiStack var11;
            if (var12 != null && var6 > 0L && (var11 = EmiStackHelper.toEmiStack(new GenericStack(var12, var6))) != null) {
                var15.add(var11);
            }
        }

        return new PatternTerminalEmiInventory.ㅤࣩࣸࣻ(var15, var4);
    }

    static final class ㅤࣩࣸࣻ extends EmiPlayerInventory {
        private final List<EmiStack> ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(List<EmiStack> var1, List<EmiStack> var2) {
            super(var1);
            this.ㅤࣦࣵࣥ = var2;
        }

        public List<EmiIngredient> getCraftables() {
            return new EmiPlayerInventory(this.ㅤࣦࣵࣥ).getCraftables();
        }
    }
}
