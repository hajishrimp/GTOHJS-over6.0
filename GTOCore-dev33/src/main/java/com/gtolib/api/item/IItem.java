package com.gtolib.api.item;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IItem {
    int @Nullable [] gtolib$getMapItem();

    void gtolib$setMapItem(int @NotNull [] var1);

    @NotNull
    ItemStack gtolib$getReadOnlyStack();

    void gtolib$setTips(TipSpec var1);

    @Nullable
    TipSpec gtolib$getTips();

    @Nullable
    FurnaceFuels.ㅤࣩࣸࣻ gtolib$getBurnTimes();

    void gtolib$setBurnTimes(FurnaceFuels.ㅤࣩࣸࣻ var1);
}
