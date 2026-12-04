package com.gtolib.api.blockentity;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gtolib.api.machine.mana.feature.IManaMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vazkii.botania.api.BotaniaForgeCapabilities;

public final class ManaMachineBlockEntity extends MetaMachineBlockEntity {
    private ManaMachineBlockEntity(BlockEntityType<?> var1, BlockPos var2, BlockState var3) {
        super(var1, var2, var3);
    }

    public static ManaMachineBlockEntity ㅤࣦࣵࣥ(BlockEntityType<?> var0, BlockPos var1, BlockState var2) {
        return new ManaMachineBlockEntity(var0, var1, var2);
    }

    @NotNull
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> var1, @Nullable Direction var2) {
        if (var1 == BotaniaForgeCapabilities.MANA_RECEIVER) {
            return BotaniaForgeCapabilities.MANA_RECEIVER.orEmpty(var1, LazyOptional.of(this::ㅤࣦࣵࣥ));
        } else {
            return var1 == BotaniaForgeCapabilities.SPARK_ATTACHABLE
                ? BotaniaForgeCapabilities.SPARK_ATTACHABLE.orEmpty(var1, LazyOptional.of(this::ㅤࣦࣵࣥ))
                : super.getCapability(var1, var2);
        }
    }

    private IManaMachine ㅤࣦࣵࣥ() {
        return (IManaMachine)this.getMetaMachine();
    }
}
