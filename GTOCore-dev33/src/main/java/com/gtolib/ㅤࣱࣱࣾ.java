package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.trait.StorageCapacity;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class ㅤࣱࣱࣾ {
    private ㅤࣱࣱࣾ() {
    }

    public static void ㅤࣦࣵࣥ(MachineDefinition var0, long var1, boolean var3) {
        BiConsumer var4 = var0.getTooltipBuilder();
        var0.setTooltipBuilder((var4x, var5) -> {
            var4.accept(var4x, var5);
            ㅤࣦࣵࣥ(var4x, var5, var1, var3);
        });
    }

    public static void ㅤࣦࣵࣥ(ItemStack var0, List<Component> var1, long var2, boolean var4) {
        var1.add(
            Tips.stat(
                Component.translatable(
                    var4 ? "gtceu.universal.tooltip.fluid_storage_capacity" : "gtceu.universal.tooltip.item_storage_total",
                    new Object[]{FormattingUtil.formatNumbers(StorageCapacity.limit(var0.getTag(), var2))}
                )
            )
        );
    }
}
