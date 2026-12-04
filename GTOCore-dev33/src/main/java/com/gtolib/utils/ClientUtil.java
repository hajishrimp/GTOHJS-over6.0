package com.gtolib.utils;

import com.gtocore.client.forge.ForgeClientEvent;
import com.gtolib.ㅤࣺ࣭࣪;
import com.lowdragmc.lowdraglib.client.renderer.IItemRendererProvider;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class ClientUtil {
    public static boolean ㅤࣦࣵࣥ(Entity var0) {
        return var0 instanceof AbstractClientPlayer;
    }

    public static LongSet getPreventUpdate(Level var0) {
        return ((ㅤࣺ࣭࣪)var0).gtolib$getPreventUpdate();
    }

    public static void highlighting(BlockPos var0, int var1) {
        if (var0 != null) {
            if (ForgeClientEvent.highlightingTime > 0) {
                ForgeClientEvent.highlightingTime = 0;
                ForgeClientEvent.highlightingPos = null;
            } else {
                ForgeClientEvent.highlightingTime = 200;
                ForgeClientEvent.highlightingPos = var0;
                ForgeClientEvent.highlightingRadius = var1;
            }
        }
    }

    public static UUID getUUID() {
        return Minecraft.getInstance().player != null ? Minecraft.getInstance().player.getUUID() : null;
    }

    public static Player ㅤࣺ࣬ࣾ() {
        return Minecraft.getInstance().player;
    }

    public static BakedModel getBakedModel(ResourceLocation var0) {
        return Minecraft.getInstance().getModelManager().getModel(var0);
    }

    public static ItemRenderer getItemRenderer() {
        return Minecraft.getInstance().getItemRenderer();
    }

    public static ModelBlockRenderer modelRenderer() {
        return Minecraft.getInstance().getBlockRenderer().getModelRenderer();
    }

    public static BakedModel getVanillaModel(ItemStack var0, ClientLevel var1, LivingEntity var2) {
        ItemModelShaper var3;
        BakedModel var4;
        BakedModel var5;
        return (var4 = (var3 = getItemRenderer().getItemModelShaper()).getItemModel(var0.getItem())) != null
                && (var5 = var4.getOverrides().resolve(var4, var0, var1, var2, 0)) != null
            ? var5
            : var3.getModelManager().getMissingModel();
    }

    public static void vanillaRender(
        ItemStack var0, ItemDisplayContext var1, boolean var2, PoseStack var3, MultiBufferSource var4, int var5, int var6, BakedModel var7
    ) {
        IItemRendererProvider.disabled.set(Boolean.TRUE);
        getItemRenderer().render(var0, var1, var2, var3, var4, var5, var6, var7);
        IItemRendererProvider.disabled.set(Boolean.FALSE);
    }
}
