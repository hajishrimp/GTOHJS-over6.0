package com.gtolib.api.scope;

import com.gtocore.api.research.scanning.DataScanningManager.Unscannable;
import com.gtocore.common.data.StarMapDysonSync;
import com.gtocore.common.forge.ForgeCommonEvent;
import com.gtocore.common.item.misc.WingTrails;
import com.gtocore.eio_travel.TravelEvents;
import com.gtolib.ㅤࣦࣧࣳ;
import com.gtolib.ㅤࣨ࣪ࣥ;
import com.gtolib.ㅤࣲࣵࣥ;
import com.gtolib.ㅤࣩࣵࣸ;
import com.gtolib.ㅤࣻ࣪ࣽ;
import com.gtolib.ㅤࣼࣸࣻ;
import com.gtolib.api.beam.BeamManager;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.OrganService;
import com.gtolib.api.player.PlayerData;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.api.wireless.ReceiverTransmitterHandler;
import com.gtolib.api.wireless.energy.GridEquipmentNetwork;
import com.gtolib.implant.Implants;
import com.gtolib.monitor.MonitorHud;
import com.gtolib.monitor.sources.PowerLossLedger;
import com.gtolib.quest.QuestServer;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.logging.LogUtils;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeKind;
import com.suried.gtoutils.schedule.ScopeKind.Control;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent.Clone;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.minecraftforge.event.level.LevelEvent.Load;
import net.minecraftforge.event.level.LevelEvent.Unload;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import org.slf4j.Logger;

public final class GTOScopes {
    private static final Logger ㅤࣱࣳࣥ = LogUtils.getLogger();
    private static final Control<MinecraftServer> ㅤࣥࣼࣷ = ScopeKind.byIdentity("server");
    private static final Control<ServerLevel> ㅤࣹࣳࣷ = ScopeKind.byIdentity("level");
    private static final Control<ServerPlayer> ㅤࣲ࣯ࣣ = ScopeKind.byIdentity("player");
    private static final Control<ServerPlayer> ㅤࣲࣦࣻ = ScopeKind.byIdentity("presence");
    public static final ScopeKind<MinecraftServer> SERVER = ㅤࣥࣼࣷ.kind();
    public static final ScopeKind<ServerLevel> LEVEL = ㅤࣹࣳࣷ.kind();
    public static final ScopeKind<ServerPlayer> PLAYER = ㅤࣲ࣯ࣣ.kind();
    public static final ScopeKind<ServerPlayer> PRESENCE = ㅤࣲࣦࣻ.kind();
    public static final ScopeKind<ㅤࣨ࣪ࣥ> ㅤ࣯ࣴ࣪ = ㅤࣩࣵࣸ.ㅤࣺ࣬ࣾ;
    private static final int ㅤ࣭ࣤࣳ = 1200;
    private static final int ㅤࣰࣥࣳ = 4;
    private static final int ㅤ࣭ࣩࣶ = 8;
    private static final int ㅤࣹࣦ࣪ = 8;

    private GTOScopes() {
    }

    public static void init() {
        IEventBus var0;
        (var0 = MinecraftForge.EVENT_BUS)
            .addListener(EventPriority.HIGHEST, false, ServerAboutToStartEvent.class, var0x -> ㅤࣥࣼࣷ.open(var0x.getServer(), Schedulers.server()));
        var0.addListener(EventPriority.HIGHEST, false, ServerStoppedEvent.class, var0x -> {
            ㅤࣲ࣯ࣣ.closeAll();
            ㅤࣹࣳࣷ.closeAll();
            ㅤࣥࣼࣷ.closeAll();
        });
        var0.addListener(EventPriority.HIGHEST, false, Load.class, var0x -> {
            LevelAccessor var1;
            if ((var1 = var0x.getLevel()) instanceof ServerLevel) {
                ServerLevel var2 = (ServerLevel)var1;
                ㅤࣹࣳࣷ.open(var2, Schedulers.of(var2));
            }
        });
        var0.addListener(EventPriority.LOWEST, false, Unload.class, var0x -> {
            LevelAccessor var1;
            if ((var1 = var0x.getLevel()) instanceof ServerLevel) {
                ServerLevel var2 = (ServerLevel)var1;
                ㅤࣹࣳࣷ.close(var2);
            }
        });
        var0.addListener(EventPriority.LOW, false, PlayerLoggedInEvent.class, var0x -> {
            Player var1;
            if ((var1 = var0x.getEntity()) instanceof ServerPlayer) {
                ServerPlayer var2 = (ServerPlayer)var1;
                ㅤࣲ࣯ࣣ.open(var2, Schedulers.server());
            }
        });
        var0.addListener(EventPriority.LOW, false, PlayerRespawnEvent.class, var0x -> {
            Player var1;
            if ((var1 = var0x.getEntity()) instanceof ServerPlayer) {
                ServerPlayer var2 = (ServerPlayer)var1;
                ㅤࣲ࣯ࣣ.open(var2, Schedulers.server());
            }
        });
        var0.addListener(EventPriority.NORMAL, false, Clone.class, var0x -> {
            Player var1;
            if ((var1 = var0x.getOriginal()) instanceof ServerPlayer) {
                ServerPlayer var2 = (ServerPlayer)var1;
                ㅤࣲ࣯ࣣ.close(var2);
            }
        });
        var0.addListener(EventPriority.NORMAL, false, PlayerLoggedOutEvent.class, var0x -> {
            Player var1;
            if ((var1 = var0x.getEntity()) instanceof ServerPlayer) {
                ServerPlayer var2 = (ServerPlayer)var1;
                ㅤࣲ࣯ࣣ.close(var2);
            }
        });
        TeamSignal.ㅤࣦࣵࣥ();
        SERVER.install("player_sweep", GTOScopes::ㅤࣦࣵࣥ);
        ㅤࣼࣸࣻ.ㅤࣦࣵࣥ();
        PlayerData.ㅤ࣮࣭ࣺ();
        PlayerAttributes.ㅤࣺ࣬ࣾ();
        OrganService.ㅤࣦࣵࣥ();
        Implants.ㅤࣺ࣬ࣾ();
        ㅤࣩࣵࣸ.ㅤࣦࣵࣥ();
        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ();
        MonitorHud.ㅤࣦࣵࣥ();
        GridEquipmentNetwork.ㅤࣦࣵࣥ();
        PowerLossLedger.ㅤࣦࣵࣥ();
        WingTrails.install();
        StarMapDysonSync.install();
        ReceiverTransmitterHandler.ㅤࣦࣨࣻ();
        QuestServer.ㅤࣹࣳࣷ();
        BeamManager.ㅤࣦࣨࣻ();
        ㅤࣦࣧࣳ.ㅤࣦࣨࣻ();
        TravelEvents.install();
        ForgeCommonEvent.install();
        Unscannable.install();
        ㅤࣲࣵࣥ.ㅤࣦࣵࣥ();
        PLAYER.install("presence", (var0x, var1) -> var0x.select(() -> ㅤࣦࣵࣥ(var1), (var1x, var2) -> ㅤࣲࣦࣻ.bind(var1, var1x)));
    }

    private static ServerLevel ㅤࣦࣵࣥ(ServerPlayer var0) {
        IEnhancedPlayer.of(var0).getPlayerData().ㅤࣱࣳࣥ.track();
        return var0.serverLevel();
    }

    public static Scope ㅤࣦࣵࣥ(ServerLevel var0) {
        Scope var1;
        return (var1 = LEVEL.get(var0)) != null ? var1 : ㅤࣹࣳࣷ.open(var0, Schedulers.of(var0));
    }

    public static LiteralArgumentBuilder<CommandSourceStack> command() {
        return (LiteralArgumentBuilder<CommandSourceStack>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal("scopes")
                    .requires(var0 -> var0.hasPermission(2)))
                .executes(var0 -> {
                    String var1 = ㅤࣦࣵࣥ(((CommandSourceStack)var0.getSource()).getServer());
                    ((CommandSourceStack)var0.getSource()).sendSuccess(() -> Component.literal(var1), false);
                    return 1;
                }))
            .then(Commands.literal("dump").executes(var0 -> {
                ㅤࣱࣳࣥ.info("Scope tree:\n{}", ㅤࣺ࣬ࣾ(((CommandSourceStack)var0.getSource()).getServer()));
                ((CommandSourceStack)var0.getSource()).sendSuccess(() -> Component.literal("Scope tree written to the log"), false);
                return 1;
            }));
    }

    private static String ㅤࣦࣵࣥ(MinecraftServer var0) {
        StringBuilder var1;
        (var1 = new StringBuilder())
            .append("Scopes alive: ")
            .append(Scope.liveCount())
            .append(", failures: ")
            .append(Scope.failureCount())
            .append(", misuse: ")
            .append(Scope.anomalyCount());
        ㅤࣦࣵࣥ(var1, SERVER);
        ㅤࣦࣵࣥ(var1, LEVEL);
        ㅤࣦࣵࣥ(var1, PLAYER);
        ㅤࣦࣵࣥ(var1, PRESENCE);
        ㅤࣦࣵࣥ(var1, ㅤ࣯ࣴ࣪);
        ㅤࣦࣵࣥ(var1, var0);
        List var3 = Scope.recentFailures();

        for (int var2 = Math.max(0, var3.size() - 8); var2 < var3.size(); var2++) {
            var1.append("\n- ").append((String)var3.get(var2));
        }

        return var1.toString();
    }

    private static void ㅤࣦࣵࣥ(StringBuilder var0, ScopeKind<?> var1) {
        int[] var2 = new int[]{0};
        var1.forEach((var1x, var2x) -> var2[0] += var2x.size());
        var0.append('\n').append(var1.name()).append(": ").append(var1.size()).append(" instances, ").append(var2[0]).append(" scopes");
    }

    private static void ㅤࣦࣵࣥ(StringBuilder var0, MinecraftServer var1) {
        Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();
        ArrayList var3 = new ArrayList();
        int[] var4 = new int[]{0};
        Iterator var6 = var1.getAllLevels().iterator();

        while (var6.hasNext()) {
            Schedulers.of((ServerLevel)var6.next()).forEachScope(var3x -> {
                Object var4x;
                if ((var4x = (MachineScopeTrait)var3x.label()) instanceof MachineScopeTrait) {
                    var4x = var4x;
                    var4[0]++;
                    var2.addTo(var4x.getMachine().getDefinition().getId(), 1);
                    if (var4x.getMachine().isRemoved() && var3.size() < 8) {
                        var3.add(var3x.name());
                    }
                }
            });
        }

        var0.append("\nmachine: ").append(var4[0]).append(" scopes in ").append(var2.size()).append(" types");
        ArrayList var7;
        (var7 = new ArrayList(var2.object2IntEntrySet())).sort((var0x, var1x) -> Integer.compare(var1x.getIntValue(), var0x.getIntValue()));

        for (int var5 = 0; var5 < Math.min(8, var7.size()); var5++) {
            var0.append("\n  ").append(((Entry)var7.get(var5)).getKey()).append(": ").append(((Entry)var7.get(var5)).getIntValue());
        }

        for (String var8 : var3) {
            var0.append("\n  LEAK scope outlived its machine: ").append(var8);
        }
    }

    private static String ㅤࣺ࣬ࣾ(MinecraftServer var0) {
        StringBuilder var1 = new StringBuilder();
        Schedulers.server().forEachScope(var1x -> var1x.dump(var1, 4));
        Iterator var2 = var0.getAllLevels().iterator();

        while (var2.hasNext()) {
            Schedulers.of((ServerLevel)var2.next()).forEachScope(var1x -> {
                if (!(var1x.label() instanceof MachineScopeTrait)) {
                    var1x.dump(var1, 4);
                }
            });
        }

        ㅤࣦࣵࣥ(var1, var0);
        return var1.toString();
    }

    private static void ㅤࣦࣵࣥ(Scope var0, MinecraftServer var1) {
        var0.repeat(Cadence.every(1200), () -> PLAYER.forEach((var1x, var2) -> {
            if (var1x.isRemoved() && var1.getPlayerList().getPlayer(var1x.getUUID()) != var1x) {
                ㅤࣲ࣯ࣣ.close(var1x);
            }
        }));
    }
}
