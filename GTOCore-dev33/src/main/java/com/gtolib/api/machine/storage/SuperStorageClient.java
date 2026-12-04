package com.gtolib.api.machine.storage;

import com.gtocore.client.renderer.RenderHelper;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣹࣼࣾ;
import com.gtolib.api.data.storage.SuperStorageRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class SuperStorageClient {
    private static ResourceLocation ㅤࣦࣵࣥ;
    private static BlockPos ㅤࣺ࣬ࣾ;
    private static BlockPos[] ㅤ࣮࣭ࣺ = new BlockPos[0];
    private static long ㅤࣦࣨࣻ;
    private static BlockPos ㅤ࣯ࣴ࣪;
    private static long ㅤࣱࣳࣥ;
    private static BlockPos ㅤࣥࣼࣷ;
    private static long ㅤࣹࣳࣷ;
    private static String ㅤࣲ࣯ࣣ;
    private static ResourceLocation ㅤࣲࣦࣻ;

    private SuperStorageClient() {
    }

    public static void init() {
        MinecraftForge.EVENT_BUS.addListener(SuperStorageClient::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(SuperStorageClient::ㅤࣦࣵࣥ);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(SuperStorageClient::ㅤࣦࣵࣥ);
    }

    private static void ㅤࣦࣵࣥ(FMLClientSetupEvent var0) {
        var0.enqueueWork(
            () -> ItemProperties.register((Item)SuperStorageRegistration.TOOL.get(), GTOCore.id("super_storage_mode"), (var0x, var1, var2, var3) -> {
                if (var0x.getTag() == null) {
                    return 0.0F;
                } else {
                    return ㅤࣹࣼࣾ.ㅤࣺ࣬ࣾ(var0x) ? 2.0F : 1.0F;
                }
            })
        );
    }

    public static void ㅤࣦࣵࣥ(ResourceLocation var0, BlockPos var1, BlockPos[] var2) {
        ㅤࣦࣵࣥ = var0;
        ㅤࣺ࣬ࣾ = var1;
        ㅤ࣮࣭ࣺ = var2;
        ClientLevel var3;
        ㅤࣦࣨࣻ = (var3 = Minecraft.getInstance().level) == null ? 0L : var3.getGameTime();
    }

    private static void ㅤࣦࣵࣥ(LoggingOut var0) {
        ㅤࣦࣵࣥ = null;
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣮࣭ࣺ = new BlockPos[0];
        ㅤ࣯ࣴ࣪ = null;
        ㅤࣥࣼࣷ = null;
        ㅤࣲࣦࣻ = null;
    }

    private static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0) {
        if (var0.getStage() == Stage.AFTER_TRIPWIRE_BLOCKS) {
            Minecraft var1;
            LocalPlayer var2 = (var1 = Minecraft.getInstance()).player;
            ClientLevel var3 = var1.level;
            if (var2 != null && var3 != null) {
                ItemStack var4;
                if (!ㅤࣹࣼࣾ.ㅤࣦࣵࣥ(var4 = var2.getMainHandItem())) {
                    var4 = var2.getOffhandItem();
                }

                if (ㅤࣹࣼࣾ.ㅤࣦࣵࣥ(var4) && ㅤࣹࣼࣾ.ㅤࣺ࣬ࣾ(var4)) {
                    CompoundTag var9 = ㅤࣹࣼࣾ.ㅤ࣮࣭ࣺ(var4);
                    ResourceLocation var12 = var3.dimension().location();
                    if (ㅤࣲࣦࣻ != var12) {
                        ㅤࣲࣦࣻ = var12;
                        ㅤࣲ࣯ࣣ = var12.toString();
                    }

                    if (var9.contains("superController") && ㅤࣲ࣯ࣣ.equals(var9.getString("superDimension"))) {
                        long var7 = var9.getLong("superController");
                        if (ㅤࣥࣼࣷ == null || ㅤࣹࣳࣷ != var7) {
                            ㅤࣹࣳࣷ = var7;
                            ㅤࣥࣼࣷ = BlockPos.of(var7);
                        }

                        float var5 = 0.5F + 0.5F * Mth.sin(((float)var3.getGameTime() + var0.getPartialTick()) * 0.25F);
                        RenderHelper.highlightBlock(
                            var0.getCamera(), var0.getPoseStack(), Mth.lerp(var5, 0.1F, 1.0F), 1.0F, Mth.lerp(var5, 0.6F, 1.0F), 6.0F, ㅤࣥࣼࣷ, ㅤࣥࣼࣷ
                        );
                        if (var12.equals(ㅤࣦࣵࣥ) && ㅤࣥࣼࣷ.equals(ㅤࣺ࣬ࣾ) && var3.getGameTime() - ㅤࣦࣨࣻ <= 40L) {
                            BlockPos[] var10 = ㅤ࣮࣭ࣺ;
                            int var13 = ㅤ࣮࣭ࣺ.length;

                            for (int var15 = 0; var15 < var13; var15++) {
                                BlockPos var6 = var10[var15];
                                RenderHelper.highlightBlock(var0.getCamera(), var0.getPoseStack(), 0.1F, 1.0F, 0.6F, 1.5F, var6, var6);
                            }
                        }

                        if (var9.getBoolean("area") && var9.contains("superFirstCorner")) {
                            var7 = var9.getLong("superFirstCorner");
                            if (ㅤ࣯ࣴ࣪ == null || ㅤࣱࣳࣥ != var7) {
                                ㅤࣱࣳࣥ = var7;
                                ㅤ࣯ࣴ࣪ = BlockPos.of(var7);
                            }

                            HitResult var16 = var1.hitResult;
                            BlockHitResult var14;
                            BlockPos var11 = var1.hitResult instanceof BlockHitResult && (var14 = (BlockHitResult)var16).getType() == Type.BLOCK
                                ? var14.getBlockPos()
                                : ㅤ࣯ࣴ࣪;
                            ㅤࣦࣵࣥ(var0, ㅤ࣯ࣴ࣪, var11);
                        }
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(RenderLevelStageEvent var0, BlockPos var1, BlockPos var2) {
        RenderHelper.highlightBox(
            var0.getCamera(),
            var0.getPoseStack(),
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.2F,
            0.8F,
            1.0F,
            1.0F,
            3.0F,
            false,
            Math.min(var1.getX(), var2.getX()),
            Math.min(var1.getY(), var2.getY()),
            Math.min(var1.getZ(), var2.getZ()),
            Math.max(var1.getX(), var2.getX()) + 1,
            Math.max(var1.getY(), var2.getY()) + 1,
            Math.max(var1.getZ(), var2.getZ()) + 1
        );
    }
}
