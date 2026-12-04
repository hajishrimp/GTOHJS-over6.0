package com.gtolib.mixin.emi;

import appeng.api.stacks.AEKey;
import appeng.integration.modules.emi.EmiFavoriteKeyCache;
import appeng.integration.modules.jeirei.EncodingHelper;
import appeng.menu.me.common.GridInventoryEntry;
import com.gtolib.ㅤࣶࣾࣽ;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.Objects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(EncodingHelper.class)
public interface EncodingHelperAccesspr {
    @Accessor(value = "ENTRY_COMPARATOR", remap = false)
    static Comparator<GridInventoryEntry> entryComparator() {
        throw new AssertionError();
    }

    @Mixin(value = EncodingHelper.class, remap = false)
    abstract class EncodingHelperMixin {
        @ModifyVariable(method = "getIngredientPriorities", at = @At("HEAD"), argsOnly = true, index = 1, remap = false)
        private static Comparator<GridInventoryEntry> modifyComparator(Comparator<GridInventoryEntry> var0) {
            return Objects.equals(var0, EncodingHelperAccesspr.entryComparator()) ? ㅤࣶࣾࣽ.ㅤࣦࣵࣥ() : var0;
        }

        @ModifyExpressionValue(
            method = "getIngredientPriorities",
            at = @At(value = "INVOKE", target = "Lappeng/menu/me/common/IClientRepo;getAllEntries()Ljava/util/Collection;"),
            remap = false
        )
        private static Collection<GridInventoryEntry> modifyMEStorageEntriesForSorting(Collection<GridInventoryEntry> var0) {
            ObjectArrayList var1;
            if ((var1 = EmiFavoriteKeyCache.getKeys()).isEmpty()) {
                return var0;
            }

            ReferenceOpenHashSet var2;
            (var2 = new ReferenceOpenHashSet(var0.size() + var1.size())).addAll(var0);
            ObjectListIterator var3 = var1.iterator();

            while (var3.hasNext()) {
                AEKey var4 = (AEKey)var3.next();
                var2.add(new GridInventoryEntry(-1L, var4, 0L, 0L, false));
            }

            return var2;
        }
    }
}
