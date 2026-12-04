package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.machine.trait.MultiblockTrait;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public interface IMultiblockTraitHolder extends IMultiController {
    List<MultiblockTrait> getMultiblockTraits();

    default void customText(@NotNull List<Component> var1) {
        this.getMultiblockTraits().forEach(var1x -> var1x.ㅤࣦࣵࣥ(var1));
    }

    default void addTraitScreenReadouts(MultiblockPage var1) {
        Iterator var2 = this.getMultiblockTraits().iterator();

        while (var2.hasNext()) {
            ((MultiblockTrait)var2.next()).ㅤࣦࣵࣥ(var1);
        }
    }
}
