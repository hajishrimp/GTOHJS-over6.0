package com.gtolib;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gtolib.monitor.MonitorPartItem;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ㅤࣹࣩࣴ extends BlockItem {
    private static final TipSpec ㅤ࣮࣭ࣺ = TipSpec.builder()
        .summary(MonitorPartItem.ㅤࣦࣵࣥ)
        .summary(Component.translatable("gtocore.monitor.tip.cable"))
        .lines(
            var0x -> var0x.feature(Component.translatable("gtocore.monitor.tip.cable.color"))
                .feature(Component.translatable("gtocore.monitor.tip.cable.paint"))
                .detail(Component.translatable("gtocore.monitor.tip.cable.paint_cell"))
                .rightClick(
                    Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.bare_bus"), Component.translatable("gtocore.monitor.tip.install_cable"))
                )
                .rightClick(
                    Tips.keyAction(Component.translatable("gtocore.monitor.tip.key.wrench"), Component.translatable("gtocore.monitor.tip.remove_cable"))
                )
        )
        .build();
    public static final int ㅤࣦࣵࣥ = -6643285;
    public static final int ㅤࣺ࣬ࣾ = -10065036;
    private static final float ㅤࣦࣨࣻ = 1.3F;
    private static final int[] ㅤ࣯ࣴ࣪ = new int[DyeColor.values().length];
    private final byte ㅤࣱࣳࣥ;

    public ㅤࣹࣩࣴ(Block var1, Properties var2, byte var3) {
        super(var1, var2);
        this.ㅤࣱࣳࣥ = var3;
    }

    public byte ㅤࣦࣵࣥ() {
        return this.ㅤࣱࣳࣥ;
    }

    public static int ㅤࣦࣵࣥ(byte var0) {
        return ㅤ࣯ࣴ࣪[var0];
    }

    public static int ㅤࣦࣵࣥ(ItemStack var0, int var1) {
        Item var2;
        if (var1 == 1 && (var2 = var0.getItem()) instanceof ㅤࣹࣩࣴ) {
            ㅤࣹࣩࣴ var3 = (ㅤࣹࣩࣴ)var2;
            return var3.ㅤࣱࣳࣥ >= 0 ? ㅤ࣯ࣴ࣪[var3.ㅤࣱࣳࣥ] : -6643285;
        } else {
            return -1;
        }
    }

    private static boolean ㅤࣦࣵࣥ(Level var0, BlockPos var1) {
        BlockState var2;
        return (var2 = var0.getBlockState(var1)).getBlock() instanceof ㅤ࣯ࣺࣴ && !ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ((Integer)var2.getValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ));
    }

    public InteractionResult useOn(UseOnContext var1) {
        Level var2 = var1.getLevel();
        BlockPos var3 = var1.getClickedPos();
        if (!ㅤࣦࣵࣥ(var2, var3)) {
            var3 = var3.relative(var1.getClickedFace());
            if (!ㅤࣦࣵࣥ(var2, var3)) {
                return super.useOn(var1);
            }
        }

        Player var4;
        if ((var4 = var1.getPlayer()) != null && !var2.mayInteract(var4, var3)) {
            return InteractionResult.FAIL;
        }

        ServerLevel var5;
        BlockEntity var6;
        if (var2 instanceof ServerLevel && (var6 = (var5 = (ServerLevel)var2).getBlockEntity(var3)) instanceof ㅤ࣭ࣧ࣫) {
            ㅤ࣭ࣧ࣫ var7 = (ㅤ࣭ࣧ࣫)var6;
            ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var5, var7, ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ));
            if (var4 == null || !var4.getAbilities().instabuild) {
                var1.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.sidedSuccess(var2.isClientSide);
    }

    @Nullable
    protected BlockState getPlacementState(BlockPlaceContext var1) {
        BlockState var2;
        return (var2 = super.getPlacementState(var1)) == null ? null : (BlockState)var2.setValue(ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ, ㅤ࣯ࣺࣴ.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ));
    }

    public void registerBlocks(Map<Block, Item> var1, Item var2) {
        if (this.ㅤࣱࣳࣥ < 0) {
            super.registerBlocks(var1, var2);
        }
    }

    public void removeFromBlockToItemMap(Map<Block, Item> var1, Item var2) {
        if (this.ㅤࣱࣳࣥ < 0) {
            super.removeFromBlockToItemMap(var1, var2);
        }
    }

    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }

    public void appendHoverText(ItemStack var1, @Nullable Level var2, List<Component> var3, TooltipFlag var4) {
        var3.addAll(ㅤ࣮࣭ࣺ.get());
    }

    static {
        DyeColor[] var0;
        int var1 = (var0 = DyeColor.values()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            DyeColor var3;
            float[] var4 = (var3 = var0[var2]).getTextureDiffuseColors();
            float var5 = 0.299F * var4[0] + 0.587F * var4[1] + 0.114F * var4[2];
            int var6 = 0;

            for (int var7 = 0; var7 < 3; var7++) {
                var6 = var6 << 8 | Math.round(Mth.clamp(var5 + (var4[var7] - var5) * 1.3F, 0.0F, 1.0F) * 255.0F);
            }

            ㅤ࣯ࣴ࣪[var3.getId()] = 0xFF000000 | var6;
        }
    }
}
