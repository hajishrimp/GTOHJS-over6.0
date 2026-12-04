package com.gtolib.api.client;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKeyObjectMap;
import com.gtocore.config.GTOConfig;
import com.lowdragmc.lowdraglib.side.fluid.FluidStack;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix4f;

public final class FluidNameOverlay {
    private static final int ㅤࣺ࣬ࣾ = 28;
    private static final int ㅤ࣮࣭ࣺ = 2;
    private static final int ㅤࣦࣨࣻ = 4096;
    private static final AEKeyObjectMap<AEFluidKey, FluidNameOverlay.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪ = new AEKeyObjectMap();
    private static final Reference2ObjectOpenHashMap<Object, FluidNameOverlay.ㅤࣩࣸࣻ> ㅤࣱࣳࣥ = new Reference2ObjectOpenHashMap();
    public static final ResourceManagerReloadListener RELOAD_LISTENER = var0 -> {
        ㅤ࣯ࣴ࣪.clear();
        ㅤࣱࣳࣥ.clear();
    };

    private FluidNameOverlay() {
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, FluidStack var1, float var2, float var3, float var4, float var5) {
        if (GTOConfig.INSTANCE.client.renderingConfig.showFluidNames && !var1.isEmpty()) {
            ㅤࣦࣵࣥ(var0, AEFluidKey.of(var1.getFluid(), var1.getTag()), var2, var3, var4, var5, 0.0F);
        }
    }

    public static void render(GuiGraphics var0, net.minecraftforge.fluids.FluidStack var1, float var2, float var3, float var4, float var5, float var6) {
        if (GTOConfig.INSTANCE.client.renderingConfig.showFluidNames && !var1.isEmpty()) {
            ㅤࣦࣵࣥ(var0, AEFluidKey.of(var1), var2, var3, var4, var5, var6);
        }
    }

    public static void ㅤࣦࣵࣥ(GuiGraphics var0, AEFluidKey var1, float var2, float var3, float var4, float var5, float var6) {
        if (GTOConfig.INSTANCE.client.renderingConfig.showFluidNames && !(var4 < 8.0F) && !(var5 < 8.0F)) {
            FluidNameOverlay.ㅤࣩࣸࣻ var7;
            if ((var7 = (FluidNameOverlay.ㅤࣩࣸࣻ)ㅤ࣯ࣴ࣪.get(var1)) == null) {
                var7 = ㅤࣦࣵࣥ(var1.getDisplayName());
                if (ㅤ࣯ࣴ࣪.size() >= 4096) {
                    ㅤ࣯ࣴ࣪.clear();
                }

                ㅤ࣯ࣴ࣪.put(var1, var7);
            }

            ㅤࣦࣵࣥ(var0, var7, var2, var3, var4, var5, var6);
        }
    }

    public static void render(GuiGraphics var0, EmiStack var1, float var2, float var3, float var4, float var5, float var6) {
        if (GTOConfig.INSTANCE.client.renderingConfig.showFluidNames && !(var4 < 8.0F) && !(var5 < 8.0F) && !var1.isEmpty()) {
            Object var7 = var1.getKey();
            FluidNameOverlay.ㅤࣩࣸࣻ var8;
            if ((var8 = (FluidNameOverlay.ㅤࣩࣸࣻ)ㅤࣱࣳࣥ.get(var7)) == null) {
                var8 = ㅤࣦࣵࣥ(var1.getName());
                if (ㅤࣱࣳࣥ.size() >= 4096) {
                    ㅤࣱࣳࣥ.clear();
                }

                ㅤࣱࣳࣥ.put(var7, var8);
            }

            ㅤࣦࣵࣥ(var0, var8, var2, var3, var4, var5, var6);
        }
    }

    private static FluidNameOverlay.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Component var0) {
        Font var1;
        List var7 = (var1 = Minecraft.getInstance().font).split(Component.literal(var0.getString()), 28);
        int var2;
        FormattedCharSequence[] var3 = new FormattedCharSequence[var2 = Math.min(2, var7.size())];
        int[] var4 = new int[var2];
        int var5 = 0;

        for (int var6 = 0; var6 < var2; var6++) {
            var3[var6] = (FormattedCharSequence)var7.get(var6);
            var4[var6] = var1.width(var3[var6]);
            var5 = Math.max(var5, var4[var6]);
        }

        return new FluidNameOverlay.ㅤࣩࣸࣻ(var3, var4, var5);
    }

    private static void ㅤࣦࣵࣥ(GuiGraphics var0, FluidNameOverlay.ㅤࣩࣸࣻ var1, float var2, float var3, float var4, float var5, float var6) {
        if (var1.lines.length != 0) {
            Font var7 = Minecraft.getInstance().font;
            var5 = Math.min(16.0F, Math.min(var4, var5)) / 32.0F;
            PoseStack var8;
            (var8 = var0.pose()).pushPose();
            var8.translate(var2 + (var4 - (var1.maxWidth + 2) * var5) / 2.0F, var3 + 0.5F, var6 + 2.0F);
            var8.scale(var5, var5, 1.0F);
            Matrix4f var11 = var8.last().pose();
            BufferSource var12 = var0.bufferSource();

            for (int var13 = 0; var13 < var1.lines.length; var13++) {
                int var16 = 1 + (var1.maxWidth - var1.widths[var13]) / 2;
                int var17 = 1 + var13 * 9;

                for (int var9 = -1; var9 <= 1; var9++) {
                    for (int var10 = -1; var10 <= 1; var10++) {
                        if (var9 != 0 || var10 != 0) {
                            var7.drawInBatch(var1.lines[var13], var16 + var9, var17 + var10, -1, false, var11, var12, DisplayMode.NORMAL, 0, 15728880);
                        }
                    }
                }
            }

            var0.flush();

            for (int var14 = 0; var14 < var1.lines.length; var14++) {
                var7.drawInBatch(
                    var1.lines[var14],
                    1 + (var1.maxWidth - var1.widths[var14]) / 2,
                    1 + var14 * 9,
                    -15066598,
                    false,
                    var11,
                    var12,
                    DisplayMode.NORMAL,
                    0,
                    15728880
                );
            }

            var0.flush();
            var8.popPose();
        }
    }

    record ㅤࣩࣸࣻ(FormattedCharSequence[] lines, int[] widths, int maxWidth) {
        ㅤࣩࣸࣻ(FormattedCharSequence[] lines, int[] widths, int maxWidth) {
            this.lines = lines;
            this.widths = widths;
            this.maxWidth = maxWidth;
        }
    }
}
