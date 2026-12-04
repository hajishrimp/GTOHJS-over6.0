package com.gtolib.implant;

import com.gtolib.ㅤࣦ࣬ࣳ;
import com.gtolib.ㅤࣾࣽ࣬;
import com.gtolib.api.scope.GTOScopes;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeKey;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public final class TeamMarkers {
    public static final int RANGE = 128;
    public static final int LIFE = 600;
    public static final int PER_PLAYER = 4;
    private static final ScopeKey<TeamMarkers.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ = ScopeKey.of("team_markers");

    private TeamMarkers() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.SERVER.install("team_markers", (var0, var1) -> var0.provide(ㅤࣦࣨࣻ, new TeamMarkers.ㅤࣩࣸࣻ(var0, var1)));
        GTOScopes.PRESENCE.install("team_markers", (var0, var1) -> {
            TeamMarkers.ㅤࣩࣸࣻ var6;
            if ((var6 = (TeamMarkers.ㅤࣩࣸࣻ)GTOScopes.SERVER.lookup(var1.server, ㅤࣦࣨࣻ)) != null) {
                UUID var2 = TeamUtil.getTeamUUID(var1.getUUID());
                ResourceKey var3 = var1.level().dimension();
                ObjectIterator var4 = var6.ㅤ࣮࣭ࣺ.values().iterator();

                while (var4.hasNext()) {
                    TeamMarkers.ㅤ࣯ࣩࣥ var5;
                    if ((var5 = (TeamMarkers.ㅤ࣯ࣩࣥ)var4.next()).team.equals(var2) && var5.dimension == var3) {
                        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var1, var2x -> var6.ㅤࣦࣵࣥ(var2x, var5));
                    }
                }
            }
        });
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ var1) {
        TeamMarkers.ㅤࣩࣸࣻ var2;
        if ((var2 = (TeamMarkers.ㅤࣩࣸࣻ)GTOScopes.SERVER.lookup(var0.server, ㅤࣦࣨࣻ)) != null
            && var1.point() != null
            && Implants.ㅤࣺ࣬ࣾ(var0, Implants.TEAM_MARKER, Implants.TEAM_MARKER.use())) {
            var2.ㅤࣦࣵࣥ(var0, var1.point());
        }
    }

    record ㅤ࣯ࣩࣥ(int id, UUID team, UUID owner, String name, ResourceKey<Level> dimension, Vec3 point, long expires) {
        ㅤ࣯ࣩࣥ(int id, UUID team, UUID owner, String name, ResourceKey<Level> dimension, Vec3 point, long expires) {
            this.id = id;
            this.team = team;
            this.owner = owner;
            this.name = name;
            this.dimension = dimension;
            this.point = point;
            this.expires = expires;
        }
    }

    static final class ㅤࣩࣸࣻ {
        private final Scope ㅤࣦࣵࣥ;
        private final MinecraftServer ㅤࣺ࣬ࣾ;
        final Int2ObjectLinkedOpenHashMap<TeamMarkers.ㅤ࣯ࣩࣥ> ㅤ࣮࣭ࣺ = new Int2ObjectLinkedOpenHashMap();
        private int ㅤࣦࣨࣻ;

        ㅤࣩࣸࣻ(Scope var1, MinecraftServer var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }

        void ㅤࣦࣵࣥ(ServerPlayer var1, Vec3 var2) {
            UUID var3 = var1.getUUID();
            int var4 = 0;
            int var5 = -1;
            ObjectIterator var6 = this.ㅤ࣮࣭ࣺ.values().iterator();

            while (var6.hasNext()) {
                TeamMarkers.ㅤ࣯ࣩࣥ var7;
                if ((var7 = (TeamMarkers.ㅤ࣯ࣩࣥ)var6.next()).owner.equals(var3) && var4++ == 0) {
                    var5 = var7.id;
                }
            }

            if (var4 >= 4) {
                this.ㅤࣦࣵࣥ(var5);
            }

            int var10 = this.ㅤࣦࣨࣻ++;
            TeamMarkers.ㅤ࣯ࣩࣥ var11 = new TeamMarkers.ㅤ࣯ࣩࣥ(
                var10, TeamUtil.getTeamUUID(var3), var3, var1.getScoreboardName(), var1.level().dimension(), var2, this.ㅤࣺ࣬ࣾ.getTickCount() + 600
            );
            this.ㅤ࣮࣭ࣺ.put(var10, var11);
            this.ㅤࣦࣵࣥ.schedule(600, () -> this.ㅤࣦࣵࣥ(var10));
            Iterator var8 = this.ㅤࣺ࣬ࣾ.getPlayerList().getPlayers().iterator();

            while (var8.hasNext()) {
                ServerPlayer var9;
                if (TeamUtil.getTeamUUID((var9 = (ServerPlayer)var8.next()).getUUID()).equals(var11.team)) {
                    ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var9, var2x -> this.ㅤࣦࣵࣥ(var2x, var11));
                }
            }
        }

        private void ㅤࣦࣵࣥ(int var1) {
            TeamMarkers.ㅤ࣯ࣩࣥ var2;
            if ((var2 = (TeamMarkers.ㅤ࣯ࣩࣥ)this.ㅤ࣮࣭ࣺ.remove(var1)) != null) {
                Iterator var3 = this.ㅤࣺ࣬ࣾ.getPlayerList().getPlayers().iterator();

                while (var3.hasNext()) {
                    ServerPlayer var4;
                    if (TeamUtil.getTeamUUID((var4 = (ServerPlayer)var3.next()).getUUID()).equals(var2.team)) {
                        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var4, var1x -> {
                            var1x.writeByte(3);
                            var1x.writeVarInt(var1);
                        });
                    }
                }
            }
        }

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1, TeamMarkers.ㅤ࣯ࣩࣥ var2) {
            var1.writeByte(2);
            var1.writeVarInt(var2.id);
            var1.writeResourceLocation(var2.dimension.location());
            ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var1, var2.point);
            var1.writeVarInt((int)Math.max(1L, var2.expires - this.ㅤࣺ࣬ࣾ.getTickCount()));
            var1.writeUtf(var2.name);
            var1.writeUUID(var2.owner);
        }
    }
}
