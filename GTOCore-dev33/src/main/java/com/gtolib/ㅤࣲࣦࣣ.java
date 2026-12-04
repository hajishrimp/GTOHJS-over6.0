package com.gtolib;

import com.gtolib.monitor.MonitorEditorFactory;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class ㅤࣲࣦࣣ {
    private static final int ㅤࣦࣵࣥ = 32;
    private final MonitorEditorFactory.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ;
    private final ArrayDeque<ㅤࣺࣣࣻ> ㅤ࣮࣭ࣺ = new ArrayDeque<>();
    private final ArrayDeque<ㅤࣺࣣࣻ> ㅤࣦࣨࣻ = new ArrayDeque<>();
    private int ㅤ࣯ࣴ࣪ = -1;

    public ㅤࣲࣦࣣ(MonitorEditorFactory.ㅤ࣯ࣩࣥ var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public boolean ㅤࣦࣵࣥ(Player var1) {
        ㅤࣺࣣࣻ var2;
        if ((var2 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ()) == null) {
            return false;
        } else {
            return var1.distanceToSqr(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ.getCenter()) > 576.0 ? false : ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var1.level(), var1, var2.ㅤࣱࣳࣥ);
        }
    }

    private int ㅤ࣮࣭ࣺ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) == null ? 0 : var1.ㅤ࣭ࣩࣶ << 2;
    }

    private int ㅤࣦࣨࣻ() {
        ㅤ࣯࣮ࣽ var1;
        return (var1 = this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ()) == null ? 0 : var1.ㅤࣹࣦ࣪ << 2;
    }

    private boolean ㅤࣦࣵࣥ(Player var1, int var2) {
        if (var1.level() instanceof ServerLevel && this.ㅤࣦࣵࣥ(var1)) {
            ㅤࣺࣣࣻ var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ()) != null && var3.ㅤࣥࣼࣷ == var2) {
                if (this.ㅤ࣯ࣴ࣪ != var3.ㅤࣥࣼࣷ) {
                    this.ㅤ࣮࣭ࣺ.clear();
                    this.ㅤࣦࣨࣻ.clear();
                }

                this.ㅤ࣮࣭ࣺ.push(var3.ㅤ࣮࣭ࣺ());
                if (this.ㅤ࣮࣭ࣺ.size() > 32) {
                    this.ㅤ࣮࣭ࣺ.removeLast();
                }

                this.ㅤࣦࣨࣻ.clear();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private void ㅤࣦࣵࣥ(ㅤࣺࣣࣻ var1) {
        var1.ㅤࣥࣼࣷ++;
        this.ㅤ࣯ࣴ࣪ = var1.ㅤࣥࣼࣷ;
        ㅤ࣭ࣧ࣫ var3;
        if ((var3 = this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ()) != null) {
            var3.ㅤ࣮࣭ࣺ();
            Level var2;
            if ((var2 = var3.getLevel()) instanceof ServerLevel) {
                ServerLevel var4;
                ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var4 = (ServerLevel)var2).ㅤ࣮࣭ࣺ(var3);
            }
        }
    }

    private void ㅤ࣯ࣴ࣪() {
        if (!this.ㅤ࣮࣭ࣺ.isEmpty()) {
            this.ㅤ࣮࣭ࣺ.pop();
        }
    }

    private boolean ㅤࣦࣵࣥ(ServerLevel var1, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var2, String var3, ResourceLocation var4) {
        ㅤࣰࣻ࣪ var5;
        if ((var5 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var4)) == null) {
            return false;
        } else if (!var2.ㅤࣦࣵࣥ() || !ㅤࣩࣤ࣪.ㅤࣺ࣬ࣾ.equals(var2.builtin())) {
            ㅤ࣯࣮ࣽ var7 = this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ();
            ㅤࣺࣣࣻ var6 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
            return var7 != null && var6 != null ? ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ, var7, var6.ㅤࣱࣳࣥ).ㅤࣦࣵࣥ(var2, var3, var4) != null : false;
        } else {
            return var5.ㅤࣺ࣬ࣾ() && var5.ㅤ࣮࣭ࣺ().equals(var3);
        }
    }

    public void ㅤࣦࣵࣥ(Player var1, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ var2) {
        if (this.ㅤࣦࣵࣥ(var1, var2.revision())) {
            ㅤࣺࣣࣻ var3 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
            ㅤࣰࣻ࣪ var4 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var2.kind());
            if (var3 != null
                && var4 != null
                && var3.ㅤࣦࣵࣥ() < 64
                && var2.w() >= var4.minWidth()
                && var2.h() >= var4.minHeight()
                && var3.ㅤࣦࣵࣥ(var2.x(), var2.y(), var2.w(), var2.h(), -1, this.ㅤ࣮࣭ࣺ(), this.ㅤࣦࣨࣻ(), var4 == ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ)
                && this.ㅤࣦࣵࣥ((ServerLevel)var1.level(), var2.source(), var2.channel(), var2.kind())) {
                ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var5 = var4.ㅤࣺ࣬ࣾ() ? var4.ㅤࣦࣵࣥ("") : ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ;
                var3.ㅤ࣭ࣤࣳ.add(new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(var3.ㅤࣺ࣬ࣾ(), var2.kind(), var2.source(), var2.channel(), var2.x(), var2.y(), var2.w(), var2.h(), var5));
                this.ㅤࣦࣵࣥ(var3);
            } else {
                this.ㅤ࣯ࣴ࣪();
            }
        }
    }

    public void ㅤࣦࣵࣥ(Player var1, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤ࣯ࣩࣥ var2) {
        if (this.ㅤࣦࣵࣥ(var1, var2.revision())) {
            ㅤࣺࣣࣻ var7;
            if ((var7 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ()) == null) {
                this.ㅤ࣯ࣴ࣪();
            } else {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3 = var7.ㅤࣦࣵࣥ(var2.id());
                boolean var4 = false;
                if (var3 == null) {
                    Iterator var5 = var7.ㅤࣰࣥࣳ.iterator();

                    while (var5.hasNext()) {
                        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var6;
                        if ((var6 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var5.next()).id() == var2.id()) {
                            var3 = var6;
                        }
                    }

                    var4 = var3 != null;
                }

                ㅤࣰࣻ࣪ var9;
                int var11 = (var9 = var3 == null ? null : ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var3.kind())) == null ? 1 : var9.minWidth();
                int var10 = var9 == null ? 1 : var9.minHeight();
                if (var3 != null
                    && var2.w() >= var11
                    && var2.h() >= var10
                    && var7.ㅤࣦࣵࣥ(var2.x(), var2.y(), var2.w(), var2.h(), var3.id(), this.ㅤ࣮࣭ࣺ(), this.ㅤࣦࣨࣻ())) {
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8 = var3.ㅤࣦࣵࣥ(var2.x(), var2.y(), var2.w(), var2.h());
                    if (var4) {
                        var7.ㅤࣰࣥࣳ.remove(var3);
                        var7.ㅤ࣭ࣤࣳ.add(var8);
                    } else {
                        var7.ㅤ࣭ࣤࣳ.set(var7.ㅤ࣭ࣤࣳ.indexOf(var3), var8);
                    }

                    this.ㅤࣦࣵࣥ(var7);
                } else {
                    this.ㅤ࣯ࣴ࣪();
                }
            }
        }
    }

    public void ㅤࣦࣵࣥ(Player var1, ㅤࣲࣦࣣ.ㅤࣩࣸࣻ.ㅤࣩࣶࣤ var2) {
        if (this.ㅤࣦࣵࣥ(var1, var2.revision())) {
            ㅤࣺࣣࣻ var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ()) != null
                && var3.ㅤ࣭ࣤࣳ.removeIf(var1x -> var1x.id() == var2.id()) | var3.ㅤࣰࣥࣳ.removeIf(var1x -> var1x.id() == var2.id())) {
                this.ㅤࣦࣵࣥ(var3);
            } else {
                this.ㅤ࣯ࣴ࣪();
            }
        }
    }

    public void ㅤࣦࣵࣥ(Player var1, int var2, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var3) {
        ㅤࣺࣣࣻ var4;
        if ((var4 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ()) != null) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var7;
            if ((var7 = var4.ㅤࣦࣵࣥ(var2)) != null && this.ㅤࣦࣵࣥ(var1, var4.ㅤࣥࣼࣷ)) {
                ㅤࣰࣻ࣪ var5 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ(var7.kind());
                ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var6;
                if ((var6 = var3.ㅤࣦࣵࣥ(var5)).equals(var7.params())) {
                    this.ㅤ࣯ࣴ࣪();
                } else {
                    var4.ㅤ࣭ࣤࣳ.set(var4.ㅤ࣭ࣤࣳ.indexOf(var7), var7.ㅤࣦࣵࣥ(var6));
                    this.ㅤࣦࣵࣥ(var4);
                }
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(Player var1) {
        ㅤࣺࣣࣻ var2 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
        ㅤ࣯࣮ࣽ var3 = this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ();
        Level var4;
        if (var2 != null && var3 != null && (var4 = var1.level()) instanceof ServerLevel) {
            ServerLevel var5 = (ServerLevel)var4;
            if (this.ㅤࣦࣵࣥ(var1, var2.ㅤࣥࣼࣷ)) {
                if (!var2.ㅤ࣭ࣤࣳ
                    .removeIf(
                        var4x -> {
                            ㅤࣺࣴࣷ var5x;
                            ㅤࣺࣴࣷ.ㅤࣣࣵࣼ var6;
                            return (var5x = ㅤࣲࣦࣾ.ㅤࣦࣵࣥ(var5, this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ, var3, var2.ㅤࣱࣳࣥ, var4x.source(), var4x.channel())) instanceof ㅤࣺࣴࣷ.ㅤࣣࣵࣼ
                                && (var6 = (ㅤࣺࣴࣷ.ㅤࣣࣵࣼ)var5x).ㅤࣦࣵࣥ();
                        }
                    )) {
                    this.ㅤ࣯ࣴ࣪();
                    return;
                }

                this.ㅤࣦࣵࣥ(var2);
                return;
            }
        }
    }

    public void ㅤ࣮࣭ࣺ(Player var1) {
        this.ㅤࣦࣵࣥ(var1, this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
    }

    public void ㅤࣦࣨࣻ(Player var1) {
        this.ㅤࣦࣵࣥ(var1, this.ㅤࣦࣨࣻ, this.ㅤ࣮࣭ࣺ);
    }

    private void ㅤࣦࣵࣥ(Player var1, ArrayDeque<ㅤࣺࣣࣻ> var2, ArrayDeque<ㅤࣺࣣࣻ> var3) {
        if (this.ㅤࣦࣵࣥ(var1) && !var2.isEmpty()) {
            ㅤ࣭ࣧ࣫ var5 = this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ();
            ㅤ࣯࣮ࣽ var4 = this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ();
            if (var5 != null && var4 != null && var4.ㅤ࣮ࣽࣨ != null && var4.ㅤ࣮ࣽࣨ.ㅤࣥࣼࣷ == this.ㅤ࣯ࣴ࣪) {
                ㅤࣺࣣࣻ var6 = var4.ㅤ࣮ࣽࣨ;
                ㅤࣺࣣࣻ var7 = (ㅤࣺࣣࣻ)var2.pop();
                var3.push(var6.ㅤ࣮࣭ࣺ());
                ㅤࣺࣣࣻ var8;
                (var8 = var7.ㅤ࣮࣭ࣺ()).ㅤࣥࣼࣷ = var6.ㅤࣥࣼࣷ;
                var8.ㅤࣱࣳࣥ = var6.ㅤࣱࣳࣥ;
                var8.ㅤࣲ࣯ࣣ = var6.ㅤࣲ࣯ࣣ;
                var8.ㅤࣲࣦࣻ = var6.ㅤࣲࣦࣻ;
                var8.ㅤ࣭ࣤࣳ.removeIf(var1x -> !var1x.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ(), this.ㅤࣦࣨࣻ()));
                var4.ㅤ࣮ࣽࣨ = var8;
                this.ㅤࣦࣵࣥ(var8);
            } else {
                this.ㅤ࣮࣭ࣺ.clear();
                this.ㅤࣦࣨࣻ.clear();
            }
        }
    }

    public boolean ㅤࣦࣵࣥ() {
        ㅤࣺࣣࣻ var1 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
        return !this.ㅤ࣮࣭ࣺ.isEmpty() && var1 != null && var1.ㅤࣥࣼࣷ == this.ㅤ࣯ࣴ࣪;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        ㅤࣺࣣࣻ var1 = this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ();
        return !this.ㅤࣦࣨࣻ.isEmpty() && var1 != null && var1.ㅤࣥࣼࣷ == this.ㅤ࣯ࣴ࣪;
    }

    public static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        public record ㅤࣩࣶࣤ(int revision, int id) {
            public ㅤࣩࣶࣤ(int revision, int id) {
                this.revision = revision;
                this.id = id;
            }
        }

        public record ㅤ࣯ࣩࣥ(int revision, int id, int x, int y, int w, int h) {
            public ㅤ࣯ࣩࣥ(int revision, int id, int x, int y, int w, int h) {
                this.revision = revision;
                this.id = id;
                this.x = x;
                this.y = y;
                this.w = w;
                this.h = h;
            }
        }

        public record ㅤࣩࣸࣻ(int revision, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind) {
            public ㅤࣩࣸࣻ(int revision, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind) {
                this.revision = revision;
                this.x = x;
                this.y = y;
                this.w = w;
                this.h = h;
                this.source = source;
                this.channel = channel;
                this.kind = kind;
            }
        }
    }
}
