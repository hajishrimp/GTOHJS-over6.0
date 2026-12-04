package com.gtolib.monitor;

import com.gtolib.ㅤࣰࣤࣻ;
import com.gtolib.ㅤࣲࣦࣾ;
import com.gtolib.ㅤࣩࣤ࣪;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.ㅤ࣭ࣦࣼ;
import com.gtolib.ㅤ࣯ࣦࣴ;
import com.gtolib.ㅤ࣯ࣨࣳ;
import com.gtolib.ㅤ࣯࣮ࣽ;
import com.gtolib.ㅤࣰࣶࣩ;
import com.gtolib.ㅤࣰࣻ࣪;
import com.gtolib.ㅤࣲࣸࣳ;
import com.gtolib.ㅤࣺࣴࣷ;
import com.gtolib.ㅤࣩࣵࣸ;
import com.gtolib.ㅤࣺࣣࣻ;
import com.gtolib.ㅤ࣮ࣻ࣪;
import com.gtolib.ㅤࣦ࣮ࣽ;
import com.gtolib.ㅤࣱࣶࣽ;
import com.gtolib.ㅤࣩࣾࣷ;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.Signal;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class MonitorHud {
    public static final int ㅤࣦࣵࣥ = 5;
    static final int ㅤࣺ࣬ࣾ = 10;
    private static final int ㅤࣹࣳࣷ = 1;
    private static final int ㅤࣲ࣯ࣣ = 40;
    private static final int ㅤࣲࣦࣻ = 32;
    public static final NetworkPack ㅤ࣮࣭ࣺ = NetworkPack.registerS2C(
        "gtocoreMonitorHudBoard", (var0, var1) -> ((HudBoard)var0[1]).ㅤࣦࣵࣥ(var1), (var0, var1) -> ㅤࣱࣶࣽ.ㅤࣺ࣬ࣾ(var1)
    );
    public static final NetworkPack ㅤࣦࣨࣻ = NetworkPack.registerS2C("gtocoreMonitorHudValues", MonitorHud::ㅤࣦࣵࣥ, (var0, var1) -> ㅤࣱࣶࣽ.ㅤ࣮࣭ࣺ(var1));
    public static final NetworkPack ㅤ࣯ࣴ࣪ = NetworkPack.ㅤࣺ࣬ࣾ("gtocoreMonitorHudUse", (var0, var1) -> {
        var1.writeVarInt((Integer)var0[0]);
        var1.writeVarInt((Integer)var0[1]);
        var1.writeFloat((Float)var0[2]);
        var1.writeFloat((Float)var0[3]);
        var1.writeBoolean((Boolean)var0[4]);
    }, (var0, var1) -> {
        int var2 = var1.readVarInt();
        int var3 = var1.readVarInt();
        float var4 = var1.readFloat();
        float var5 = var1.readFloat();
        boolean var6 = var1.readBoolean();
        var0.server.execute(() -> ㅤࣦࣵࣥ(var0, var2, var3, var4, var5, var6));
    });
    public static final NetworkPack OPEN = NetworkPack.registerC2S("gtocoreMonitorHudOpen", (var0, var1) -> var0.server.execute(() -> ㅤ࣭ࣤࣳ(var0)));
    static final ScopeKey<MonitorHud.ㅤ࣯ࣩࣥ> ㅤࣥࣼࣷ = ScopeKey.of("monitor_hud_host");

    private MonitorHud() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("monitor_hud", MonitorHud::ㅤࣦࣵࣥ);
    }

    public static ㅤࣩࣾࣷ ㅤࣦࣵࣥ(ServerPlayer var0) {
        return IEnhancedPlayer.of(var0).getPlayerData().ㅤࣦࣨࣻ;
    }

    public static boolean ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(var0);
    }

    public static void ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        ㅤ࣮࣭ࣺ.send(var0, ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ);
    }

    private static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1) {
        ㅤࣩࣾࣷ var2 = ㅤࣦࣵࣥ(var1);
        var0.when(() -> ㅤࣺ࣬ࣾ(var1), var2x -> {
            var2.ㅤ࣭ࣤࣳ = var1.server.getTickCount();
            MonitorHud.ㅤ࣯ࣩࣥ var3 = new MonitorHud.ㅤ࣯ࣩࣥ(var2x, var1, var2);
            var2x.provide(ㅤࣥࣼࣷ, var3);
            var2x.watch(() -> new MonitorHud.ㅤࣩࣶࣤ(HudPanels.ㅤࣦࣵࣥ(var1), ㅤࣰࣶࣩ.ㅤࣦࣵࣥ(var1), ㅤࣰࣶࣩ.ㅤࣦࣵࣥ(var1, var2)), var2xx -> {
                if (HudPanels.ㅤࣦࣵࣥ(var1, var2.ㅤࣦࣵࣥ)) {
                    ㅤ࣭ࣩࣶ(var1);
                }

                var2.ㅤࣦࣨࣻ = null;
                var2.ㅤࣰࣥࣳ.emit();
                if (var2xx.settled()) {
                    ㅤࣰࣶࣩ.ㅤࣦࣵࣥ(var1, var2, var2xx.offers());
                }
            });
            var2x.each(var3::ㅤ࣮࣭ࣺ, (var1xx, var2xx, var3x) -> ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(var1xx, var3, var3x));
        });
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1, int var2, float var3, float var4, boolean var5) {
        ㅤࣩࣾࣷ var6;
        HudBoard var7 = (var6 = ㅤࣦࣵࣥ(var0)).ㅤࣦࣵࣥ;
        if (var1 == var7.ㅤࣹࣳࣷ && ㅤࣺ࣬ࣾ(var0) && Float.isFinite(var3) && Float.isFinite(var4)) {
            long var8 = var0.server.getTickCount();
            var6.ㅤࣺ࣬ࣾ = (int)Math.min(10L, var6.ㅤࣺ࣬ࣾ + (var8 - var6.ㅤ࣮࣭ࣺ));
            var6.ㅤ࣮࣭ࣺ = var8;
            if (var6.ㅤࣺ࣬ࣾ > 0) {
                var6.ㅤࣺ࣬ࣾ--;
                HudBoard.Entry var11;
                if ((var11 = var7.ㅤࣦࣵࣥ(var2)) != null) {
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var12 = var11.card();
                    ㅤࣺࣴࣷ var15;
                    if ((var15 = ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(var0, var12.source(), var12.channel())) instanceof ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ) {
                        ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ var14 = (ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ)var15;
                        ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ var16;
                        if ((var16 = var14.channel().kind()).ㅤࣦࣵࣥ() && (!var5 || var16.ㅤࣺ࣬ࣾ()) && ㅤࣦࣵࣥ(var0, var12.source())) {
                            ㅤ࣯ࣨࣳ var13;
                            if ((var13 = ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(var14, var12.params())) != null && var13.ㅤࣦࣵࣥ(Mth.clamp(var3, 0.0F, 1.0F), Mth.clamp(var4, 0.0F, 1.0F))) {
                                MonitorHud.ㅤ࣯ࣩࣥ var10;
                                if ((var10 = ㅤࣲࣦࣻ(var0)) != null) {
                                    var10.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1) {
        ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var2;
        return var1.share() == null
            ? true
            : (var2 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server).ㅤࣦࣵࣥ(var1.share())) != null && ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var0.serverLevel(), var0.getUUID(), var2.placer());
    }

    @Nullable
    private static MonitorHud.ㅤ࣯ࣩࣥ ㅤࣲࣦࣻ(ServerPlayer var0) {
        return (MonitorHud.ㅤ࣯ࣩࣥ)GTOScopes.PLAYER.lookup(var0, ㅤࣥࣼࣷ);
    }

    private static void ㅤ࣭ࣤࣳ(ServerPlayer var0) {
        if (var0.containerMenu == var0.inventoryMenu) {
            if (!ㅤࣺ࣬ࣾ(var0)) {
                var0.displayClientMessage(Component.translatable("gtocore.monitor.hud.need_implant"), true);
            } else {
                MonitorHudEditorFactory.ㅤࣦࣵࣥ(var0);
            }
        }
    }

    public static ㅤࣩࣤ࣪ ㅤࣦࣨࣻ(ServerPlayer var0) {
        ㅤࣩࣾࣷ var1 = ㅤࣦࣵࣥ(var0);
        long var2 = var0.server.getTickCount();
        int var4 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server).ㅤࣦࣵࣥ();
        if (var1.ㅤࣦࣨࣻ != null && var2 - var1.ㅤ࣯ࣴ࣪ < 40L && var1.ㅤࣱࣳࣥ == var4) {
            return var1.ㅤࣦࣨࣻ;
        }

        ㅤࣩࣤ࣪ var5 = ㅤࣰࣥࣳ(var0);
        var1.ㅤ࣯ࣴ࣪ = var2;
        var1.ㅤࣱࣳࣥ = var4;
        if (var1.ㅤࣦࣨࣻ == null || !var1.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var5)) {
            var1.ㅤࣦࣨࣻ = var5;
        }

        return var1.ㅤࣦࣨࣻ;
    }

    private static ㅤࣩࣤ࣪ ㅤࣰࣥࣳ(ServerPlayer var0) {
        ArrayList var1 = new ArrayList();
        ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2 = ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0);
        ArrayList var3;
        ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var3 = new ArrayList(), var2, true);
        HudPanels.ㅤࣦࣵࣥ(var3, var0);
        var1.add(ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var3));
        ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var1, null, null, var2, true);
        HudPanels.ㅤࣺ࣬ࣾ(var1, var0);
        MinecraftServer var11 = var0.server;
        ㅤ࣯ࣦࣴ var12;
        Iterator var4 = (var12 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server)).ㅤࣺ࣬ࣾ(var0.getUUID()).iterator();

        while (var4.hasNext()) {
            Entry var5;
            UUID var6 = (UUID)(var5 = (Entry)var4.next()).getKey();
            ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var13;
            Component var7 = ㅤࣦࣵࣥ(var13 = (ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ)var5.getValue());
            var12.ㅤࣺ࣬ࣾ(var11, var6, var13);
            ㅤ࣯࣮ࣽ var8 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var11, var6, var13);
            ServerLevel var9 = var11.getLevel(var13.dim());
            if (var8 != null && var9 != null) {
                if (var8.ㅤࣦࣵࣥ(var0.getUUID())) {
                    boolean var10;
                    if (!(var10 = ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var9, var0.getUUID(), var8.ㅤࣲ࣯ࣣ))) {
                        ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var1, var6, var7, new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var9, var8.ㅤࣲ࣯ࣣ, null, null), false);
                    }

                    ㅤࣩࣤ࣪.ㅤࣦࣵࣥ(var1, var9, ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var9).ㅤࣦࣵࣥ(var13.pos(), var13.side(), var8), var8.ㅤࣲ࣯ࣣ, var6, var7, !var10);
                }
            } else if (var12.ㅤࣦࣵࣥ(var6) != null) {
                var1.add(
                    new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(
                        Component.translatable("gtocore.monitor.group.shared.unloaded", new Object[]{var7}),
                        new ItemStack(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣮࣭ࣺ()),
                        false,
                        List.of()
                    )
                );
            }
        }

        return new ㅤࣩࣤ࣪(var1);
    }

    public static Component ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1) {
        return ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(var0, var1);
    }

    public static Component ㅤࣦࣵࣥ(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var0) {
        if (!var0.label().isEmpty()) {
            return Component.literal(var0.label());
        }

        BlockPos var1 = var0.pos();
        return Component.translatable("gtocore.monitor.share.default_label", new Object[]{var1.getX(), var1.getY(), var1.getZ()});
    }

    private static boolean ㅤࣦࣵࣥ(ServerPlayer var0, int var1) {
        return ㅤࣺ࣬ࣾ(var0) && ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ.ㅤࣹࣳࣷ == var1;
    }

    private static void ㅤ࣭ࣩࣶ(ServerPlayer var0) {
        ㅤࣩࣾࣷ var1;
        (var1 = ㅤࣦࣵࣥ(var0)).ㅤࣦࣵࣥ.ㅤࣹࣳࣷ++;
        ㅤ࣮࣭ࣺ.send(var0, var1.ㅤࣦࣵࣥ);
        MonitorHud.ㅤ࣯ࣩࣥ var2;
        if ((var2 = ㅤࣲࣦࣻ(var0)) != null) {
            var2.ㅤ࣮࣭ࣺ.emit();
        }
    }

    private static void ㅤࣹࣦ࣪(ServerPlayer var0) {
        ㅤࣩࣾࣷ var1;
        if ((var1 = ㅤࣦࣵࣥ(var0)).ㅤࣲ࣯ࣣ != var1.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ) {
            var1.ㅤࣥࣼࣷ.clear();
            var1.ㅤࣹࣳࣷ.clear();
        }

        var1.ㅤࣥࣼࣷ.push(List.copyOf(var1.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ));
        if (var1.ㅤࣥࣼࣷ.size() > 32) {
            var1.ㅤࣥࣼࣷ.removeLast();
        }

        var1.ㅤࣹࣳࣷ.clear();
    }

    private static void ㅤࣲࣶࣥ(ServerPlayer var0) {
        ㅤ࣭ࣩࣶ(var0);
        ㅤࣩࣾࣷ var10000 = ㅤࣦࣵࣥ(var0);
        var10000.ㅤࣲ࣯ࣣ = var10000.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ;
    }

    public static boolean ㅤ࣯ࣴ࣪(ServerPlayer var0) {
        ㅤࣩࣾࣷ var1;
        return !(var1 = ㅤࣦࣵࣥ(var0)).ㅤࣥࣼࣷ.isEmpty() && var1.ㅤࣲ࣯ࣣ == var1.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ;
    }

    public static boolean ㅤࣱࣳࣥ(ServerPlayer var0) {
        ㅤࣩࣾࣷ var1;
        return !(var1 = ㅤࣦࣵࣥ(var0)).ㅤࣹࣳࣷ.isEmpty() && var1.ㅤࣲ࣯ࣣ == var1.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ;
    }

    public static void ㅤࣥࣼࣷ(ServerPlayer var0) {
        ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ(var0).ㅤࣥࣼࣷ, ㅤࣦࣵࣥ(var0).ㅤࣹࣳࣷ);
    }

    public static void ㅤࣹࣳࣷ(ServerPlayer var0) {
        ㅤࣦࣵࣥ(var0, ㅤࣦࣵࣥ(var0).ㅤࣹࣳࣷ, ㅤࣦࣵࣥ(var0).ㅤࣥࣼࣷ);
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, ArrayDeque<List<HudBoard.Entry>> var1, ArrayDeque<List<HudBoard.Entry>> var2) {
        ㅤࣩࣾࣷ var3 = ㅤࣦࣵࣥ(var0);
        if (ㅤࣺ࣬ࣾ(var0) && !var1.isEmpty()) {
            if (var3.ㅤࣲ࣯ࣣ != var3.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ) {
                var3.ㅤࣥࣼࣷ.clear();
                var3.ㅤࣹࣳࣷ.clear();
            } else {
                var2.push(List.copyOf(var3.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ));
                List var4 = (List)var1.pop();
                var3.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ.clear();
                var3.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ.addAll(var4);
                ㅤࣲࣶࣥ(var0);
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(@Nullable ㅤࣰࣻ࣪ var0, String var1, int var2, int var3) {
        if (var0 == null || var2 > 24 || var3 > 24) {
            return false;
        }

        HudPanels.ㅤࣩࣸࣻ var4;
        return var0 == ㅤࣰࣻ࣪.ㅤࣲ࣯ࣣ
            ? (var4 = HudPanels.ㅤࣺ࣬ࣾ(var1)) != null && var2 >= var4.minWidth() && var3 >= var4.minHeight()
            : var2 >= var0.minWidth() && var3 >= var0.minHeight();
    }

    private static boolean ㅤࣦࣵࣥ(int var0, int var1, int var2) {
        return var0 >= 0 && var0 < 9 && Math.abs(var1) <= 8192 && Math.abs(var2) <= 8192;
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, MonitorHud.ㅤࣩࣸࣻ var1) {
        if (ㅤࣦࣵࣥ(var0, var1.revision())) {
            HudBoard var2 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ;
            ㅤࣰࣻ࣪ var3 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var1.kind());
            if (var2.ㅤࣲࣦࣻ.size() < 32 && ㅤࣦࣵࣥ(var3, var1.channel(), var1.w(), var1.h()) && ㅤࣦࣵࣥ(var1.anchor(), var1.x(), var1.y())) {
                if (var1.source().ㅤࣺ࣬ࣾ()) {
                    if (!var3.ㅤࣺ࣬ࣾ()) {
                        return;
                    }
                } else if (ㅤࣦࣨࣻ(var0).ㅤࣦࣵࣥ(var1.source(), var1.channel(), var1.kind()) == null) {
                    return;
                }

                ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var4 = var3.ㅤࣺ࣬ࣾ() ? var3.ㅤࣦࣵࣥ("") : ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ;
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var5 = new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(
                    var2.ㅤࣦࣵࣥ(), var1.kind(), var1.source(), var1.source().ㅤࣺ࣬ࣾ() ? var3.ㅤ࣮࣭ࣺ() : var1.channel(), var1.x(), var1.y(), var1.w(), var1.h(), var4
                );
                ㅤࣹࣦ࣪(var0);
                var2.ㅤࣲࣦࣻ.add(new HudBoard.Entry(var5, var1.anchor()));
                ㅤࣲࣶࣥ(var0);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, MonitorHud.ㅤ࣮ࣤ࣪ var1) {
        if (ㅤࣦࣵࣥ(var0, var1.revision())) {
            HudBoard var2;
            int var3;
            if ((var3 = (var2 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ).ㅤࣺ࣬ࣾ(var1.id())) >= 0 && ㅤࣦࣵࣥ(var1.anchor(), var1.x(), var1.y())) {
                HudBoard.Entry var4;
                if (ㅤࣦࣵࣥ(ㅤࣰࣻ࣪.ㅤࣦࣵࣥ((var4 = var2.ㅤࣲࣦࣻ.get(var3)).card().kind()), var4.card().channel(), var1.w(), var1.h())) {
                    ㅤࣹࣦ࣪(var0);
                    var2.ㅤࣲࣦࣻ.set(var3, new HudBoard.Entry(var4.card().ㅤࣦࣵࣥ(var1.x(), var1.y(), var1.w(), var1.h()), var1.anchor(), var4.interactionOnly()));
                    ㅤࣲࣶࣥ(var0);
                }
            }
        }
    }

    public static void ㅤࣲ࣯ࣣ(ServerPlayer var0) {
        if (ㅤࣺ࣬ࣾ(var0)) {
            HudBoard var1 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ;
            ArrayList var2 = new ArrayList(var1.ㅤࣲࣦࣻ.size());

            for (HudBoard.Entry var4 : var1.ㅤࣲࣦࣻ) {
                if (!ㅤࣺ࣬ࣾ(var0, var4.card())) {
                    var2.add(var4);
                }
            }

            if (var2.size() != var1.ㅤࣲࣦࣻ.size()) {
                ㅤࣹࣦ࣪(var0);
                var1.ㅤࣲࣦࣻ.clear();
                var1.ㅤࣲࣦࣻ.addAll(var2);
                ㅤࣲࣶࣥ(var0);
            }
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(ServerPlayer var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1) {
        ㅤࣺࣴࣷ var2;
        ㅤࣺࣴࣷ.ㅤࣣࣵࣼ var3;
        HudPanels.ㅤࣩࣸࣻ var4;
        return HudPanels.isPanel(var1)
            ? (var4 = HudPanels.ㅤࣺ࣬ࣾ(var1.channel())) == null || !var4.ㅤࣦࣵࣥ(var0)
            : (var2 = ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(var0, var1.source(), var1.channel())) instanceof ㅤࣺࣴࣷ.ㅤࣣࣵࣼ && (var3 = (ㅤࣺࣴࣷ.ㅤࣣࣵࣼ)var2).ㅤࣦࣵࣥ();
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, MonitorHud.ㅤࣺࣾࣴ var1) {
        if (ㅤࣦࣵࣥ(var0, var1.revision())) {
            HudBoard var2;
            int var3;
            if ((var3 = (var2 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ).ㅤࣺ࣬ࣾ(var1.id())) >= 0) {
                ㅤࣹࣦ࣪(var0);
                var2.ㅤࣲࣦࣻ.remove(var3);
                ㅤࣲࣶࣥ(var0);
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1, boolean var2) {
        if (ㅤࣺ࣬ࣾ(var0)) {
            HudBoard var3;
            if ((var1 = (var3 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ).ㅤࣺ࣬ࣾ(var1)) >= 0) {
                HudBoard.Entry var4;
                if ((var4 = var3.ㅤࣲࣦࣻ.get(var1)).interactionOnly() != var2) {
                    ㅤࣹࣦ࣪(var0);
                    var3.ㅤࣲࣦࣻ.set(var1, new HudBoard.Entry(var4.card(), var4.anchor(), var2));
                    ㅤࣲࣶࣥ(var0);
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var2) {
        if (ㅤࣺ࣬ࣾ(var0)) {
            HudBoard var3;
            if ((var1 = (var3 = ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ).ㅤࣺ࣬ࣾ(var1)) >= 0) {
                HudBoard.Entry var4 = var3.ㅤࣲࣦࣻ.get(var1);
                if (!(var2 = var2.ㅤࣦࣵࣥ(ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var4.card().kind()))).equals(var4.card().params())) {
                    ㅤࣹࣦ࣪(var0);
                    var3.ㅤࣲࣦࣻ.set(var1, var4.ㅤࣦࣵࣥ(var4.card().ㅤࣦࣵࣥ(var2)));
                    ㅤࣲࣶࣥ(var0);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Object[] var0, FriendlyByteBuf var1) {
        var1.writeVarInt((Integer)var0[1]);
        Int2ObjectOpenHashMap var3 = (Int2ObjectOpenHashMap)var0[2];
        var1.writeVarInt(var3.size());
        ObjectIterator var4 = var3.int2ObjectEntrySet().iterator();

        while (var4.hasNext()) {
            it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry var2 = (it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry)var4.next();
            var1.writeVarInt(var2.getIntKey());
            ㅤ࣬ࣷࣾ.ㅤࣦࣵࣥ(var1, (ㅤ࣬ࣷࣾ)var2.getValue());
        }
    }

    public record ㅤ࣮ࣤ࣪(int revision, int id, int anchor, int x, int y, int w, int h) {
        public ㅤ࣮ࣤ࣪(int revision, int id, int anchor, int x, int y, int w, int h) {
            this.revision = revision;
            this.id = id;
            this.anchor = anchor;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }
    }

    record ㅤࣩࣶࣤ(List<String> seeds, List<ㅤࣰࣶࣩ.ㅤࣩࣸࣻ> offers, boolean settled) {
        ㅤࣩࣶࣤ(List<String> seeds, List<ㅤࣰࣶࣩ.ㅤࣩࣸࣻ> offers, boolean settled) {
            this.seeds = seeds;
            this.offers = offers;
            this.settled = settled;
        }
    }

    static final class ㅤ࣯ࣩࣥ implements ㅤ࣮ࣻ࣪.ㅤࣩࣸࣻ {
        private final ServerPlayer ㅤࣦࣵࣥ;
        private final ㅤࣩࣾࣷ ㅤࣺ࣬ࣾ;
        final Signal ㅤ࣮࣭ࣺ = new Signal();
        final ㅤࣦ࣮ࣽ ㅤࣦࣨࣻ;

        ㅤ࣯ࣩࣥ(Scope var1, ServerPlayer var2, ㅤࣩࣾࣷ var3) {
            this.ㅤࣦࣵࣥ = var2;
            this.ㅤࣺ࣬ࣾ = var3;
            this.ㅤࣦࣨࣻ = new ㅤࣦ࣮ࣽ(var1, var2x -> MonitorHud.ㅤࣦࣨࣻ.send(var2, var3.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ, var2x));
        }

        private Int2ObjectMap<ㅤ࣮ࣻ࣪.ㅤ࣯ࣩࣥ> ㅤ࣮࣭ࣺ() {
            this.ㅤ࣮࣭ࣺ.track();
            return ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ.ㅤࣲࣦࣻ, HudBoard.Entry::card, HudPanels::isPanel);
        }

        @Override
        public ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ㅤ࣮ࣻ࣪.ㅤ࣯ࣩࣥ var1) {
            return ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1.source(), var1.channel());
        }

        @Override
        public ㅤࣦ࣮ࣽ ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣨࣻ;
        }

        @Override
        public boolean ㅤࣺ࣬ࣾ() {
            return true;
        }
    }

    public record ㅤࣩࣸࣻ(int revision, int anchor, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind) {
        public ㅤࣩࣸࣻ(int revision, int anchor, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind) {
            this.revision = revision;
            this.anchor = anchor;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.source = source;
            this.channel = channel;
            this.kind = kind;
        }
    }

    public record ㅤࣺࣾࣴ(int revision, int id) {
        public ㅤࣺࣾࣴ(int revision, int id) {
            this.revision = revision;
            this.id = id;
        }
    }
}
