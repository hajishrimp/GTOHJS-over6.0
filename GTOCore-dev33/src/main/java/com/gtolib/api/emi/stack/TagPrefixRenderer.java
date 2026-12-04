package com.gtolib.api.emi.stack;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.stacks.AEFluidKey;
import appeng.client.gui.style.FluidBlitter;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconType;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix.OreType;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.utils.memoization.GTMemoizer;
import com.gtocore.common.data.GTOMaterials;
import com.gtolib.GTOCore;
import com.gtolib.api.ae2.stacks.TagPrefixKey;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

public class TagPrefixRenderer {
    @OnlyIn(Dist.CLIENT)
    private static Minecraft ㅤࣦࣵࣥ;
    private static final Supplier<ItemStack> ㅤࣺ࣬ࣾ = GTMemoizer.memoize(() -> ChemicalHelper.get(TagPrefix.ingot, GTMaterials.Tin, 1));
    private static final Supplier<Map<MaterialIconType, Fluid>> ㅤ࣮࣭ࣺ = GTMemoizer.memoize(() -> {
        Builder var0;
        (var0 = ImmutableMap.builder()).put(MaterialIconType.liquid, GTMaterials.Tin.getFluid());
        var0.put(MaterialIconType.molten, GTOMaterials.HastelloyN.getFluid(FluidStorageKeys.MOLTEN));
        var0.put(MaterialIconType.plasma, GTMaterials.Silver.getFluid(FluidStorageKeys.PLASMA));
        var0.put(MaterialIconType.gas, GTOMaterials.Aether.getFluid(FluidStorageKeys.GAS));
        return var0.build();
    });

    @OnlyIn(Dist.CLIENT)
    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, float var3, TagPrefix var4) {
        MaterialIconType var12;
        boolean var5 = (var12 = var4.materialIconType()) == MaterialIconType.ore;
        boolean var6 = var4.name.startsWith("wireGt") || var4.name.startsWith("cableGt");
        boolean var7 = var4.name.startsWith("pipe") && var4.name.endsWith("Fluid");
        boolean var8 = var4.name.startsWith("pipe") && !var7;
        if (var5) {
            var0.renderItem(((BlockState)((OreType)TagPrefix.ORES.get(var4)).stoneType().get()).getBlock().asItem().getDefaultInstance(), var1, var2);
        } else if (var6 || var8) {
            var0.renderItem(ChemicalHelper.get(var4, GTMaterials.Tin), var1, var2);
        } else if (var7) {
            var0.renderItem(ChemicalHelper.get(var4, GTMaterials.StainlessSteel), var1, var2);
        } else if (var12 == null) {
            ItemStack var14;
            if (!(var14 = ChemicalHelper.get(var4, GTMaterials.TreatedWood)).isEmpty()) {
                var0.renderItem(var14, var1, var2);
            }
        } else {
            if (ㅤࣦࣵࣥ == null) {
                ㅤࣦࣵࣥ = Minecraft.getInstance();
            }

            BakedModel var13;
            if ((var13 = ㅤࣦࣵࣥ.getModelManager().getModel(GTOCore.id("item/" + var4.getLowerCaseName()))) == ㅤࣦࣵࣥ.getModelManager().getMissingModel()) {
                GTOCore.LOGGER.error("Missing model for tagprefix {}", var4);
            } else {
                var0.pose().pushPose();
                var0.pose().translate(var1 + 8, var2 + 8, 150.0F);

                try {
                    var0.pose().mulPoseMatrix(new Matrix4f().scaling(1.0F, -1.0F, 1.0F));
                    var0.pose().scale(16.0F, 16.0F, 16.0F);
                    boolean var10;
                    if (var10 = !var13.usesBlockLight()) {
                        Lighting.setupForFlatItems();
                    }

                    ItemStack var11 = ㅤࣺ࣬ࣾ.get();
                    ㅤࣦࣵࣥ.getItemRenderer()
                        .render(var11, ItemDisplayContext.GUI, false, var0.pose(), var0.bufferSource(), 15728880, OverlayTexture.NO_OVERLAY, var13);
                    var0.flush();
                    if (var10) {
                        Lighting.setupFor3DItems();
                    }
                } catch (Throwable var9) {
                    GTOCore.LOGGER.error("Error rendering tagprefix stack for tagprefix {}", var4, var9);
                }

                var0.pose().popPose();
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static void ㅤࣦࣵࣥ(GuiGraphics var0, int var1, int var2, float var3, FluidStorageKey var4) {
        MaterialIconType var5;
        if ((var5 = var4.getIconType()) != null) {
            Fluid var6;
            if ((var6 = ㅤ࣮࣭ࣺ.get().get(var5)) != null) {
                FluidBlitter.create(AEFluidKey.of(var6)).dest(var1, var2, 16, 16).blit(var0);
            }
        }
    }

    public static class AEKeyHandler implements AEKeyRenderHandler<TagPrefixKey> {
        public void ㅤࣦࣵࣥ(Minecraft var1, GuiGraphics var2, int var3, int var4, TagPrefixKey var5) {
            if (var5.ㅤ࣮࣭ࣺ()) {
                TagPrefixRenderer.ㅤࣦࣵࣥ(var2, var3, var4, 0.0F, var5.ㅤࣺ࣬ࣾ());
            } else {
                TagPrefixRenderer.ㅤࣦࣵࣥ(var2, var3, var4, 0.0F, var5.ㅤࣦࣵࣥ());
            }
        }

        public void ㅤࣦࣵࣥ(PoseStack var1, MultiBufferSource var2, TagPrefixKey var3, float var4, int var5, Level var6) {
        }

        public Component ㅤࣦࣵࣥ(TagPrefixKey var1) {
            return var1.getDisplayName();
        }
    }
}
