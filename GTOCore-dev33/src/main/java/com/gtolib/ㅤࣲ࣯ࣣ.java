package com.gtolib;

import com.gtocore.integration.Mods;
import com.gtolib.quest.QuestServer;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.mojang.authlib.GameProfile;
import dev.ftb.mods.ftbteams.api.FTBTeamsAPI;
import dev.ftb.mods.ftbteams.api.Team;
import dev.ftb.mods.ftbteams.api.FTBTeamsAPI.API;
import dev.ftb.mods.ftbteams.api.event.PlayerChangedTeamEvent;
import dev.ftb.mods.ftbteams.api.event.PlayerLoggedInAfterTeamEvent;
import dev.ftb.mods.ftbteams.api.event.TeamCreatedEvent;
import dev.ftb.mods.ftbteams.api.event.TeamEvent;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.GameProfileCache;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲ࣯ࣣ {
    private static final boolean ㅤࣦࣵࣥ = Mods.FTBTEAMS.isLoaded();

    private ㅤࣲ࣯ࣣ() {
    }

    public static void ㅤࣦࣵࣥ() {
        if (ㅤࣦࣵࣥ) {
            ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ();
        } else {
            MinecraftForge.EVENT_BUS.addListener(ㅤࣲ࣯ࣣ::ㅤࣦࣵࣥ);
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerLoggedInEvent var0) {
        Player var1;
        ServerPlayer var2;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer && !((var2 = (ServerPlayer)var1) instanceof FakePlayer)) {
            QuestServer.ㅤ࣮࣭ࣺ(var2);
        }
    }

    public static UUID ㅤࣦࣵࣥ(UUID var0) {
        return TeamUtil.getTeamUUID(var0);
    }

    static Collection<ServerPlayer> ㅤࣺ࣬ࣾ(UUID var0) {
        if (ㅤࣦࣵࣥ) {
            return ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ(var0);
        }

        MinecraftServer var1;
        ServerPlayer var2;
        return (var2 = (var1 = QuestServer.ㅤ࣮࣭ࣺ()) == null ? null : var1.getPlayerList().getPlayer(var0)) == null
            ? Collections.emptyList()
            : Collections.singletonList(var2);
    }

    static String ㅤࣦࣵࣥ(UUID var0, ServerPlayer var1) {
        String var2;
        return (var2 = ㅤࣦࣵࣥ ? ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤ࣮࣭ࣺ(var0) : null) != null ? var2 : var1.getGameProfile().getName();
    }

    static String ㅤࣺ࣬ࣾ(UUID var0, ServerPlayer var1) {
        String var2;
        return (var2 = ㅤࣦࣵࣥ ? ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ(var0) : null) != null ? var2 : var1.getGameProfile().getName();
    }

    static int ㅤ࣮࣭ࣺ(UUID var0) {
        return ㅤࣦࣵࣥ ? ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤࣱࣳࣥ(var0) : 1;
    }

    static boolean ㅤࣦࣨࣻ(UUID var0) {
        return ㅤࣦࣵࣥ && ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪(var0);
    }

    static Component ㅤࣦࣵࣥ(UUID var0, UUID var1) {
        Team var3;
        if (ㅤࣦࣵࣥ && (var3 = ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var0)) != null) {
            return var3.getName();
        }

        ServerPlayer var2;
        MinecraftServer var4;
        GameProfileCache var5;
        GameProfile var6;
        return (Component)((var2 = (var4 = QuestServer.ㅤ࣮࣭ࣺ()) == null ? null : var4.getPlayerList().getPlayer(var1)) != null
            ? var2.getName()
            : Component.literal(
                (var6 = (var5 = var4 == null ? null : var4.getProfileCache()) == null ? null : (GameProfile)var5.get(var1).orElse(null)) != null
                    ? var6.getName()
                    : var1.toString().substring(0, 8)
            ));
    }

    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ() {
            TeamEvent.PLAYER_LOGGED_IN.register(ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
            TeamEvent.CREATED.register(ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
            TeamEvent.PLAYER_CHANGED.register(ㅤࣲ࣯ࣣ.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ);
        }

        @Nullable
        static Team ㅤࣦࣵࣥ(UUID var0) {
            API var1;
            return !(var1 = FTBTeamsAPI.api()).isManagerLoaded() ? null : (Team)var1.getManager().getTeamByID(var0).orElse(null);
        }

        static Collection<ServerPlayer> ㅤࣺ࣬ࣾ(UUID var0) {
            Team var1;
            return (var1 = ㅤࣦࣵࣥ(var0)) == null ? Collections.emptyList() : var1.getOnlineMembers();
        }

        static String ㅤ࣮࣭ࣺ(UUID var0) {
            Team var1;
            return (var1 = ㅤࣦࣵࣥ(var0)) == null ? null : var1.getName().getString();
        }

        static String ㅤࣦࣨࣻ(UUID var0) {
            Team var1;
            return (var1 = ㅤࣦࣵࣥ(var0)) == null ? null : var1.getShortName();
        }

        static boolean ㅤ࣯ࣴ࣪(UUID var0) {
            Team var1;
            return (var1 = ㅤࣦࣵࣥ(var0)) != null && var1.isPartyTeam();
        }

        static int ㅤࣱࣳࣥ(UUID var0) {
            Team var1;
            return (var1 = ㅤࣦࣵࣥ(var0)) == null ? 1 : var1.getMembers().size();
        }

        private static void ㅤࣦࣵࣥ(PlayerLoggedInAfterTeamEvent var0) {
            ServerPlayer var1;
            if (!((var1 = var0.getPlayer()) instanceof FakePlayer)) {
                QuestServer.ㅤ࣮࣭ࣺ(var1);
            }
        }

        private static void ㅤࣦࣵࣥ(TeamCreatedEvent var0) {
            Team var1;
            if ((var1 = var0.getTeam()).isPartyTeam() && var0.getCreatorId() != null) {
                QuestServer.ㅤࣦࣵࣥ(var1.getId(), var0.getCreatorId());
            }
        }

        private static void ㅤࣦࣵࣥ(PlayerChangedTeamEvent var0) {
            Team var1;
            if ((var1 = (Team)var0.getPreviousTeam().orElse(null)) != null) {
                Team var2 = var0.getTeam();
                UUID var3 = var0.getPlayerId();
                if (var1.isPlayerTeam() && var2.isPartyTeam() && !var2.getOwner().equals(var3)) {
                    QuestServer.ㅤࣦࣵࣥ(var2.getId(), var1.getId(), var0.getPlayer());
                } else if (var1.isPartyTeam() && var2.isPlayerTeam()) {
                    QuestServer.ㅤࣦࣵࣥ(var2.getId(), var1.getId(), var3);
                }

                QuestServer.ㅤࣺ࣬ࣾ(var3, var2.getId());
            }
        }
    }
}
