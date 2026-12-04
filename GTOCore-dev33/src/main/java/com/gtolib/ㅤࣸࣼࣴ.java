package com.gtolib;

import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.gui.widget.SlotWidget;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.forge.MenuItemAdapter;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.uipro.elements.SlotGrid;
import com.gregtechceu.gtceu.uiwidgets.inventory.HatchViews;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.lowdragmc.lowdraglib.jei.IngredientIO;
import lombok.Generated;
import net.minecraft.world.item.Item;

public final class ㅤࣸࣼࣴ extends MultiblockPartMachine {
    @SaveToDisk
    private final NotifiableInventory<AEItemKey> inventory = NotifiableInventory.items(this, KeyInventory.items(64), IO.NONE, IO.NONE);

    public ㅤࣸࣼࣴ(MetaMachineBlockEntity var1) {
        super(var1);
        this.inventory.setFilter(var0 -> {
            AEItemKey var1x;
            return var0 instanceof AEItemKey && ㅤࣦࣵࣥ((var1x = (AEItemKey)var0).getItem());
        });
    }

    private static boolean ㅤࣦࣵࣥ(Item var0) {
        if (var0 instanceof MetaMachineItem) {
            MetaMachineItem var1;
            MachineDefinition var2;
            if ((var2 = (var1 = (MetaMachineItem)var0).getDefinition()) instanceof MultiblockMachineDefinition) {
                return false;
            }

            GTRecipeType[] var3;
            if ((var3 = var2.getRecipeTypes()) != null && var3.length == 1) {
                return "electric".equals(var3[0].group);
            }
        }

        return false;
    }

    public Widget createUIWidget() {
        MenuItemAdapter var1 = new MenuItemAdapter(this.inventory.storage);
        return HatchViews.page(
            SlotGrid.square(
                64, var1x -> new SlotWidget(var1, var1x, 0, 0, true, true).setBackgroundTexture(GuiTextures.SLOT).setIngredientIO(IngredientIO.INPUT)
            )
        );
    }

    public boolean canShared() {
        return false;
    }

    @Generated
    public NotifiableInventory<AEItemKey> ㅤࣦࣵࣥ() {
        return this.inventory;
    }
}
