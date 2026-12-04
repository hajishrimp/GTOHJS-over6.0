package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gtolib.utils.ClientUtil;
import com.lowdragmc.lowdraglib.client.renderer.IRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣰࣱࣷ implements IRenderer {
    private final ItemStack ㅤࣦࣵࣥ;

    public ㅤࣰࣱࣷ(MachineDefinition var1) {
        this.ㅤࣦࣵࣥ = var1.asStack();
    }

    public void renderItem(ItemStack var1, ItemDisplayContext var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8) {
        Minecraft var10;
        ItemRenderer var9 = (var10 = Minecraft.getInstance()).getItemRenderer();
        var4.pushPose();
        var9.render(this.ㅤࣦࣵࣥ, var2, var3, var4, var5, var6, var7, var9.getModel(this.ㅤࣦࣵࣥ, var10.level, var10.player, 0));
        var4.popPose();
        var4.pushPose();
        var4.translate(0.0, 0.0, var2 == ItemDisplayContext.GUI ? 1.0 : 0.6);
        ClientUtil.vanillaRender(var1, var2, var3, var4, var5, var6, var7, ClientUtil.getVanillaModel(var1, var10.level, var10.player));
        var4.popPose();
    }
}
