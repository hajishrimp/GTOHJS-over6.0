package com.gtolib.api.machine.part;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.gui.widget.SlotWidget;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.uipro.elements.SlotGrid;
import com.gregtechceu.gtceu.uiwidgets.inventory.HatchViews;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtolib.api.item.MachineItemStackHandler;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import lombok.Generated;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.world.item.ItemStack;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class ItemPartMachine extends MultiblockPartMachine implements IMachineLife {
    @SyncToClient
    @SaveToDisk
    protected NotifiableStackInventory inventory;
    private final int ㅤࣦࣵࣥ;

    public ItemPartMachine(MetaMachineBlockEntity var1, int var2, @Nullable Predicate<ItemStack> var3) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
        this.inventory = this.ㅤࣦࣵࣥ(var3);
    }

    protected NotifiableStackInventory ㅤࣦࣵࣥ(@Nullable Predicate<ItemStack> var1) {
        NotifiableStackInventory var2;
        (var2 = new NotifiableStackInventory(this, new MachineItemStackHandler(this::ㅤࣦࣵࣥ), IO.NONE, IO.BOTH))
            .storage
            .setFilter(var2x -> var1 != null && !var1.test(var2x) ? false : this.ㅤࣦࣵࣥ(var2x));
        var2.addChangedListener(this::ㅤࣺ࣬ࣾ);
        return var2;
    }

    protected int ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    protected boolean ㅤࣦࣵࣥ(ItemStack var1) {
        return true;
    }

    protected void ㅤࣺ࣬ࣾ() {
    }

    public static Widget createSLOTWidget(NotifiableStackInventory var0) {
        return HatchViews.page(SlotGrid.square(1, var1 -> new SlotWidget(var0.storage, 0, 0, 0, true, true).setBackground(new IGuiTexture[]{GuiTextures.SLOT})));
    }

    public Widget createUIWidget() {
        return createSLOTWidget(this.ㅤ࣮࣭ࣺ());
    }

    public void onMachineRemoved() {
        this.clearInventory(this.ㅤ࣮࣭ࣺ().storage);
    }

    public boolean canShared() {
        return false;
    }

    @Generated
    public NotifiableStackInventory ㅤ࣮࣭ࣺ() {
        return this.inventory;
    }
}
