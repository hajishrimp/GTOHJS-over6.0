package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.StorageCapacity;
import com.gregtechceu.gtceu.api.transfer.key.IKeyHandler;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gregtechceu.gtceu.api.transfer.key.Keys;
import com.gregtechceu.gtceu.client.renderer.machine.StorageMachineRenderer;
import com.gregtechceu.gtceu.core.mixins.GuiGraphicsAccessor;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import com.lowdragmc.lowdraglib.client.utils.RenderBufferUtils;
import com.lowdragmc.lowdraglib.client.utils.RenderUtils;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class ㅤ࣪ࣥࣤ extends StorageMachineRenderer {
    private final int ㅤࣦࣵࣥ;
    private final boolean ㅤࣺ࣬ࣾ;
    private final boolean ㅤ࣮࣭ࣺ;
    @Nullable
    private final ResourceLocation ㅤࣦࣨࣻ;
    private final Quaternionf ㅤ࣯ࣴ࣪ = new Quaternionf();
    private static final Quaternionf ㅤࣱࣳࣥ = new Quaternionf().rotationY(3.1415927F);
    private final long ㅤࣥࣼࣷ;
    private final KeyInventory<AEKey> ㅤࣹࣳࣷ;
    private final KeyInventory<AEKey> ㅤࣲ࣯ࣣ;
    private Tag ㅤࣲࣦࣻ;
    private Tag ㅤ࣭ࣤࣳ;
    private final AEKey[] ㅤࣰࣥࣳ;
    private final long[] ㅤ࣭ࣩࣶ;
    private final String[] ㅤࣹࣦ࣪;

    public ㅤ࣪ࣥࣤ(int var1, int var2, boolean var3, boolean var4, long var5) {
        super(var1, GTOCore.id("block/compartment_storage/" + (!var4 ? "metal_" : "wood_") + var2));
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var3;
        this.ㅤ࣮࣭ࣺ = var4 && var2 != 2;
        this.ㅤࣦࣨࣻ = var2 == 2
            ? GTOCore.id(
                var3 ? "textures/block/overlay/machine/overlay_qtank_emissive16_32.png" : "textures/block/overlay/machine/overlay_qchest_emissive16_32.png"
            )
            : null;
        this.ㅤࣥࣼࣷ = var5;
        this.ㅤࣹࣳࣷ = var3 ? KeyInventory.fluids(var2, 9223372036854775807L) : KeyInventory.items(var2, 9223372036854775807L, false);
        this.ㅤࣲ࣯ࣣ = var3 ? KeyInventory.fluids(var2, 1L) : KeyInventory.items(var2, 1L, false);
        this.ㅤࣰࣥࣳ = new AEKey[var2];
        this.ㅤ࣭ࣩࣶ = new long[var2];
        this.ㅤࣹࣦ࣪ = new String[var2];
        ResourceLocation var9 = var2 == 2
            ? GTOCore.id("block/overlay/machine/overlay_screen_glass_16_32")
            : GTCEu.id("block/overlay/machine/overlay_screen_glass");
        ResourceLocation var6 = GTCEu.id(var3 ? "block/overlay/machine/overlay_qtank_emissive" : "block/overlay/machine/overlay_qchest_emissive");
        if (!var4) {
            String var8 = "block/casings/voltage/" + GTValues.VN[var1].toLowerCase(Locale.ROOT);
            this.setTextureOverride(
                Map.of(
                    "side",
                    GTCEu.id(var8 + "/side"),
                    "top",
                    GTCEu.id(var8 + "/top"),
                    "bottom",
                    GTCEu.id(var8 + "/bottom"),
                    "front",
                    var9,
                    "overlay_storage",
                    var6,
                    "particle",
                    GTCEu.id(var8 + "/side")
                )
            );
        } else {
            ResourceLocation var7 = GTOCore.id("block/wooden_super_storage/oak_side");
            this.setTextureOverride(
                Map.of(
                    "side",
                    var7,
                    "front",
                    var2 == 2 ? var9 : GTOCore.id("block/wooden_super_storage/" + (var3 ? "fluid_front" : "oak_front_1")),
                    "overlay_storage",
                    var6,
                    "particle",
                    var7
                )
            );
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean hasTESR(BlockEntity var1) {
        return true;
    }

    @OnlyIn(Dist.CLIENT)
    public void render(BlockEntity var1, float var2, PoseStack var3, MultiBufferSource var4, int var5, int var6) {
        MetaMachineBlockEntity var7;
        MetaMachine var8;
        if (var1 instanceof MetaMachineBlockEntity && (var8 = (var7 = (MetaMachineBlockEntity)var1).getMetaMachine()) instanceof CompartmentStorageMachine) {
            CompartmentStorageMachine var10 = (CompartmentStorageMachine)var8;
            var3.pushPose();
            var3.translate(0.5, 0.5, 0.5);
            var3.mulPoseMatrix(ㅤࣣࣣࣨ.ㅤࣦࣵࣥ(var10.getFrontFacing(), var10.getUpwardsFacing()));
            var3.translate(-0.5, -0.5, -0.5);
            IKeyHandler var11 = var10.ㅤࣦࣵࣥ();
            if (!this.ㅤࣺ࣬ࣾ) {
                this.ㅤ࣯ࣴ࣪.rotationY(((float)var10.getLevel().getGameTime() + var2) * 6.2831855F / 80.0F);
            }

            for (int var9 = 0; var9 < this.ㅤࣦࣵࣥ; var9++) {
                this.ㅤࣦࣵࣥ(var3, var4, var9, var11.keyAt(var9), var11.amountAt(var9), var11.slotLimit(var9), var10.ㅤࣦࣵࣥ(var9), var10.ㅤࣺ࣬ࣾ(var9));
            }

            var3.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void renderItem(ItemStack var1, ItemDisplayContext var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8) {
        BakedModel var9;
        if ((var9 = this.getItemBakedModel()) != null && (var1.hasTag() || this.ㅤࣦࣨࣻ != null)) {
            CompoundTag var10;
            Tag var11;
            if ((var11 = (var10 = var1.getTag()) == null ? null : var10.get("compartments")) != this.ㅤࣲࣦࣻ) {
                if (var11 == null) {
                    this.ㅤࣹࣳࣷ.clear();
                } else {
                    this.ㅤࣹࣳࣷ.deserializeNBT(var11);
                }

                this.ㅤࣲࣦࣻ = var11;
            }

            if ((var11 = var10 == null ? null : var10.get("compartmentLocks")) != this.ㅤ࣭ࣤࣳ) {
                if (var11 == null) {
                    this.ㅤࣲ࣯ࣣ.clear();
                } else {
                    this.ㅤࣲ࣯ࣣ.deserializeNBT(var11);
                }

                this.ㅤ࣭ࣤࣳ = var11;
            }

            long var12 = StorageCapacity.limit(var10, this.ㅤࣥࣼࣷ);
            int var16 = var10 == null ? 0 : CompartmentStorageMachine.ㅤࣦࣵࣥ(var10, "compartmentVoiding", this.ㅤࣦࣵࣥ);
            var4.pushPose();
            var9.getTransforms().getTransform(var2).apply(var3, var4);
            var4.translate(-0.5, -0.5, -0.5);
            if (!this.ㅤࣺ࣬ࣾ) {
                Minecraft var14 = Minecraft.getInstance();
                this.ㅤ࣯ࣴ࣪.rotationY(var14.level == null ? 0.0F : ((float)var14.level.getGameTime() + var14.getFrameTime()) * 6.2831855F / 80.0F);
            }

            for (int var15 = 0; var15 < this.ㅤࣦࣵࣥ; var15++) {
                this.ㅤࣦࣵࣥ(
                    var4,
                    var5,
                    var15,
                    this.ㅤࣹࣳࣷ.keyAt(var15),
                    this.ㅤࣹࣳࣷ.amountAt(var15),
                    var12 / this.ㅤࣦࣵࣥ + (var15 < var12 % this.ㅤࣦࣵࣥ ? 1 : 0),
                    this.ㅤࣲ࣯ࣣ.keyAt(var15),
                    (var16 & 1 << var15) != 0
                );
            }

            var4.popPose();
        }

        super.renderItem(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, int var3, @Nullable AEKey var4, long var5, long var7, @Nullable AEKey var9, boolean var10) {
        AEKey var11;
        if ((var11 = var4 == null ? var9 : var4) != null || var10 || this.ㅤࣦࣨࣻ != null) {
            int var12;
            float var13 = (var12 = this.ㅤࣦࣵࣥ / 2) == 1 ? 0.5F : (var3 % var12 == 0 ? 0.75F : 0.25F);
            float var14 = var3 < var12 ? 0.75F : 0.25F;
            if (var11 != null) {
                if (this.ㅤࣺ࣬ࣾ) {
                    this.ㅤࣦࣵࣥ(var1, var2, (AEFluidKey)var11, var5, var7, var13, var14, var12);
                } else {
                    this.ㅤࣦࣵࣥ(var1, var2, (AEItemKey)var11, var13, var14);
                }

                if (this.ㅤࣰࣥࣳ[var3] != var11 || this.ㅤ࣭ࣩࣶ[var3] != var5 || this.ㅤࣹࣦ࣪[var3] == null) {
                    this.ㅤࣰࣥࣳ[var3] = var11;
                    this.ㅤ࣭ࣩࣶ[var3] = var5;
                    this.ㅤࣹࣦ࣪[var3] = var4 == null ? "*" : FormattingUtil.formatNumberReadable(var5, this.ㅤࣺ࣬ࣾ);
                }
            }

            this.ㅤࣦࣵࣥ(var1, var2, var13, var14, var11 == null ? null : this.ㅤࣹࣦ࣪[var3], var9 != null, var10);
        }
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, AEItemKey var3, float var4, float var5) {
        Minecraft var6 = Minecraft.getInstance();
        var1.pushPose();
        if (this.ㅤ࣮࣭ࣺ) {
            var1.translate(var4, var5, 0.0625F);
            RenderUtils.rotateToFace(var1, Direction.NORTH, null);
            var1.translate(0.0F, -0.04F, 9.765625E-4F);
            var1.scale(0.25F, -0.25F, 0.001F);
            var1.mulPose(ㅤࣱࣳࣥ);
        } else {
            var1.translate(var4, var5, 0.5F);
            var1.mulPose(this.ㅤ࣯ࣴ࣪);
            var1.scale(0.3F, 0.3F, 0.3F);
        }

        var6.getItemRenderer().renderStatic(var3.getReadOnlyStack(), ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var1, var2, var6.level, 0);
        var1.popPose();
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, AEFluidKey var3, long var4, long var6, float var8, float var9, int var10) {
        FluidStack var14;
        IClientFluidTypeExtensions var11 = IClientFluidTypeExtensions.of((var14 = Keys.displayFluid(var3)).getFluid());
        TextureAtlasSprite var12 = (TextureAtlasSprite)Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(var11.getStillTexture());
        float var18 = var10 == 1 ? 0.4375F : 0.1875F;
        float var13 = var8 - var18 + 0.015625F;
        var8 = var8 + var18 - 0.015625F;
        float var19 = var9 - 0.1875F + 0.015625F;
        var9 = var9 + 0.1875F - 0.015625F;
        float var15;
        if (!((var15 = var6 <= var4 ? 1.0F : (float)var4 / (float)var6) <= 0.0F)) {
            if (var14.getFluid().getFluidType().isLighterThanAir()) {
                var19 = var9 - var15 * (var9 - var19);
            } else {
                var9 = var19 + var15 * (var9 - var19);
            }

            RenderBufferUtils.renderCubeFace(
                var1,
                var2.getBuffer(Sheets.translucentCullBlockSheet()),
                var13,
                var19,
                0.16F,
                var8,
                var9,
                0.84F,
                var11.getTintColor() | 0xFF000000,
                15728880,
                var12
            );
        }
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, float var3, float var4, @Nullable String var5, boolean var6, boolean var7) {
        Minecraft var8 = Minecraft.getInstance();
        var1.pushPose();
        var1.translate(var3, var4, 0.05859375F);
        var3 = this.ㅤࣦࣵࣥ == 2 ? 0.010416667F : 0.0078125F;
        var1.scale(-var3, -var3, var3);
        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣵࣥ(var1, var2, var8);
        }

        if (var5 != null) {
            var8.font
                .drawInBatch(
                    var5,
                    -var8.font.width(var5) / 2.0F,
                    this.ㅤࣦࣵࣥ == 2 ? -9 / 2.0F : 2.0F,
                    16777215,
                    false,
                    var1.last().pose(),
                    var2,
                    DisplayMode.POLYGON_OFFSET,
                    0,
                    15728880
                );
        }

        if (var6 || var7) {
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            GuiGraphics var9 = GuiGraphicsAccessor.create(var8, var1, MultiBufferSource.immediate(Tesselator.getInstance().getBuilder()));
            if (var6) {
                WidgetIcons.ACCESS_PRIVATE.draw(var9, 0, 0, this.ㅤࣦࣵࣥ == 2 ? 23.0F : 8.0F, this.ㅤࣦࣵࣥ == 2 ? 1.0F : 8.0F, 16, 16);
            }

            if (var7) {
                WidgetIcons.VOID_OVERFLOW.draw(var9, 0, 0, this.ㅤࣦࣵࣥ == 2 ? 23.0F : 8.0F, this.ㅤࣦࣵࣥ == 2 ? -17.0F : -8.0F, 16, 16);
            }

            RenderSystem.disableBlend();
        }

        var1.popPose();
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, Minecraft var3) {
        int var8;
        float var4 = (((var8 = var3.level == null ? 0 : (int)(var3.level.getGameTime() >> 3) & 3) << 4) + 4) / 64.0F;
        float var9 = ((var8 << 4) + 12) / 64.0F;
        VertexConsumer var7 = var2.getBuffer(RenderType.entityTranslucentEmissive(this.ㅤࣦࣨࣻ, false));
        Matrix4f var5 = var1.last().pose();
        Matrix3f var6 = var1.last().normal();
        var7.vertex(var5, -34.0F, -12.0F, 0.0F)
            .color(255, 255, 255, 255)
            .uv(0.625F, var4)
            .overlayCoords(OverlayTexture.NO_OVERLAY)
            .uv2(15728880)
            .normal(var6, 0.0F, 0.0F, -1.0F)
            .endVertex();
        var7.vertex(var5, -34.0F, -4.0F, 0.0F)
            .color(255, 255, 255, 255)
            .uv(0.625F, var9)
            .overlayCoords(OverlayTexture.NO_OVERLAY)
            .uv2(15728880)
            .normal(var6, 0.0F, 0.0F, -1.0F)
            .endVertex();
        var7.vertex(var5, -26.0F, -4.0F, 0.0F)
            .color(255, 255, 255, 255)
            .uv(0.875F, var9)
            .overlayCoords(OverlayTexture.NO_OVERLAY)
            .uv2(15728880)
            .normal(var6, 0.0F, 0.0F, -1.0F)
            .endVertex();
        var7.vertex(var5, -26.0F, -12.0F, 0.0F)
            .color(255, 255, 255, 255)
            .uv(0.875F, var4)
            .overlayCoords(OverlayTexture.NO_OVERLAY)
            .uv2(15728880)
            .normal(var6, 0.0F, 0.0F, -1.0F)
            .endVertex();
    }
}
