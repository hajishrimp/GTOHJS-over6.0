package com.gtolib.api.scope;

import com.gtocore.integration.Mods;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.suried.gtoutils.schedule.KeyedSignal;
import com.suried.gtoutils.schedule.Signal;
import dev.ftb.mods.ftbteams.api.event.PlayerChangedTeamEvent;
import dev.ftb.mods.ftbteams.api.event.TeamEvent;
import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

public final class TeamSignal {
    private static final Signal ㅤࣦࣵࣥ = new Signal();
    private static final KeyedSignal<UUID> ㅤࣺ࣬ࣾ = new KeyedSignal();
    private static int ㅤ࣮࣭ࣺ;

    private TeamSignal() {
    }

    static void ㅤࣦࣵࣥ() {
        if (Mods.FTBTEAMS.isLoaded()) {
            TeamSignal.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ();
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣦࣵࣥ.track();
    }

    @Nullable
    public static UUID teamOf(@Nullable UUID var0) {
        if (var0 == null) {
            return null;
        }

        MinecraftServer var1;
        if ((var1 = ServerLifecycleHooks.getCurrentServer()) != null && var1.isSameThread()) {
            ㅤࣺ࣬ࣾ.track(var0);
        }

        return TeamUtil.getTeamUUID(var0);
    }

    public static Signal ㅤ࣮࣭ࣺ() {
        return ㅤࣦࣵࣥ;
    }

    public static int ㅤࣦࣨࣻ() {
        return ㅤ࣮࣭ࣺ;
    }

    static void ㅤࣺ࣬ࣾ(UUID var0) {
        ㅤ࣮࣭ࣺ++;
        ㅤࣦࣵࣥ.emit();
        ㅤࣺ࣬ࣾ.emit(var0);
    }

    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ() {
            TeamEvent.PLAYER_CHANGED.register((Consumer<PlayerChangedTeamEvent>)var0 -> TeamSignal.ㅤࣺ࣬ࣾ(var0.getPlayerId()));
        }
    }
}
