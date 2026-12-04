package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.info.FluidRecipeInfo;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public final class ㅤࣼࣤࣸ extends MetaMachine {
    public String ㅤࣦࣵࣥ = "";
    public int ㅤࣺ࣬ࣾ;
    public int ㅤ࣮࣭ࣺ;
    public long ㅤࣦࣨࣻ;
    public int ㅤ࣯ࣴ࣪;
    public int ㅤࣱࣳࣥ;
    public final GTRecipeType ㅤࣥࣼࣷ;
    public final KeyInventory<AEItemKey> ㅤࣹࣳࣷ;
    public final KeyInventory<AEItemKey> ㅤࣲ࣯ࣣ;
    public final KeyInventory<AEFluidKey> ㅤࣲࣦࣻ;
    public final KeyInventory<AEFluidKey> ㅤ࣭ࣤࣳ;

    private ㅤࣼࣤࣸ(MetaMachineBlockEntity var1, GTRecipeType var2) {
        super(var1);
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣹࣳࣷ = this.ㅤࣦࣵࣥ();
        this.ㅤࣲ࣯ࣣ = this.ㅤࣺ࣬ࣾ();
        this.ㅤࣲࣦࣻ = this.ㅤ࣮࣭ࣺ();
        this.ㅤ࣭ࣤࣳ = this.ㅤࣦࣨࣻ();
    }

    public void ㅤࣦࣵࣥ(String var1) {
        this.ㅤࣺ࣬ࣾ = Integer.parseInt(var1);
    }

    public void ㅤࣺ࣬ࣾ(String var1) {
        this.ㅤ࣮࣭ࣺ = Integer.parseInt(var1);
    }

    public void ㅤ࣮࣭ࣺ(String var1) {
        this.ㅤࣦࣨࣻ = Long.parseLong(var1);
    }

    public void ㅤࣦࣨࣻ(String var1) {
        this.ㅤ࣯ࣴ࣪ = Integer.parseInt(var1);
    }

    public void ㅤ࣯ࣴ࣪(String var1) {
        this.ㅤࣱࣳࣥ = Integer.parseInt(var1);
    }

    private KeyInventory<AEItemKey> ㅤࣦࣵࣥ() {
        return KeyInventory.items(this.ㅤࣥࣼࣷ.getMaxInputs(ItemRecipeInfo.INSTANCE));
    }

    private KeyInventory<AEItemKey> ㅤࣺ࣬ࣾ() {
        return KeyInventory.items(this.ㅤࣥࣼࣷ.getMaxOutputs(ItemRecipeInfo.INSTANCE));
    }

    private KeyInventory<AEFluidKey> ㅤ࣮࣭ࣺ() {
        return KeyInventory.fluids(this.ㅤࣥࣼࣷ.getMaxInputs(FluidRecipeInfo.INSTANCE), 2147483647L);
    }

    private KeyInventory<AEFluidKey> ㅤࣦࣨࣻ() {
        return KeyInventory.fluids(this.ㅤࣥࣼࣷ.getMaxOutputs(FluidRecipeInfo.INSTANCE), 2147483647L);
    }

    public static ㅤࣼࣤࣸ ㅤࣦࣵࣥ(MetaMachine var0) {
        return ㅤࣦࣵࣥ(var0.holder.getHolder().getType(), var0.getPos(), var0.getBlockState(), ((IRecipeLogicMachine)var0).getRecipeType());
    }

    public static ㅤࣼࣤࣸ ㅤࣦࣵࣥ(BlockEntityType<?> var0, BlockPos var1, BlockState var2, GTRecipeType var3) {
        return new ㅤࣼࣤࣸ(MetaMachineBlockEntity.createBlockEntity(var0, var1, var2), var3);
    }

    @Generated
    public void ㅤࣱࣳࣥ(String var1) {
        this.ㅤࣦࣵࣥ = var1;
    }
}
