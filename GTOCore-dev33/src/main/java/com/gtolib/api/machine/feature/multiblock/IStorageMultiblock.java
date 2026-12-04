package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.key.StackInventory;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.ItemSlot;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.item.MachineItemStackHandler;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

@DataGeneratorScanned
public interface IStorageMultiblock extends IMachineLife {
    @RegisterLanguage(cn = "\u673a\u5668\u5b58\u50a8", en = "Machine Storage")
    Component SLOT_STORAGE = Component.translatable("gtocore.machine.storage_slot");
    @RegisterLanguage(cn = "\u7eb3\u7c73\u8702\u7fa4", en = "Nanites")
    Component SLOT_NANITES = Component.translatable("gtocore.machine.storage_slot.nanites");
    @RegisterLanguage(cn = "\u673a\u5668", en = "Machine")
    Component SLOT_MACHINE = Component.translatable("gtocore.machine.storage_slot.machine");
    @RegisterLanguage(cn = "\u7ef4\u5ea6\u6570\u636e", en = "Dimension Data")
    Component SLOT_DIMENSION_DATA = Component.translatable("gtocore.machine.storage_slot.dimension_data");
    @RegisterLanguage(cn = "\u53d1\u7535\u673a", en = "Generator")
    Component SLOT_GENERATOR = Component.translatable("gtocore.machine.storage_slot.generator");
    ItemStack[] NO_GHOSTS = new ItemStack[0];

    NotifiableStackInventory getMachineStorage();

    default NotifiableStackInventory createMachineStorage(@Nullable Predicate<ItemStack> var1) {
        NotifiableStackInventory var2;
        (var2 = new NotifiableStackInventory(this.self(), new MachineItemStackHandler(this::getSlotLimit), IO.NONE, IO.BOTH))
            .storage
            .setFilter(var2x -> var1 != null && !var1.test(var2x) ? false : this.storageFilter(var2x));
        var2.addChangedListener(this::onMachineChanged);
        return var2;
    }

    default int getSlotLimit() {
        return 64;
    }

    default boolean storageFilter(ItemStack var1) {
        return true;
    }

    default void onMachineChanged() {
    }

    default boolean isEmpty() {
        return this.getMachineStorage().isEmpty();
    }

    default ItemStack getStorageStack() {
        return this.getMachineStorage().storage.getStackInSlot(0);
    }

    default Component getStorageSlotLabel() {
        return SLOT_STORAGE;
    }

    default Component getStorageSlotComponent() {
        return this.getStorageSlotLabel();
    }

    default ItemStack[] getStorageSlotGhosts() {
        return NO_GHOSTS;
    }

    default void addStorageSlot(ControlPanel var1) {
        StackInventory var2 = this.getMachineStorage().storage;
        var1.addSlot(
            ItemSlot.of(var2, 0).setGhosts(this.getStorageSlotGhosts()), this.getStorageSlotComponent(), ControlPanel.contentName(var2, 0), new Component[0]
        );
    }

    default UIElement createUIWidget(UIElement var1) {
        ControlPanel var2 = ControlPanel.of(this.self());
        this.addStorageSlot(var2);
        return var1.addChild(var2.build());
    }

    default void onMachineRemoved() {
        this.self().clearInventory(this.getMachineStorage().storage);
    }
}
