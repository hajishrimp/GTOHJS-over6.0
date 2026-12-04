package com.gtolib.quest;

import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣦࣩࣻ;
import com.gtolib.ㅤ࣪࣫ࣻ;
import com.gtolib.ㅤ࣫ࣻࣥ;
import com.gtolib.ㅤࣲ࣯ࣣ;
import com.gtolib.ㅤࣺ࣭ࣽ;
import com.gtolib.ㅤࣣࣾࣽ;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.scope.GTOScopes;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.TagsUpdatedEvent;
import net.minecraftforge.event.TagsUpdatedEvent.UpdateCause;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent.Open;
import net.minecraftforge.event.entity.player.PlayerEvent.Clone;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.minecraftforge.event.level.LevelEvent.Load;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class QuestServer {
    @Nullable
    private static MinecraftServer ㅤࣦࣵࣥ;
    @Nullable
    private static ㅤࣣࣾࣽ ㅤࣺ࣬ࣾ;

    private QuestServer() {
    }

    public static void init() {
        IEventBus var0;
        (var0 = MinecraftForge.EVENT_BUS).addListener(EventPriority.HIGH, QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        var0.addListener(QuestServer::ㅤࣦࣵࣥ);
        ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ();
        QuestLedger.ㅤ࣮࣭ࣺ();
        QuestMilestones.ㅤࣦࣵࣥ();
        ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ();
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        return ㅤࣺ࣬ࣾ != null;
    }

    @Nullable
    public static ㅤࣱࣤࣸ ㅤࣦࣵࣥ(UUID var0) {
        ㅤࣣࣾࣽ var1 = ㅤࣺ࣬ࣾ;
        return ㅤࣺ࣬ࣾ == null ? null : var1.ㅤࣺ࣬ࣾ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var0));
    }

    @Nullable
    public static ㅤࣱࣤࣸ ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤࣱࣤࣸ var1;
        return (var1 = ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var0)) != null ? var1 : ㅤࣦࣵࣥ(var0.getUUID());
    }

    public static boolean ㅤࣦࣵࣥ(UUID var0, Quest var1) {
        ㅤࣱࣤࣸ var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) != null && var2.ㅤࣺ࣬ࣾ((QuestObject)var1);
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0, Quest var1) {
        ㅤࣱࣤࣸ var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) != null && var2.ㅤࣺ࣬ࣾ((QuestObject)var1);
    }

    public static ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ(UUID var0) {
        return ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var0);
    }

    @Nullable
    public static MinecraftServer ㅤ࣮࣭ࣺ() {
        return ㅤࣦࣵࣥ;
    }

    @Nullable
    static ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        ㅤࣣࣾࣽ var1 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ == null) {
            return null;
        }

        ㅤࣱࣤࣸ var2;
        return (var2 = ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var0)) != null ? var2 : var1.ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var0.getUUID()));
    }

    @Nullable
    static ㅤࣣࣾࣽ ㅤࣦࣨࣻ() {
        return ㅤࣺ࣬ࣾ;
    }

    static long ㅤ࣯ࣴ࣪() {
        MinecraftServer var0 = ㅤࣦࣵࣥ;
        return ㅤࣦࣵࣥ == null ? 0L : var0.overworld().getGameTime();
    }

    public static void ㅤࣱࣳࣥ() {
        ㅤࣣࣾࣽ var0 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            var0.setDirty();
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0, ItemStack var1) {
        ㅤࣣࣾࣽ var2 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null && !var1.isEmpty()) {
            var2.ㅤࣦࣵࣥ(var0, var1);
        }
    }

    private static void ㅤࣦࣨࣻ(ServerPlayer var0) {
        ㅤࣣࣾࣽ var1 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            ObjectArrayList var3;
            if ((var3 = var1.ㅤ࣮࣭ࣺ(var0.getUUID())) != null) {
                for (int var2 = 0; var2 < var3.size(); var2++) {
                    ItemHandlerHelper.giveItemToPlayer(var0, (ItemStack)var3.get(var2));
                }
            }
        }
    }

    public static void ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        ㅤࣣࣾࣽ var1 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            UUID var2 = ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var0.getUUID());
            ㅤࣱࣤࣸ var3 = var1.ㅤࣦࣵࣥ(var2);
            QuestNetwork.ㅤࣦࣵࣥ(var0, var3);
            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var0, var2, var3);
            if (var0.isAlive()) {
                ㅤࣦࣨࣻ(var0);
            }

            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var3);
        }
    }

    @Internal
    public static void ㅤࣥࣼࣷ() {
        if (ㅤࣺ࣬ࣾ != null && ㅤࣦࣵࣥ != null) {
            QuestMilestones.ㅤࣦࣨࣻ();
            ㅤ࣫ࣻࣥ.ㅤ࣮࣭ࣺ();
            ㅤ࣪࣫ࣻ.ㅤࣺ࣬ࣾ();
        }
    }

    @Internal
    public static int rebuildBook(Runnable var0) {
        ㅤࣣࣾࣽ var1 = ㅤࣺ࣬ࣾ;
        MinecraftServer var2 = ㅤࣦࣵࣥ;
        ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ();
        if (var1 != null && var2 != null) {
            int var5 = var1.ㅤࣦࣵࣥ(() -> QuestBook.rebuild(var0));
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ();
            QuestMilestones.ㅤࣦࣨࣻ();
            ㅤ࣫ࣻࣥ.ㅤ࣮࣭ࣺ();
            ㅤ࣪࣫ࣻ.ㅤࣺ࣬ࣾ();

            for (ServerPlayer var3 : var2.getPlayerList().getPlayers()) {
                ㅤࣱࣤࣸ var4 = var1.ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var3.getUUID()));
                QuestNetwork.ㅤࣦࣵࣥ(var3, var4);
                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var3, var4);
            }

            return var5;
        } else {
            QuestBook.rebuild(var0);
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ();
            return 0;
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0, UUID var1) {
        ㅤࣣࣾࣽ var2 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var2.ㅤࣦࣵࣥ(var1), var2.ㅤࣦࣵࣥ(var0), var1);
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0, UUID var1, @Nullable ServerPlayer var2) {
        ㅤࣣࣾࣽ var3 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var3.ㅤࣦࣵࣥ(var1), var3.ㅤࣦࣵࣥ(var0), var2);
        }
    }

    public static void ㅤࣦࣵࣥ(UUID var0, UUID var1, UUID var2) {
        ㅤࣣࣾࣽ var3 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ(var3.ㅤࣦࣵࣥ(var1), var3.ㅤࣦࣵࣥ(var0), var2);
        }
    }

    public static void ㅤࣺ࣬ࣾ(UUID var0, UUID var1) {
        ㅤࣣࣾࣽ var2 = ㅤࣺ࣬ࣾ;
        if (ㅤࣺ࣬ࣾ != null) {
            ㅤࣱࣤࣸ var3 = var2.ㅤࣦࣵࣥ(var1);
            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var0, var1, var3);
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var3);
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(var0);
        }
    }

    private static void ㅤࣦࣵࣥ(Load var0) {
        LevelAccessor var1;
        ServerLevel var2;
        if ((var1 = var0.getLevel()) instanceof ServerLevel && (var2 = (ServerLevel)var1).dimension() == Level.OVERWORLD && QuestBook.isReady()) {
            MinecraftServer var3 = var2.getServer();
            if (ㅤࣺ࣬ࣾ == null || ㅤࣦࣵࣥ != var3) {
                ㅤࣦࣵࣥ = var3;
                ㅤࣺ࣬ࣾ = ㅤࣣࣾࣽ.ㅤࣦࣵࣥ(var2.getDataStorage());
                QuestLedger.ㅤࣦࣵࣥ(var3, ㅤࣺ࣬ࣾ, var2.getGameTime());
                QuestMilestones.ㅤ࣮࣭ࣺ();
                ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ();
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerStoppedEvent var0) {
        ㅤࣦࣵࣥ = null;
        ㅤࣺ࣬ࣾ = null;
        ㅤ࣫ࣻࣥ.ㅤࣺ࣬ࣾ();
        ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ();
        ㅤࣦࣩࣻ.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(ServerTickEvent var0) {
        if (var0.phase == Phase.END && ㅤࣺ࣬ࣾ != null) {
            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var0.getServer().getTickCount());
            QuestMilestones.ㅤࣦࣵࣥ(var0.getServer(), var0.getServer().getTickCount());
            ㅤ࣪࣫ࣻ.ㅤࣦࣵࣥ(var0.getServer().getTickCount());
            ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ();
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerLoggedOutEvent var0) {
        Player var1;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var2;
            ㅤ࣫ࣻࣥ.ㅤࣦࣨࣻ(var2 = (ServerPlayer)var1);
        }
    }

    private static void ㅤࣦࣵࣥ(Clone var0) {
        Player var1;
        ServerPlayer var2;
        if (ㅤࣺ࣬ࣾ != null && (var1 = var0.getEntity()) instanceof ServerPlayer && !((var2 = (ServerPlayer)var1) instanceof FakePlayer)) {
            ㅤ࣫ࣻࣥ.ㅤ࣮࣭ࣺ(var2);
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerRespawnEvent var0) {
        Player var1;
        ServerPlayer var2;
        if (ㅤࣺ࣬ࣾ != null && (var1 = var0.getEntity()) instanceof ServerPlayer && !((var2 = (ServerPlayer)var1) instanceof FakePlayer)) {
            var2.server.execute(() -> {
                if (var2.isAlive() && !var2.isRemoved()) {
                    ㅤࣦࣨࣻ(var2);
                }
            });
        }
    }

    public static void ㅤࣹࣳࣷ() {
        GTOScopes.PRESENCE.install("quest_dimension", (var0, var1) -> {
            if (ㅤࣺ࣬ࣾ != null) {
                ㅤ࣫ࣻࣥ.ㅤ࣯ࣴ࣪(var1);
            }
        });
    }

    private static void ㅤࣦࣵࣥ(LivingDeathEvent var0) {
        Entity var1;
        ServerPlayer var2;
        if (ㅤࣺ࣬ࣾ != null && (var1 = var0.getSource().getEntity()) instanceof ServerPlayer && !((var2 = (ServerPlayer)var1) instanceof FakePlayer)) {
            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var2, var0.getEntity());
        }
    }

    private static void ㅤࣦࣵࣥ(TagsUpdatedEvent var0) {
        if (var0.getUpdateCause() == UpdateCause.SERVER_DATA_LOAD && QuestBook.isReady()) {
            ㅤ࣫ࣻࣥ.ㅤࣦࣨࣻ();
            ㅤ࣪࣫ࣻ.ㅤ࣮࣭ࣺ();
        }
    }

    private static void ㅤࣦࣵࣥ(Open var0) {
        Player var1;
        ServerPlayer var2;
        if (ㅤࣺ࣬ࣾ != null && (var1 = var0.getEntity()) instanceof ServerPlayer && !((var2 = (ServerPlayer)var1) instanceof FakePlayer)) {
            ㅤ࣫ࣻࣥ.ㅤࣦࣵࣥ(var2, var0.getContainer());
        }
    }
}
