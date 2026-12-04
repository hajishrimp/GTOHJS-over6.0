package com.gtolib;

import com.gregtechceu.gtceu.client.renderer.machine.QuantumChestRenderer;
import com.gregtechceu.gtceu.client.renderer.machine.QuantumTankRenderer;
import com.gregtechceu.gtceu.core.mixins.GuiGraphicsAccessor;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.lowdragmc.lowdraglib.client.utils.RenderUtils;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public final class ㅤࣳࣤ࣬ {
    private ㅤࣳࣤ࣬() {
    }

    public static QuantumChestRenderer ㅤࣦࣵࣥ() {
        ㅤࣳࣤ࣬.ㅤࣩࣸࣻ var0 = new ㅤࣳࣤ࣬.ㅤࣩࣸࣻ();
        ResourceLocation var1 = GTOCore.id("block/wooden_super_storage/oak_side");
        var0.setTextureOverride(Map.of("side", var1, "front", GTOCore.id("block/wooden_super_storage/oak_front_1"), "particle", var1));
        return var0;
    }

    public static QuantumTankRenderer ㅤࣺ࣬ࣾ() {
        QuantumTankRenderer var0 = new QuantumTankRenderer(0, GTOCore.id("block/wooden_super_storage/tank"));
        ResourceLocation var1 = GTOCore.id("block/wooden_super_storage/oak_side");
        var0.setTextureOverride(Map.of("side", var1, "particle", var1));
        return var0;
    }

    static final class ㅤࣩࣸࣻ extends QuantumChestRenderer {
        ㅤࣩࣸࣻ() {
            super(0, GTOCore.id("block/wooden_super_storage/chest"));
        }

        @OnlyIn(Dist.CLIENT)
        public void renderChest(
            PoseStack var1, MultiBufferSource var2, Direction var3, ItemStack var4, long var5, float var7, ItemStack var8, boolean var9, boolean var10
        ) {
            ItemStack var13;
            if (!(var13 = var4.isEmpty() ? var8 : var4).isEmpty() || var10) {
                Minecraft var14 = Minecraft.getInstance();
                var1.pushPose();
                var1.translate(-var3.getStepX() / 16.0F, -var3.getStepY() / 16.0F, -var3.getStepZ() / 16.0F);
                RenderUtils.moveToFace(var1, 0.0, 0.0, 0.0, var3);
                RenderUtils.rotateToFace(var1, var3, var3.getAxis() == Axis.Y ? (var3 == Direction.UP ? Direction.SOUTH : Direction.NORTH) : null);
                var1.translate(0.0F, 0.0F, 9.765625E-4F);
                if (!var13.isEmpty()) {
                    var1.pushPose();
                    var1.translate(0.0F, -0.08F, 9.765625E-4F);
                    var1.scale(0.5F, -0.5F, 0.001F);
                    var1.mulPose(com.mojang.math.Axis.YP.rotationDegrees(180.0F));
                    var14.getItemRenderer().renderStatic(var13, ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var1, var2, var14.level, 0);
                    var1.popPose();
                }

                var1.scale(0.015625F, 0.015625F, 0.015625F);
                if (!var13.isEmpty()) {
                    String var11 = var4.isEmpty() ? "*" : FormattingUtil.formatNumberReadable(var5, false);
                    var14.font
                        .drawInBatch(var11, -var14.font.width(var11) / 2.0F, 18.0F, 16777215, false, var1.last().pose(), var2, DisplayMode.NORMAL, 0, 15728880);
                }

                if (!var8.isEmpty() || var10) {
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    GuiGraphics var12 = GuiGraphicsAccessor.create(var14, var1, MultiBufferSource.immediate(Tesselator.getInstance().getBuilder()));
                    if (!var8.isEmpty()) {
                        WidgetIcons.ACCESS_PRIVATE.draw(var12, 0, 0, 18.0F, 18.0F, 8, 8);
                    }

                    if (var10) {
                        WidgetIcons.VOID_OVERFLOW.draw(var12, 0, 0, 18.0F, 8.0F, 8, 8);
                    }

                    RenderSystem.disableBlend();
                }

                var1.popPose();
            }
        }
    }
}
