package com.gtolib.api.item;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtocore.common.item.ICoordinateHolder;
import com.gtolib.ㅤࣸࣳࣵ;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import org.jetbrains.annotations.Nullable;

public final class MirrorHatchDataStick {
    public static final String ㅤࣦࣵࣥ = "gtocore:mirror_target";

    private MirrorHatchDataStick() {
    }

    public static InteractionResult afterDataItemUse(MetaMachine var0, ItemStack var1, UseOnContext var2, InteractionResult var3) {
        if (var2.isSecondaryUseActive() && ㅤࣸࣳࣵ.ㅤࣦࣵࣥ(var0)) {
            if (!var2.getLevel().isClientSide()) {
                CompoundTag var4;
                ICoordinateHolder.write(var4 = new CompoundTag(), GlobalPos.of(var2.getLevel().dimension(), var2.getClickedPos()));
                var1.getOrCreateTag().put("gtocore:mirror_target", var4);
                var2.getPlayer().displayClientMessage(Component.translatable("gtocore.mirror_hatch.recorded"), true);
            }

            return InteractionResult.sidedSuccess(var2.getLevel().isClientSide());
        } else {
            return var3;
        }
    }

    @Nullable
    public static GlobalPos ㅤࣦࣵࣥ(ItemStack var0) {
        CompoundTag var1;
        return (var1 = var0.getTag()) != null && var1.contains("gtocore:mirror_target", 10)
            ? ICoordinateHolder.read(var1.getCompound("gtocore:mirror_target"), "dimension", null)
            : null;
    }

    public static void appendTooltips(ItemStack var0, List<Component> var1) {
        GlobalPos var2;
        if ((var2 = ㅤࣦࣵࣥ(var0)) != null) {
            BlockPos var3 = var2.pos();
            var1.add(Component.translatable("gtocore.mirror_hatch.target", new Object[]{var3.getX(), var3.getY(), var3.getZ()}));
        }
    }
}
