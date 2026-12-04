package com.gtolib.mixin.apotheosis;

import com.gtolib.ㅤ࣮ࣨ࣪;
import dev.shadowsoffire.apotheosis.util.BlockUtil;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(BlockUtil.class)
public class BlockUtilMixin {
    @Overwrite(remap = false)
    public static boolean breakExtraBlock(ServerLevel var0, BlockPos var1, ItemStack var2, @Nullable UUID var3) {
        return ㅤ࣮ࣨ࣪.ㅤࣦࣵࣥ(var0, var1, var2, var3);
    }
}
