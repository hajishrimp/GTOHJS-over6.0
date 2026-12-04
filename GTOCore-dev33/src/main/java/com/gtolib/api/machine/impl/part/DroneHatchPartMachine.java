package com.gtolib.api.machine.impl.part;

import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.gui.widget.SlotWidget;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IWorkableMultiController;
import com.gregtechceu.gtceu.api.machine.multiblock.part.WorkableTieredPartMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableStackInventory;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.transfer.forge.ForgeStackAdapter;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.api.transfer.key.StackInventory;
import com.gregtechceu.gtceu.uipro.elements.SlotGrid;
import com.gregtechceu.gtceu.uiwidgets.inventory.HatchViews;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtocore.common.item.DroneBehavior;
import com.gtolib.api.misc.Drone;
import com.gtolib.utils.GTOUtils;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.lowdragmc.lowdraglib.jei.IngredientIO;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DroneHatchPartMachine extends WorkableTieredPartMachine implements IMachineLife {
    private final DroneHatchPartMachine.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
    @SaveToDisk
    private final NotifiableStackInventory handler;
    private final int ㅤࣺ࣬ࣾ;

    public DroneHatchPartMachine(MetaMachineBlockEntity var1, int var2) {
        super(var1, var2);
        int var3 = var2 - 1;
        this.ㅤࣺ࣬ࣾ = var3 * var3;
        this.ㅤࣦࣵࣥ = new DroneHatchPartMachine.ㅤࣩࣸࣻ(this.ㅤࣺ࣬ࣾ);
        this.handler = new NotifiableStackInventory(this, this.ㅤࣦࣵࣥ, IO.NONE, IO.BOTH);
    }

    public void onWorking(IWorkableMultiController var1) {
        super.onWorking(var1);
        if (this.getOffsetTimer() % 20 == 0) {
            for (int var3 = 0; var3 < this.ㅤࣦࣵࣥ.getSlots(); var3++) {
                Drone var2;
                if ((var2 = this.ㅤࣦࣵࣥ(var3)) != null) {
                    var2.ㅤࣺ࣬ࣾ();
                }
            }
        }
    }

    public boolean hasOnWorkingMethod() {
        return true;
    }

    public boolean ㅤࣦࣵࣥ(BlockPos var1, BlockPos var2, Predicate<Drone> var3) {
        for (int var4 = 0; var4 < this.ㅤࣺ࣬ࣾ; var4++) {
            Drone var5;
            if ((var5 = this.ㅤࣦࣵࣥ(var4)) != null && GTOUtils.ㅤࣦࣵࣥ(var1, var2) < var5.ㅤ࣯ࣴ࣪() && var3.test(var5)) {
                return true;
            }
        }

        return false;
    }

    @Nullable
    public Drone ㅤࣺ࣬ࣾ(BlockPos var1, BlockPos var2, Predicate<Drone> var3) {
        for (int var4 = 0; var4 < this.ㅤࣺ࣬ࣾ; var4++) {
            Drone var5;
            if ((var5 = this.ㅤࣦࣵࣥ(var4)) != null && !var5.ㅤࣦࣵࣥ() && GTOUtils.ㅤࣦࣵࣥ(var1, var2) < var5.ㅤ࣯ࣴ࣪() && var3.test(var5)) {
                return var5;
            }
        }

        return null;
    }

    @Nullable
    public Drone ㅤࣦࣵࣥ(int var1) {
        return this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ[var1];
    }

    public void onMachineRemoved() {
        if (this.getLevel() != null) {
            for (int var1 = 0; var1 < this.ㅤࣦࣵࣥ.getSlots(); var1++) {
                ItemStack var2;
                if (!(var2 = this.ㅤࣦࣵࣥ.getStackInSlot(var1)).isEmpty()) {
                    this.ㅤࣦࣵࣥ.setStackInSlot(var1, ItemStack.EMPTY);
                    Block.popResource(this.getLevel(), this.getPos(), var2);
                }
            }

            this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
        }
    }

    public void onLoad() {
        super.onLoad();
        if (!this.isRemote()) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
        }
    }

    public void onUnload() {
        super.onUnload();
        this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
    }

    public Widget createUIWidget() {
        ForgeStackAdapter var1 = new ForgeStackAdapter(this.ㅤࣦࣵࣥ);
        return HatchViews.page(
            SlotGrid.square(
                this.ㅤࣺ࣬ࣾ, var1x -> new SlotWidget(var1, var1x, 0, 0, true, true).setBackgroundTexture(GuiTextures.SLOT).setIngredientIO(IngredientIO.INPUT)
            )
        );
    }

    public boolean canShared() {
        return false;
    }

    @Generated
    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    static final class ㅤࣩࣸࣻ extends StackInventory {
        final Drone[] ㅤࣦࣵࣥ = new Drone[this.getSlots()];

        ㅤࣩࣸࣻ(int var1) {
            super(var1);
        }

        void ㅤࣦࣵࣥ() {
            for (int var1 = 0; var1 < this.getSlots(); var1++) {
                Drone var2;
                if ((var2 = Drone.ㅤࣦࣵࣥ(this.getStackInSlot(var1))) != null) {
                    this.ㅤࣦࣵࣥ[var1] = var2;
                }
            }
        }

        void ㅤࣺ࣬ࣾ() {
            for (int var1 = 0; var1 < this.getSlots(); var1++) {
                this.ㅤࣦࣵࣥ[var1] = null;
            }
        }

        public void onContentsChanged(int var1) {
            this.ㅤࣦࣵࣥ[var1] = null;
            Drone var2;
            if ((var2 = Drone.ㅤࣦࣵࣥ(this.stacks[var1])) != null) {
                this.ㅤࣦࣵࣥ[var1] = var2;
            }

            super.onContentsChanged(var1);
        }

        public int insert(int var1, @NotNull ItemStack var2, int var3, boolean var4) {
            if (this.stacks[var1].isEmpty() && DroneBehavior.getDroneBehavior(var2) != null) {
                if (!var4) {
                    var2 = var2.copy();
                    this.ㅤࣦࣵࣥ[var1] = Drone.ㅤࣦࣵࣥ(var2);
                    this.stacks[var1] = var2;
                    super.onContentsChanged(var1);
                }

                return var3;
            } else {
                return 0;
            }
        }

        public long insert(int var1, AEItemKey var2, long var3, boolean var5) {
            if (var3 <= 0L) {
                return 0L;
            }

            int var6 = Keys.saturatedInt(var3);
            return this.insert(var1, Keys.toStack(var2, var6), var6, var5);
        }

        protected void onExtracted(int var1, ItemStack var2, int var3) {
            if (this.stacks[var1] != var2 && var2.hasTag()) {
                CompoundTag var4;
                (var4 = var2.getTag()).remove("workState");
                var4.remove("work");
                var4.remove("times");
                if (var4.isEmpty()) {
                    var2.setTag(null);
                }
            }
        }
    }
}
