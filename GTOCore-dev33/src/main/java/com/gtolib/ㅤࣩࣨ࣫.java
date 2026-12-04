package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IDataStickInteractable;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.api.machine.impl.ProcessingEncapsulatorMachine;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣩࣨ࣫ extends MultiblockPartMachine implements IDataStickInteractable {
    @SaveToDisk(defaultValue = "0")
    private long pos;

    public ㅤࣩࣨ࣫(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public void addedToController(@NotNull IMultiController var1) {
        super.addedToController(var1);
        this.ㅤࣺ࣬ࣾ();
    }

    public void onUnload() {
        this.ㅤࣦࣵࣥ();
        super.onUnload();
    }

    public void removedFromController(@NotNull IMultiController var1) {
        super.removedFromController(var1);
        this.ㅤࣦࣵࣥ();
    }

    private void ㅤࣦࣵࣥ() {
        if (this.pos != 0L && this.getLevel() != null) {
            MetaMachine var1;
            if ((var1 = MetaMachine.getMachine(this.getLevel(), BlockPos.of(this.pos))) instanceof ProcessingEncapsulatorMachine) {
                ProcessingEncapsulatorMachine var4 = (ProcessingEncapsulatorMachine)var1;
                Iterator var2 = this.getControllers().iterator();

                while (var2.hasNext()) {
                    IMultiController var3;
                    if ((var3 = (IMultiController)var2.next()) instanceof IRecipeLogicMachine) {
                        IRecipeLogicMachine var5 = (IRecipeLogicMachine)var3;
                        var4.ㅤ࣮࣭ࣺ.remove(var5.getRecipeType());
                    }
                }

                var4.ㅤࣦࣵࣥ();
            }
        }
    }

    private boolean ㅤࣺ࣬ࣾ() {
        if (this.pos != 0L && this.getLevel() != null) {
            MetaMachine var1;
            if ((var1 = MetaMachine.getMachine(this.getLevel(), BlockPos.of(this.pos))) instanceof ProcessingEncapsulatorMachine) {
                ProcessingEncapsulatorMachine var4 = (ProcessingEncapsulatorMachine)var1;
                Iterator var2 = this.getControllers().iterator();

                while (var2.hasNext()) {
                    IMultiController var3;
                    if ((var3 = (IMultiController)var2.next()) instanceof IRecipeLogicMachine) {
                        IRecipeLogicMachine var5 = (IRecipeLogicMachine)var3;
                        var4.ㅤ࣮࣭ࣺ.add(var5.getRecipeType());
                    }
                }

                var4.ㅤࣦࣵࣥ();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public InteractionResult onDataStickUse(Player var1, ItemStack var2) {
        if (this.isRemote()) {
            return InteractionResult.sidedSuccess(true);
        }

        CompoundTag var3;
        if ((var3 = var2.getTag()) != null && var3.contains("pos")) {
            this.pos = var3.getLong("pos");
            if (this.ㅤࣺ࣬ࣾ()) {
                var1.sendSystemMessage(Component.translatable("ars_nouveau.scryer_scroll.bound", new Object[]{var2.getHoverName()}));
                return InteractionResult.SUCCESS;
            } else {
                return InteractionResult.FAIL;
            }
        } else {
            return InteractionResult.FAIL;
        }
    }
}
