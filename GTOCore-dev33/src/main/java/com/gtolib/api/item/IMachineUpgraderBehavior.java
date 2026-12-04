package com.gtolib.api.item;

import com.google.common.collect.UnmodifiableIterator;
import com.gregtechceu.gtceu.api.item.component.IInteractionItem;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;

public interface IMachineUpgraderBehavior extends IInteractionItem {
    default BlockState copyBlockStateProperties(BlockState var1, BlockState var2) {
        UnmodifiableIterator var6 = var1.getValues().entrySet().iterator();

        while (var6.hasNext()) {
            Entry var3;
            Property var4 = (Property)(var3 = (Entry)var6.next()).getKey();
            Comparable var7 = (Comparable)var3.getValue();

            try {
                if (var2.hasProperty(var4)) {
                    var2 = (BlockState)var2.setValue(var4, var7);
                }
            } catch (Exception var5) {
            }
        }

        return var2;
    }

    default void replaceBlockEntityWithNBTHook(
        Level var1, BlockPos var2, BlockEntity var3, BlockEntity var4, BlockState var5, @Nullable Consumer<CompoundTag> var6
    ) {
        CompoundTag var7 = var3.serializeNBT();
        var1.removeBlockEntity(var2);
        var1.removeBlock(var2, false);
        var1.setBlock(var2, var5, 3);
        var1.setBlockEntity(var4);
        if (var6 != null) {
            var6.accept(var7);
        }

        var4.deserializeNBT(var7);
    }
}
