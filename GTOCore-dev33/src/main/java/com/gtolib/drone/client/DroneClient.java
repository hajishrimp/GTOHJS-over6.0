package com.gtolib.drone.client;

import com.gtocore.client.GTOKeyBind;
import com.gtolib.ㅤࣱࣣ࣪;
import com.gtolib.ㅤࣱࣤࣨ;
import com.gtolib.ㅤࣱࣥࣾ;
import com.gtolib.ㅤࣲࣩࣧ;
import com.gtolib.ㅤ࣪ࣳࣨ;
import com.gtolib.ㅤ࣭ࣸࣧ;
import com.gtolib.ㅤࣰ࣮ࣸ;
import com.gtolib.ㅤࣲ࣭࣫;
import com.gtolib.ㅤࣲࣹࣳ;
import com.gtolib.ㅤࣹࣣࣥ;
import com.gtolib.ㅤࣻࣻࣻ;
import com.gtolib.ㅤࣻࣽࣨ;
import com.gtolib.monitor.client.MonitorHudScreen;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.minecraftforge.client.event.InputEvent.MouseScrollingEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent.Pre;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public final class DroneClient {
    private static final ㅤࣰ࣮ࣸ ㅤࣦࣵࣥ = new ㅤࣰ࣮ࣸ();
    @Nullable
    private static ㅤ࣭ࣸࣧ ㅤࣺ࣬ࣾ;
    @Nullable
    private static Entity ㅤ࣮࣭ࣺ;
    @Nullable
    private static Entity ㅤࣦࣨࣻ;
    @Nullable
    private static LocalPlayer ㅤ࣯ࣴ࣪;
    private static CameraType ㅤࣱࣳࣥ;
    private static ㅤࣲ࣭࣫ ㅤࣥࣼࣷ = ㅤࣲ࣭࣫.INTERACT;
    private static int ㅤࣹࣳࣷ;
    private static float ㅤࣲ࣯ࣣ;
    private static long ㅤࣲࣦࣻ;
    private static long ㅤ࣭ࣤࣳ;
    private static Component ㅤࣰࣥࣳ = Component.empty();
    private static Component ㅤ࣭ࣩࣶ = Component.empty();
    private static boolean ㅤࣹࣦ࣪;
    @Nullable
    private static BlockPos ㅤࣲࣶࣥ;
    @Nullable
    private static BlockPos ㅤࣩࣴࣻ;
    @Nullable
    private static BlockPos ㅤ࣮ࣽࣨ;
    @Nullable
    private static BlockPos ㅤࣹ࣪ࣵ;
    private static boolean ㅤ࣫ࣼࣴ;
    private static boolean ㅤࣱࣾࣧ;
    private static ㅤࣻࣻࣻ ㅤࣰࣶࣷ = ㅤࣻࣻࣻ.ㅤࣺ࣬ࣾ;
    private static Component ㅤࣩ࣭ࣨ = Component.translatable("gtocore.drone.search_empty");
    private static List<DroneClient.ㅤࣩࣸࣻ> ㅤ࣬ࣾࣨ = Collections.emptyList();
    @Nullable
    private static ㅤࣱࣣ࣪ ㅤࣲ࣮ࣤ;

    private DroneClient() {
    }

    public static void init() {
        MinecraftForge.EVENT_BUS.addListener(DroneClient::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneClient::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣹࣣࣥ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣱࣥࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣱࣥࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneClient::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneClient::ㅤࣦࣵࣥ);
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        return ㅤࣺ࣬ࣾ != null;
    }

    private static void ㅤࣦࣵࣥ(Pre var0) {
        if (ㅤࣺ࣬ࣾ() && var0.getOverlay().id().equals(VanillaGuiOverlay.EXPERIENCE_BAR.id())) {
            var0.setCanceled(true);
        }
    }

    public static void ㅤࣦࣵࣥ(Input var0) {
        if (ㅤࣺ࣬ࣾ()) {
            var0.leftImpulse = 0.0F;
            var0.forwardImpulse = 0.0F;
            var0.up = false;
            var0.down = false;
            var0.left = false;
            var0.right = false;
            var0.jumping = false;
            var0.shiftKeyDown = false;
        }
    }

    public static boolean ㅤ࣮࣭ࣺ() {
        return ㅤࣹࣦ࣪;
    }

    public static void ㅤࣦࣵࣥ(int var0, long var1, long var3, ㅤࣲࣹࣳ var5, ㅤࣻࣻࣻ var6) {
        Minecraft var7;
        if ((var7 = Minecraft.getInstance()).level != null && var7.player != null) {
            if (ㅤࣺ࣬ࣾ()) {
                ㅤࣦࣵࣥ(false);
            }

            ㅤ࣯ࣴ࣪ = var7.player;
            ㅤ࣮࣭ࣺ = var7.getCameraEntity();
            ㅤࣱࣳࣥ = var7.options.getCameraType();
            ㅤࣹࣳࣷ = var0;
            ㅤࣥࣼࣷ = var5.mode();
            ㅤ࣪ࣳࣨ.ㅤࣦࣵࣥ();
            ㅤࣦࣵࣥ(var5.speed());
            ㅤࣩࣴࣻ = var5.first();
            ㅤ࣮ࣽࣨ = var5.second();
            ㅤ࣫ࣼࣴ = var5.circle();
            ㅤࣱࣾࣧ = var5.magnet();
            ㅤࣦࣵࣥ(var6);
            ㅤ࣬ࣾࣨ = Collections.emptyList();
            ㅤࣲ࣮ࣤ = ㅤࣩࣴࣻ != null && ㅤ࣮ࣽࣨ != null ? new ㅤࣱࣣ࣪(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤ࣫ࣼࣴ) : null;
            ㅤࣹ࣪ࣵ = null;
            (ㅤࣺ࣬ࣾ = new ㅤ࣭ࣸࣧ(var7.level)).setPos(ㅤ࣯ࣴ࣪.getEyePosition());
            ㅤࣺ࣬ࣾ.setYRot(ㅤ࣯ࣴ࣪.getYRot());
            ㅤࣺ࣬ࣾ.setXRot(ㅤ࣯ࣴ࣪.getXRot());
            ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
            ㅤࣦࣵࣥ(var1, var3);
            ㅤࣹࣦ࣪ = true;
            ㅤࣲࣶࣥ = null;
            ㅤࣦࣨࣻ = null;
            var7.options.setCameraType(CameraType.FIRST_PERSON);
            var7.setCameraEntity(ㅤࣺ࣬ࣾ);
            ㅤ࣯ࣴ࣪.displayClientMessage(Component.translatable("gtocore.drone.controls", new Object[]{GTOKeyBind.hudInteract.getTranslatedKeyMessage()}), true);
        }
    }

    public static void ㅤࣦࣵࣥ(boolean var0) {
        if (ㅤࣺ࣬ࣾ != null) {
            Minecraft var1;
            if ((var1 = Minecraft.getInstance()).screen instanceof ㅤࣱࣤࣨ) {
                var1.setScreen(null);
            }

            ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
            ㅤࣲࣩࣧ.ㅤࣦࣵࣥ();
            ㅤࣹࣦ࣪ = var1.options.keyUse.isDown();
            ㅤࣺ࣬ࣾ.discard();
            ㅤࣺ࣬ࣾ = null;
            ㅤࣦࣨࣻ = null;
            var1.options.setCameraType(ㅤࣱࣳࣥ);
            if (var1.level != null && var1.player != null) {
                var1.setCameraEntity((Entity)(ㅤ࣮࣭ࣺ != null && ㅤ࣮࣭ࣺ.level() == var1.level && !ㅤ࣮࣭ࣺ.isRemoved() ? ㅤ࣮࣭ࣺ : var1.player));
                var1.player.input.leftImpulse = 0.0F;
                var1.player.input.forwardImpulse = 0.0F;
                var1.player.input.jumping = false;
                var1.player.input.shiftKeyDown = false;
            }

            ㅤ࣯ࣴ࣪ = null;
            ㅤ࣮࣭ࣺ = null;
            ㅤࣹ࣪ࣵ = null;
            ㅤ࣮ࣽࣨ = null;
            ㅤࣩࣴࣻ = null;
            ㅤࣲ࣮ࣤ = null;
            ㅤࣲࣶࣥ = null;
            ㅤ࣬ࣾࣨ = Collections.emptyList();
            if (var1.screen instanceof MonitorHudScreen) {
                var1.setScreen(null);
            }

            if (var0 && var1.getConnection() != null) {
                ㅤࣻࣽࣨ.ㅤࣺ࣬ࣾ();
            }
        }
    }

    public static ㅤࣲ࣭࣫ ㅤࣦࣨࣻ() {
        return ㅤࣥࣼࣷ;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣲ࣭࣫ var0) {
        if (ㅤࣥࣼࣷ != var0) {
            ㅤࣲࣩࣧ.ㅤࣦࣵࣥ();
        }

        ㅤࣥࣼࣷ = var0;
        ㅤࣦࣵࣥ((BlockPos)null);
        ㅤࣦࣨࣻ = null;
        if (ㅤࣺ࣬ࣾ != null) {
            Minecraft.getInstance().setCameraEntity(ㅤࣺ࣬ࣾ);
        }

        ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
        ㅤ࣬ࣾࣨ = Collections.emptyList();
        ㅤ࣬ࣾࣨ();
        if (ㅤ࣯ࣴ࣪ != null) {
            ㅤ࣯ࣴ࣪.displayClientMessage(
                var0 == ㅤࣲ࣭࣫.INTERACT
                    ? Component.translatable("gtocore.drone.controls", new Object[]{GTOKeyBind.hudInteract.getTranslatedKeyMessage()})
                    : Component.translatable(var0 == ㅤࣲ࣭࣫.OBSERVE ? "gtocore.drone.spectate" : "gtocore.drone.anchors"),
                true
            );
        }
    }

    public static ㅤࣻࣻࣻ ㅤ࣯ࣴ࣪() {
        return ㅤࣰࣶࣷ;
    }

    public static void ㅤࣦࣵࣥ(ㅤࣻࣻࣻ var0) {
        ㅤࣰࣶࣷ = var0;
        ㅤ࣬ࣾࣨ = Collections.emptyList();
        ㅤࣩ࣭ࣨ = var0.tagMode()
            ? (var0.tag() == null ? Component.translatable("gtocore.drone.search_empty") : Component.literal("#" + var0.tag()))
            : (var0.block() == null ? Component.translatable("gtocore.drone.search_empty") : ((Block)BuiltInRegistries.BLOCK.get(var0.block())).getName());
    }

    public static Component ㅤࣱࣳࣥ() {
        return ㅤࣩ࣭ࣨ;
    }

    public static List<DroneClient.ㅤࣩࣸࣻ> ㅤࣥࣼࣷ() {
        return ㅤ࣬ࣾࣨ;
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        int var1;
        if ((var1 = var0.readVarInt()) >= 0 && var1 <= 256) {
            if (var1 == 0) {
                ㅤ࣬ࣾࣨ = Collections.emptyList();
            } else {
                ArrayList var2 = new ArrayList(var1);

                for (int var3 = 0; var3 < var1; var3++) {
                    int var4 = var0.readVarInt();
                    int var5 = var0.readVarInt();
                    int var6 = var0.readVarInt();
                    int var7 = var0.readVarInt();
                    int var8 = var0.readVarInt();
                    int var9 = var0.readVarInt();
                    int var10 = var0.readVarInt();
                    var2.add(new DroneClient.ㅤࣩࣸࣻ(var4, var5, var6, var7, var8, var9, ((Block)BuiltInRegistries.BLOCK.byId(var10)).getName().getString()));
                }

                ㅤ࣬ࣾࣨ = var2;
            }
        }
    }

    public static float ㅤࣹࣳࣷ() {
        return ㅤࣲ࣯ࣣ;
    }

    public static float ㅤࣲ࣯ࣣ() {
        return ㅤࣱࣣ࣪.ㅤࣦࣵࣥ(ㅤࣹࣳࣷ);
    }

    public static void ㅤࣦࣵࣥ(float var0) {
        ㅤ࣭ࣩࣶ = Component.literal(Float.toString(Math.round((ㅤࣲ࣯ࣣ = Mth.clamp(var0, 0.005F, ㅤࣲ࣯ࣣ())) * 1000.0F) / 1000.0F));
        ㅤ࣬ࣾࣨ();
    }

    private static void ㅤ࣬ࣾࣨ() {
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(new ㅤࣲࣹࣳ(ㅤࣲ࣯ࣣ, ㅤࣥࣼࣷ, ㅤ࣫ࣼࣴ, ㅤࣱࣾࣧ, ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤࣺ࣬ࣾ.level().dimension().location()));
        }
    }

    public static boolean ㅤࣲࣦࣻ() {
        return ㅤࣱࣾࣧ;
    }

    public static void ㅤ࣭ࣤࣳ() {
        ㅤࣱࣾࣧ = !ㅤࣱࣾࣧ;
        ㅤ࣬ࣾࣨ();
    }

    public static Component ㅤࣰࣥࣳ() {
        return ㅤ࣭ࣩࣶ;
    }

    public static void ㅤࣦࣵࣥ(long var0, long var2) {
        ㅤࣲࣦࣻ = var0;
        ㅤ࣭ࣤࣳ = var2;
        ㅤࣰࣥࣳ = Component.translatable("gtocore.drone.charge", new Object[]{var0, var2});
    }

    public static Component ㅤ࣭ࣩࣶ() {
        return ㅤࣰࣥࣳ;
    }

    public static void ㅤࣦࣵࣥ(Vec3 var0, float var1, float var2) {
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣦࣨࣻ = null;
            Minecraft.getInstance().setCameraEntity(ㅤࣺ࣬ࣾ);
            ㅤࣺ࣬ࣾ.setPos(var0);
            ㅤࣺ࣬ࣾ.setYRot(var1);
            ㅤࣺ࣬ࣾ.setXRot(var2);
            ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
        }
    }

    public static float ㅤࣹࣦ࣪() {
        return ㅤ࣭ࣤࣳ == 0L ? 0.0F : (float)ㅤࣲࣦࣻ / (float)ㅤ࣭ࣤࣳ;
    }

    public static ㅤࣰ࣮ࣸ ㅤࣲࣶࣥ() {
        return ㅤࣦࣵࣥ;
    }

    public static boolean ㅤࣩࣴࣻ() {
        return ㅤ࣫ࣼࣴ;
    }

    public static void ㅤࣺ࣬ࣾ(boolean var0) {
        if (ㅤ࣫ࣼࣴ != var0) {
            ㅤ࣫ࣼࣴ = var0;
            ㅤࣲ࣮ࣤ = ㅤࣩࣴࣻ != null && ㅤ࣮ࣽࣨ != null ? new ㅤࣱࣣ࣪(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤ࣫ࣼࣴ) : null;
            ㅤ࣬ࣾࣨ();
        }
    }

    @Nullable
    public static ㅤࣱࣣ࣪ ㅤ࣮ࣽࣨ() {
        return ㅤࣲ࣮ࣤ;
    }

    @Nullable
    public static BlockPos ㅤࣹ࣪ࣵ() {
        return ㅤࣩࣴࣻ;
    }

    @Nullable
    public static BlockPos ㅤ࣫ࣼࣴ() {
        return ㅤ࣮ࣽࣨ;
    }

    @Nullable
    public static BlockPos ㅤࣱࣾࣧ() {
        return ㅤࣹ࣪ࣵ;
    }

    public static void ㅤࣰࣶࣷ() {
        ㅤࣱࣣ࣪ var0;
        if ((var0 = ㅤ࣮ࣽࣨ()) != null) {
            if (!var0.ㅤࣱࣳࣥ(ㅤࣹࣳࣷ)) {
                ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.drone.too_large", new Object[]{ㅤࣱࣣ࣪.ㅤࣺ࣬ࣾ(ㅤࣹࣳࣷ)}));
            } else {
                ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(LocalPlayer var0, double var1, double var3) {
        if (ㅤࣺ࣬ࣾ == null) {
            var0.turn(var1, var3);
        } else {
            if (ㅤࣦࣨࣻ == null) {
                ㅤࣺ࣬ࣾ.turn(var1, var3);
            }
        }
    }

    public static void ㅤ࣮࣭ࣺ(boolean var0) {
        Minecraft var1;
        if ((var1 = Minecraft.getInstance()).screen == null && var1.isWindowActive() && var1.mouseHandler.isMouseGrabbed()) {
            if (ㅤࣺ࣬ࣾ != null && (var0 || !ㅤࣹࣦ࣪)) {
                if (!var0) {
                    ㅤࣹࣦ࣪ = true;
                }

                if (ㅤࣥࣼࣷ == ㅤࣲ࣭࣫.MODEL) {
                    ㅤࣲ࣮ࣤ();
                    if (ㅤࣹ࣪ࣵ != null) {
                        if (var0) {
                            ㅤࣩࣴࣻ = ㅤࣹ࣪ࣵ;
                        } else {
                            ㅤ࣮ࣽࣨ = ㅤࣹ࣪ࣵ;
                        }

                        ㅤࣲ࣮ࣤ = ㅤࣩࣴࣻ != null && ㅤ࣮ࣽࣨ != null ? new ㅤࣱࣣ࣪(ㅤࣩࣴࣻ, ㅤ࣮ࣽࣨ, ㅤ࣫ࣼࣴ) : null;
                        ㅤ࣬ࣾࣨ();
                    }
                } else {
                    if (ㅤࣥࣼࣷ == ㅤࣲ࣭࣫.OBSERVE) {
                        if (var0) {
                            HitResult var2 = var1.hitResult;
                            if (var1.hitResult instanceof EntityHitResult) {
                                EntityHitResult var4;
                                ㅤࣻࣽࣨ.ㅤࣦࣵࣥ((ㅤࣦࣨࣻ = (var4 = (EntityHitResult)var2).getEntity()).getId());
                                var1.setCameraEntity(ㅤࣦࣨࣻ);
                                return;
                            }
                        }

                        if (!var0 && (var1.hitResult == null || var1.hitResult.getType() == Type.MISS)) {
                            return;
                        }
                    } else {
                        if (var0) {
                            HitResult var5 = var1.hitResult;
                            if (var1.hitResult instanceof BlockHitResult) {
                                BlockHitResult var3;
                                ㅤࣦࣵࣥ((var3 = (BlockHitResult)var5).getBlockPos());
                                return;
                            }
                        }

                        if (!var0 && (var1.hitResult == null || var1.hitResult.getType() == Type.MISS)) {
                            return;
                        }

                        if (var0 || var1.hitResult instanceof BlockHitResult) {
                            if (var0) {
                                ㅤࣦࣵࣥ((BlockPos)null);
                            }

                            ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(var0, ㅤࣺ࣬ࣾ.getYRot(), ㅤࣺ࣬ࣾ.getXRot());
                        }
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(@Nullable BlockPos var0) {
        if (var0 == null) {
            if (ㅤࣲࣶࣥ == null) {
                return;
            }
        } else if (var0.equals(ㅤࣲࣶࣥ)) {
            return;
        }

        ㅤࣲࣶࣥ = var0;
        ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(var0);
    }

    public static int ㅤࣩ࣭ࣨ() {
        return ㅤࣥࣼࣷ == ㅤࣲ࣭࣫.INTERACT ? ㅤࣱࣣ࣪.ㅤࣦࣨࣻ(ㅤࣹࣳࣷ) : 5;
    }

    public static boolean ㅤࣦࣵࣥ(Entity var0) {
        return ㅤࣺ࣬ࣾ() && var0 instanceof LivingEntity && Minecraft.getInstance().crosshairPickEntity == var0;
    }

    public static void ㅤࣺ࣬ࣾ(float var0) {
        Minecraft var1;
        Entity var2;
        Vec3 var3 = (var2 = (var1 = Minecraft.getInstance()).getCameraEntity()).getEyePosition(var0);
        int var4 = ㅤࣩ࣭ࣨ();
        Vec3 var8 = var3.add(var2.getViewVector(var0).scale(var4));
        BlockHitResult var5;
        double var6 = (var5 = var1.level.clip(new ClipContext(var3, var8, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, var2))).getType()
                == Type.BLOCK
            ? var3.distanceToSqr(var5.getLocation())
            : var4 * var4;
        EntityHitResult var9 = ProjectileUtil.getEntityHitResult(var2, var3, var8, new AABB(var3, var8).inflate(1.0), DroneClient::ㅤࣺ࣬ࣾ, var6);
        var1.hitResult = (HitResult)(var9 == null ? var5 : var9);
        var1.crosshairPickEntity = var9 == null ? null : var9.getEntity();
    }

    private static boolean ㅤࣺ࣬ࣾ(Entity var0) {
        return var0 != ㅤ࣯ࣴ࣪ && var0.isPickable() && !var0.isSpectator();
    }

    private static void ㅤࣦࣵࣥ(ClientTickEvent var0) {
        if (var0.phase == Phase.START) {
            Minecraft var1 = Minecraft.getInstance();

            while (GTOKeyBind.droneToggle.consumeClick()) {
                if (var1.player != null && var1.level != null && var1.screen == null && var1.isWindowActive()) {
                    ㅤࣻࣽࣨ.ㅤ࣮࣭ࣺ();
                }
            }

            if (!var1.options.keyUse.isDown()) {
                ㅤࣹࣦ࣪ = false;
            }

            if (ㅤࣺ࣬ࣾ != null) {
                if (var1.level == ㅤࣺ࣬ࣾ.level() && var1.player == ㅤ࣯ࣴ࣪ && ㅤ࣯ࣴ࣪ != null && ㅤ࣯ࣴ࣪.isAlive()) {
                    ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
                    if (ㅤࣦࣨࣻ != null) {
                        if (!ㅤࣦࣨࣻ.isRemoved() && !ㅤࣦࣵࣥ(var1.options.keyShift)) {
                            ㅤࣺ࣬ࣾ.setPos(ㅤࣦࣨࣻ.getEyePosition());
                            ㅤࣺ࣬ࣾ.setYRot(ㅤࣦࣨࣻ.getYRot());
                            ㅤࣺ࣬ࣾ.setXRot(ㅤࣦࣨࣻ.getXRot());
                        } else {
                            ㅤࣦࣨࣻ = null;
                            ㅤࣻࣽࣨ.ㅤࣦࣨࣻ();
                            var1.setCameraEntity(ㅤࣺ࣬ࣾ);
                        }
                    } else if (var1.screen == null && var1.isWindowActive() && var1.mouseHandler.isMouseGrabbed() && !var1.isPaused()) {
                        ㅤࣦࣵࣥ(var1);
                    }

                    ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ.position(), ㅤࣺ࣬ࣾ.getYRot(), ㅤࣺ࣬ࣾ.getXRot());
                    ㅤ࣪ࣳࣨ.ㅤ࣮࣭ࣺ();
                    HitResult var2;
                    BlockHitResult var3;
                    ㅤࣦࣵࣥ(
                        ㅤࣥࣼࣷ == ㅤࣲ࣭࣫.INTERACT
                                && var1.screen == null
                                && var1.isWindowActive()
                                && !var1.isPaused()
                                && var1.options.keyAttack.isDown()
                                && (var2 = var1.hitResult) instanceof BlockHitResult
                            ? (var3 = (BlockHitResult)var2).getBlockPos()
                            : null
                    );
                    ㅤࣲ࣮ࣤ();
                } else {
                    ㅤࣦࣵࣥ(true);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Minecraft var0) {
        float var1 = ㅤࣦࣵࣥ(var0.options.keyUp, var0.options.keyDown);
        float var2 = ㅤࣦࣵࣥ(var0.options.keyLeft, var0.options.keyRight);
        float var3 = ㅤࣦࣵࣥ(var0.options.keyJump, var0.options.keyShift);
        float var4;
        double var5 = -Mth.sin(var4 = ㅤࣺ࣬ࣾ.getYRot() * 0.017453292F) * var1 + Mth.cos(var4) * var2;
        double var7 = Mth.cos(var4) * var1 + Mth.sin(var4) * var2;
        double var9 = ㅤࣲ࣯ࣣ * 10.0F / Math.max(1.0, Math.sqrt(var5 * var5 + var7 * var7 + var3 * var3));
        double var11 = Mth.clamp(ㅤࣺ࣬ࣾ.getX() + var5 * var9, -2.9999983E7, 2.9999983E7);
        double var13 = Mth.clamp(ㅤࣺ࣬ࣾ.getY() + var3 * var9, -2.0E7, 2.0E7);
        double var15 = Mth.clamp(ㅤࣺ࣬ࣾ.getZ() + var7 * var9, -2.9999983E7, 2.9999983E7);
        if (var0.level.getWorldBorder().isWithinBounds(BlockPos.containing(var11, var13, var15))) {
            ㅤࣺ࣬ࣾ.setPos(var11, var13, var15);
        }
    }

    private static float ㅤࣦࣵࣥ(KeyMapping var0, KeyMapping var1) {
        return (ㅤࣦࣵࣥ(var0) ? 1 : 0) - (ㅤࣦࣵࣥ(var1) ? 1 : 0);
    }

    private static boolean ㅤࣦࣵࣥ(KeyMapping var0) {
        Key var3 = var0.getKey();
        long var1 = Minecraft.getInstance().getWindow().getWindow();
        return var3.getType() == com.mojang.blaze3d.platform.InputConstants.Type.MOUSE
            ? GLFW.glfwGetMouseButton(var1, var3.getValue()) == 1
            : var3.getType() == com.mojang.blaze3d.platform.InputConstants.Type.KEYSYM
                && var3.getValue() != InputConstants.UNKNOWN.getValue()
                && InputConstants.isKeyDown(var1, var3.getValue());
    }

    private static void ㅤࣲ࣮ࣤ() {
        if (ㅤࣺ࣬ࣾ != null && ㅤࣥࣼࣷ == ㅤࣲ࣭࣫.MODEL) {
            Minecraft var0 = Minecraft.getInstance();
            Vec3 var1;
            Vec3 var2 = (var1 = ㅤࣺ࣬ࣾ.position()).add(ㅤࣺ࣬ࣾ.getLookAngle().scale(5.0));
            BlockHitResult var3;
            BlockPos var4;
            if (!(var4 = (var3 = var0.level.clip(new ClipContext(var1, var2, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, ㅤࣺ࣬ࣾ))).getType()
                        == Type.BLOCK
                    ? var3.getBlockPos()
                    : BlockPos.containing(var1.add(ㅤࣺ࣬ࣾ.getLookAngle().scale(3.0))))
                .equals(ㅤࣹ࣪ࣵ)) {
                ㅤࣹ࣪ࣵ = var4;
            }
        } else {
            ㅤࣹ࣪ࣵ = null;
        }
    }

    private static void ㅤࣦࣵࣥ(LoggingOut var0) {
        ㅤࣦࣵࣥ(false);
    }

    private static void ㅤࣦࣵࣥ(MouseScrollingEvent var0) {
        if (ㅤࣺ࣬ࣾ() && Minecraft.getInstance().screen == null) {
            ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ + (float)var0.getScrollDelta() * 0.005F);
            var0.setCanceled(true);
        }
    }

    public record ㅤࣩࣸࣻ(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, String name) {
        public ㅤࣩࣸࣻ(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, String name) {
            this.minX = minX;
            this.minY = minY;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxY = maxY;
            this.maxZ = maxZ;
            this.name = name;
        }
    }
}
