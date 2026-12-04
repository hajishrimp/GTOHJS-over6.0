package com.gtolib;

import com.gtolib.monitor.HudPanels;
import com.gtolib.monitor.MonitorHud;
import com.suried.gtoutils.schedule.Poll;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣲࣦࣾ {
    static final int ㅤࣦࣵࣥ = 100;
    static final int ㅤࣺ࣬ࣾ = 20;

    private ㅤࣲࣦࣾ() {
    }

    public static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3, @Nullable UUID var4, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var5, String var6) {
        if (var5.ㅤࣺ࣬ࣾ()) {
            return ㅤࣺࣴࣷ.ㅤ࣮࣭ࣺ;
        } else if (var5.ㅤࣦࣵࣥ()) {
            Poll.every(100);
            return ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var5, var6, new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var0, var4, null, null)));
        } else {
            return ㅤࣦࣵࣥ(var0, ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ(var1, var2, var3).get(var5.panel()), var4, var6);
        }
    }

    public static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1, String var2) {
        if (var1.ㅤࣺ࣬ࣾ() || HudPanels.ㅤࣦࣵࣥ.equals(var1.builtin())) {
            return ㅤࣺࣴࣷ.ㅤ࣮࣭ࣺ;
        }

        UUID var3;
        if ((var3 = var1.share()) != null) {
            ㅤࣲࣦࣾ.ㅤࣩࣸࣻ var7 = ㅤࣦࣵࣥ(var0, var3);
            switch (var7) {
                case ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ var9:
                    ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ var6;
                    return (var6 = (ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ)var7).why();
                case ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ var5:
                    if (var1.ㅤࣦࣵࣥ()) {
                        ㅤࣰࣤࣻ var8;
                        if ((var8 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var1.builtin())) != null && !var8.ㅤࣦࣨࣻ()) {
                            return ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var8, var2, new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var5.level(), var5.part().ㅤࣲ࣯ࣣ, null, null)));
                        }

                        return ㅤࣺࣴࣷ.ㅤ࣮࣭ࣺ;
                    }

                    return ㅤࣦࣵࣥ(var5.level(), ㅤࣦࣵࣥ(var5.level(), var5.entry(), var5.part(), var1), var5.part().ㅤࣲ࣯ࣣ, var2);
                default:
                    throw new MatchException(null, null);
            }
        } else {
            if (!var1.ㅤࣦࣵࣥ()) {
                return new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.SHARE);
            }

            Poll.every(100);
            MonitorHud.ㅤࣦࣵࣥ(var0).ㅤࣰࣥࣳ.track();
            return ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var1, var2, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var0)));
        }
    }

    public static Component ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var4) {
        if (var4.ㅤࣦࣵࣥ()) {
            return Component.translatable("gtocore.monitor.source.display_builtin");
        }

        ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var5;
        return (Component)((var5 = ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ(var1, var2, var3).get(var4.panel())) == null
            ? ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.CONTROL.ㅤࣦࣵࣥ()
            : var5.part().ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(var0, var5.part(), var5.pos(), var5.side()));
    }

    public static Component ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1) {
        ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var2 = var1.source();
        if (HudPanels.isPanel(var1)) {
            HudPanels.ㅤࣩࣸࣻ var8;
            return (Component)((var8 = HudPanels.ㅤࣺ࣬ࣾ(var1.channel())) == null ? Component.empty() : var8.implant().get().getDescription());
        } else if (var2.share() == null) {
            return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣯ࣴ࣪().getDescription();
        } else {
            ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var6;
            if ((var6 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server).ㅤࣦࣵࣥ(var2.share())) == null) {
                return ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.SHARE.ㅤࣦࣵࣥ();
            } else {
                Component var3 = MonitorHud.ㅤࣦࣵࣥ(var6);
                if (var2.ㅤࣦࣵࣥ()) {
                    ㅤࣰࣤࣻ var9 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var2.builtin());
                    return Component.translatable("gtocore.monitor.source.via", new Object[]{var3, var9 == null ? Component.empty() : var9.ㅤࣹࣳࣷ()});
                } else {
                    ㅤ࣯࣮ࣽ var4 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server, var2.share(), var6);
                    ServerLevel var5 = var0.server.getLevel(var6.dim());
                    if (var4 != null && var5 != null) {
                        ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var7;
                        return (var7 = ㅤࣦࣵࣥ(var5, var6, var4, var2)) == null
                            ? Component.translatable("gtocore.monitor.source.via", new Object[]{var3, ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.CONTROL.ㅤࣦࣵࣥ()})
                            : Component.translatable(
                                "gtocore.monitor.source.via", new Object[]{var3, var7.part().ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(var5, var7.part(), var7.pos(), var7.side())}
                            );
                    } else {
                        return Component.translatable(
                            "gtocore.monitor.source.via", new Object[]{var3, Component.translatable("gtocore.monitor.value.unloaded")}
                        );
                    }
                }
            }
        }
    }

    @Nullable
    private static ㅤࣹࣨࣸ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var1, ㅤ࣯࣮ࣽ var2, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var3) {
        ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var4;
        return (var4 = ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ(var1.pos(), var1.side(), var2).get(var3.panel())) != null && var4.part().ㅤࣦࣵࣥ().role().ㅤࣺ࣬ࣾ() ? var4 : null;
    }

    static ㅤࣲࣦࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0, UUID var1) {
        MinecraftServer var2 = var0.server;
        ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var3;
        if ((var3 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var0.server).ㅤࣦࣵࣥ(var1)) == null) {
            return new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.SHARE));
        }

        if (!var3.ㅤࣦࣵࣥ(var0.getUUID())) {
            return new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.MEMBER));
        }

        ServerLevel var4;
        if ((var4 = var2.getLevel(var3.dim())) != null && var4.isLoaded(var3.pos())) {
            Poll.every(100);
            ㅤ࣯࣮ࣽ var5;
            if ((var5 = ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var2, var1, var3)) == null) {
                return new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.SHARE));
            } else {
                return !var5.ㅤࣦࣵࣥ(var0.getUUID()) ? new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.MEMBER)) : new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ(var4, var3, var5);
            }
        } else {
            Poll.every(20);
            return new ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(ㅤࣺࣴࣷ.ㅤࣦࣵࣥ);
        }
    }

    private static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var0, String var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2) {
        ㅤࣰࣤࣻ var3;
        return (var3 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ(var0.builtin())) == null ? ㅤࣺࣴࣷ.ㅤ࣮࣭ࣺ : ㅤࣦࣵࣥ(var3, var1, var2);
    }

    private static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ServerLevel var0, @Nullable ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var1, @Nullable UUID var2, String var3) {
        if (var1 == null) {
            return new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.CONTROL);
        } else {
            Poll.every(100);
            if (!ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var0, var2, var1.part().ㅤࣲ࣯ࣣ)) {
                return new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.TEAM);
            } else {
                ㅤࣰࣤࣻ var4 = var1.part().ㅤࣦࣵࣥ().source();
                if (var1.part().ㅤ࣯ࣴ࣪()) {
                    return ㅤࣦࣵࣥ(var0, var1, var4, var3);
                } else {
                    BlockPos var5 = var1.pos().relative(var1.side());
                    if (!var0.isLoaded(var5)) {
                        Poll.every(20);
                        return ㅤࣺࣴࣷ.ㅤࣦࣵࣥ;
                    } else {
                        ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤ࣮࣭ࣺ().track();
                        return !var4.ㅤࣦࣵࣥ(var0, var5, var1.side().getOpposite())
                            ? ㅤࣺࣴࣷ.ㅤࣺ࣬ࣾ
                            : ㅤࣦࣵࣥ(var4, var3, new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var0, var2, var1.pos(), var1.side()));
                    }
                }
            }
        }
    }

    private static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ServerLevel var0, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var1, ㅤࣰࣤࣻ<?> var2, String var3) {
        ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var4;
        return (var4 = var1.part().ㅤࣱࣳࣥ()) == null
            ? new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.UNBOUND)
            : ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var2, var3, new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var0, var4.id(), var1.pos(), var1.side())));
    }

    private static ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ㅤࣺࣴࣷ var0) {
        ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ var1;
        return var0 instanceof ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ && !(var1 = (ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ)var0).source().ㅤࣦࣵࣥ(var1.context(), var1.channel())
            ? new ㅤࣺࣴࣷ.ㅤࣩࣻࣤ(var1.source().ㅤࣺ࣬ࣾ(var1.context(), var1.channel()))
            : var0;
    }

    private static <S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ> ㅤࣺࣴࣷ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ<S> var0, String var1, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var2) {
        ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var3;
        return (var3 = var0.ㅤࣦࣵࣥ(var1)) == null ? new ㅤࣺࣴࣷ.ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪.CHANNEL) : new ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ(var0, var3, var2);
    }

    sealed interface ㅤࣩࣸࣻ permits ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ, ㅤࣲࣦࣾ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ {
        record ㅤ࣯ࣩࣥ(ServerLevel level, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ entry, ㅤ࣯࣮ࣽ part) implements ㅤࣲࣦࣾ.ㅤࣩࣸࣻ {
            public ㅤ࣯ࣩࣥ(ServerLevel level, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ entry, ㅤ࣯࣮ࣽ part) {
                this.level = level;
                this.entry = entry;
                this.part = part;
            }
        }

        record ㅤࣩࣸࣻ(ㅤࣺࣴࣷ.ㅤࣣࣵࣼ why) implements ㅤࣲࣦࣾ.ㅤࣩࣸࣻ {
            public ㅤࣩࣸࣻ(ㅤࣺࣴࣷ.ㅤࣣࣵࣼ why) {
                this.why = why;
            }
        }
    }
}
