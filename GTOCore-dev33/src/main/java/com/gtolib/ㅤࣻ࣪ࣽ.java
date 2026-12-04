package com.gtolib;

import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.ScopeKey;
import it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.function.Consumer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣻ࣪ࣽ {
    public static final int ㅤࣦࣵࣥ = 24576;
    public static final int ㅤࣺ࣬ࣾ = 16384;
    public static final String ㅤ࣮࣭ࣺ = "fetch";
    public static final byte ㅤࣦࣨࣻ = 0;
    public static final byte ㅤ࣯ࣴ࣪ = 1;
    public static final byte ㅤࣱࣳࣥ = 2;
    public static final byte ㅤࣥࣼࣷ = 3;
    public static final byte ㅤࣹࣳࣷ = 4;
    private static final byte ㅤ࣭ࣩࣶ = 0;
    private static final byte ㅤࣹࣦ࣪ = 1;
    private static final byte ㅤࣲࣶࣥ = 2;
    private static final int ㅤࣩࣴࣻ = 16384;
    private static final int ㅤ࣮ࣽࣨ = 49152;
    private static final int ㅤࣹ࣪ࣵ = 16384;
    private static final int ㅤ࣫ࣼࣴ = 262144;
    private static final int ㅤࣱࣾࣧ = 12;
    private static final int ㅤࣰࣶࣷ = 600;
    private static final int ㅤࣩ࣭ࣨ = 100;
    private static final int ㅤ࣬ࣾࣨ = 32;
    private static final ScopeKey<ㅤ࣮ࣹࣷ> ㅤࣲ࣮ࣤ = ScopeKey.of("monitor_image_store");
    private static final ScopeKey<ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ> ㅤࣶࣵࣤ = ScopeKey.of("monitor_image_peer");
    private static long ㅤࣲࣦࣵ = -9223372036854775808L;
    private static int ㅤࣶࣾࣷ;
    public static final NetworkPack ㅤࣲ࣯ࣣ = NetworkPack.ㅤࣺ࣬ࣾ("gtocoreMonitorImageUpload", (var0, var1) -> {
        byte var2 = (Byte)var0[0];
        var1.writeByte(var2);
        var1.writeUtf((String)var0[1], 64);
        if (var2 == 0) {
            var1.writeVarInt((Integer)var0[2]);
        } else {
            if (var2 == 1) {
                var1.writeVarInt((Integer)var0[2]);
                var1.writeByteArray((byte[])var0[3]);
            }
        }
    }, (var0, var1) -> {
        byte var2 = var1.readByte();
        String var3 = var1.readUtf(64);
        int var4 = var2 == 2 ? 0 : var1.readVarInt();
        byte[] var5 = var2 == 1 ? var1.readByteArray(24576) : null;
        var0.server.execute(() -> {
            ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ var5x;
            if ((var5x = ㅤࣦࣵࣥ(var0)) != null) {
                var5x.ㅤࣦࣵࣥ(var2, var3, var4, var5);
            }
        });
    });
    public static final NetworkPack ㅤࣲࣦࣻ = NetworkPack.ㅤࣺ࣬ࣾ("gtocoreMonitorImageRequest", (var0, var1) -> var1.writeUtf((String)var0[0], 64), (var0, var1) -> {
        String var2 = var1.readUtf(64);
        var0.server.execute(() -> {
            ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ var2x;
            if ((var2x = ㅤࣦࣵࣥ(var0)) != null) {
                var2x.ㅤࣦࣵࣥ(var2);
            }
        });
    });
    public static final NetworkPack ㅤ࣭ࣤࣳ = NetworkPack.registerS2C("gtocoreMonitorImageStatus", (var0, var1) -> {
        var1.writeUtf((String)var0[1], 64);
        var1.writeByte((Byte)var0[2]);
        var1.writeVarInt((Integer)var0[3]);
        var1.writeUtf((String)var0[4], 32);
    }, (var0, var1) -> ㅤࣱࣶࣽ.ㅤࣦࣨࣻ(var1));
    public static final NetworkPack ㅤࣰࣥࣳ = NetworkPack.registerS2C("gtocoreMonitorImageData", (var0, var1) -> {
        var1.writeUtf((String)var0[1], 64);
        var1.writeVarInt((Integer)var0[2]);
        var1.writeVarInt((Integer)var0[3]);
        var1.writeByteArray((byte[])var0[4]);
    }, (var0, var1) -> ㅤࣱࣶࣽ.ㅤ࣯ࣴ࣪(var1));

    private ㅤࣻ࣪ࣽ() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.SERVER.install("monitor_image_store", (var0, var1) -> var0.provide(ㅤࣲ࣮ࣤ, new ㅤ࣮ࣹࣷ(var1)));
        GTOScopes.PLAYER.install("monitor_image_peer", (var0, var1) -> {
            ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ var2 = new ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ(var1);
            var0.provide(ㅤࣶࣵࣤ, var2);
            var0.repeat(Cadence.every(1), var2::ㅤࣦࣵࣥ);
        });
    }

    public static void ㅤࣦࣵࣥ(String var0, int var1) {
        ㅤࣲ࣯ࣣ.send((byte)0, var0, var1);
    }

    public static void ㅤࣦࣵࣥ(String var0, int var1, byte[] var2) {
        ㅤࣲ࣯ࣣ.send((byte)1, var0, var1, var2);
    }

    public static void ㅤࣦࣵࣥ(String var0) {
        ㅤࣲ࣯ࣣ.send((byte)2, var0);
    }

    public static void ㅤࣺ࣬ࣾ(String var0) {
        ㅤࣲࣦࣻ.send(var0);
    }

    @Nullable
    static ㅤ࣮ࣹࣷ ㅤࣦࣵࣥ(MinecraftServer var0) {
        return (ㅤ࣮ࣹࣷ)GTOScopes.SERVER.lookup(var0, ㅤࣲ࣮ࣤ);
    }

    @Nullable
    private static ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ServerPlayer var0) {
        return (ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ)GTOScopes.PLAYER.lookup(var0, ㅤࣶࣵࣤ);
    }

    public static boolean ㅤࣦࣵࣥ(MinecraftServer var0, String var1) {
        ㅤ࣮ࣹࣷ var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) != null && ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var1) && var2.ㅤࣦࣵࣥ(var1);
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        return ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤࣱࣳࣥ();
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, String var1, Consumer<String> var2) {
        ㅤࣻ࣪ࣽ.ㅤࣩࣸࣻ var3;
        if ((var3 = ㅤࣦࣵࣥ(var0)) != null) {
            var3.ㅤࣦࣵࣥ(var1.trim(), var2);
        }
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, String var1, byte var2, int var3, String var4) {
        ㅤ࣭ࣤࣳ.send(var0, var1, var2, var3, var4);
    }

    static int ㅤࣦࣵࣥ(MinecraftServer var0, int var1) {
        long var2;
        if ((var2 = var0.getTickCount()) != ㅤࣲࣦࣵ) {
            ㅤࣲࣦࣵ = var2;
            ㅤࣶࣾࣷ = 262144;
        }

        int var4 = Math.min(var1, ㅤࣶࣾࣷ);
        ㅤࣶࣾࣷ -= var4;
        return var4;
    }

    static final class ㅤࣩࣸࣻ {
        final ServerPlayer ㅤࣦࣵࣥ;
        private final ObjectArrayFIFOQueue<String> ㅤࣺ࣬ࣾ = new ObjectArrayFIFOQueue();
        private final ObjectOpenHashSet<String> ㅤ࣮࣭ࣺ = new ObjectOpenHashSet();
        @Nullable
        private String ㅤࣦࣨࣻ;
        @Nullable
        private byte[] ㅤ࣯ࣴ࣪;
        private int ㅤࣱࣳࣥ;
        private int ㅤࣥࣼࣷ = 49152;
        private long ㅤࣹࣳࣷ;
        private long ㅤࣲ࣯ࣣ;
        private int ㅤࣲࣦࣻ;
        @Nullable
        private String ㅤ࣭ࣤࣳ;
        @Nullable
        private byte[] ㅤࣰࣥࣳ;
        private int ㅤ࣭ࣩࣶ;
        private boolean ㅤࣹࣦ࣪;
        boolean ㅤࣲࣶࣥ;
        private long ㅤࣩࣴࣻ = -4611686018427387904L;

        ㅤࣩࣸࣻ(ServerPlayer var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        private long ㅤࣺ࣬ࣾ() {
            return this.ㅤࣦࣵࣥ.server.getTickCount();
        }

        void ㅤࣦࣵࣥ(byte var1, String var2, int var3, @Nullable byte[] var4) {
            ㅤ࣮ࣹࣷ var5;
            if ((var5 = ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.server)) != null) {
                if (var1 == 2) {
                    if (var2.equals(this.ㅤࣦࣨࣻ)) {
                        this.ㅤ࣮࣭ࣺ();
                    }
                } else if (var1 == 0) {
                    if (!ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var2) || var3 <= 0 || var3 > 1048576) {
                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, "too_large");
                    } else if (var5.ㅤࣦࣵࣥ(var2)) {
                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)2, 100, "");
                    } else {
                        if (this.ㅤࣺ࣬ࣾ() - this.ㅤࣲ࣯ࣣ >= 1200L) {
                            this.ㅤࣲ࣯ࣣ = this.ㅤࣺ࣬ࣾ();
                            this.ㅤࣲࣦࣻ = 0;
                        }

                        if (++this.ㅤࣲࣦࣻ > 12) {
                            ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, "too_fast");
                        } else {
                            String var7;
                            if ((var7 = var5.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.getUUID(), var3)) != null) {
                                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, var7);
                            } else {
                                this.ㅤࣦࣨࣻ = var2;
                                this.ㅤ࣯ࣴ࣪ = new byte[var3];
                                this.ㅤࣱࣳࣥ = 0;
                                this.ㅤࣹࣳࣷ = this.ㅤࣺ࣬ࣾ();
                                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)0, 0, "");
                            }
                        }
                    }
                } else if (var4 != null && var2.equals(this.ㅤࣦࣨࣻ) && this.ㅤ࣯ࣴ࣪ != null) {
                    if (var3 == this.ㅤࣱࣳࣥ && var4.length != 0 && this.ㅤࣱࣳࣥ + var4.length <= this.ㅤ࣯ࣴ࣪.length && var4.length <= this.ㅤࣥࣼࣷ) {
                        this.ㅤࣥࣼࣷ -= var4.length;
                        System.arraycopy(var4, 0, this.ㅤ࣯ࣴ࣪, this.ㅤࣱࣳࣥ, var4.length);
                        this.ㅤࣱࣳࣥ += var4.length;
                        this.ㅤࣹࣳࣷ = this.ㅤࣺ࣬ࣾ();
                        if (this.ㅤࣱࣳࣥ >= this.ㅤ࣯ࣴ࣪.length) {
                            byte[] var6 = this.ㅤ࣯ࣴ࣪;
                            this.ㅤ࣮࣭ࣺ();
                            ㅤ࣮ࣹࣷ.ㅤࣦࣨࣻ.execute(() -> {
                                ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var4x = null;
                                String var5x = "corrupt";
                                if (ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var2, var6)) {
                                    try {
                                        var4x = ㅤࣶ࣬࣪.ㅤࣺ࣬ࣾ(var6);
                                    } catch (ㅤࣶ࣬࣪.ㅤࣩࣸࣻ var6x) {
                                        var5x = var6x.ㅤࣦࣵࣥ;
                                    }
                                }

                                ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var7x = var4x;
                                String var8 = var5x;
                                this.ㅤࣦࣵࣥ.server.execute(() -> {
                                    if (var7x == null) {
                                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, var8);
                                    } else {
                                        this.ㅤࣦࣵࣥ(var5, var2, var7x, () -> ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)2, 100, ""));
                                    }
                                });
                            });
                        }
                    } else {
                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, var4.length > this.ㅤࣥࣼࣷ ? "too_fast" : "corrupt");
                        this.ㅤ࣮࣭ࣺ();
                    }
                }
            }
        }

        void ㅤࣦࣵࣥ(ㅤ࣮ࣹࣷ var1, String var2, ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var3, Runnable var4) {
            if (var1.ㅤࣦࣵࣥ(var2)) {
                var4.run();
            } else {
                String var5;
                if ((var5 = var1.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.getUUID(), var3.data().length)) != null) {
                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, var5);
                } else {
                    var1.ㅤࣦࣵࣥ(var2, var3, this.ㅤࣦࣵࣥ.getUUID(), var3x -> {
                        if (var3x) {
                            var4.run();
                        } else {
                            ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var2, (byte)3, 0, "storage");
                        }
                    });
                }
            }
        }

        private void ㅤ࣮࣭ࣺ() {
            this.ㅤࣦࣨࣻ = null;
            this.ㅤ࣯ࣴ࣪ = null;
            this.ㅤࣱࣳࣥ = 0;
        }

        void ㅤࣦࣵࣥ(String var1) {
            if (ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var1) && !this.ㅤ࣮࣭ࣺ.contains(var1) && !var1.equals(this.ㅤ࣭ࣤࣳ)) {
                ㅤ࣮ࣹࣷ var2;
                if ((var2 = ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.server)) != null && var2.ㅤࣦࣵࣥ(var1)) {
                    if (this.ㅤ࣮࣭ࣺ.size() < 32) {
                        this.ㅤ࣮࣭ࣺ.add(var1);
                        this.ㅤࣺ࣬ࣾ.enqueue(var1);
                    }
                } else {
                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var1, (byte)4, 0, "");
                }
            }
        }

        void ㅤࣦࣵࣥ(String var1, final Consumer<String> var2) {
            if (!ㅤࣻ࣪ࣽ.ㅤࣺ࣬ࣾ()) {
                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, "fetch", (byte)3, 0, "disabled");
            } else if (!ㅤࣲ࣬࣬.ㅤࣦࣵࣥ(var1)) {
                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, "fetch", (byte)3, 0, "bad_url");
            } else if (this.ㅤࣲࣶࣥ || this.ㅤࣺ࣬ࣾ() - this.ㅤࣩࣴࣻ < 100L) {
                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, "fetch", (byte)3, 0, "too_fast");
            } else {
                final ㅤ࣮ࣹࣷ var3;
                if ((var3 = ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.server)) != null) {
                    final MinecraftServer var4 = this.ㅤࣦࣵࣥ.server;
                    if (!ㅤࣲ࣬࣬.ㅤࣦࣵࣥ(var1, new ㅤࣲ࣬࣬.ㅤࣩࣸࣻ() {
                        @Override
                        public void ㅤࣦࣵࣥ(int var1) {
                            var4.execute(() -> ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(ㅤࣩࣸࣻ.this.ㅤࣦࣵࣥ, "fetch", (byte)1, var1, ""));
                        }

                        @Override
                        public void ㅤࣦࣵࣥ(ㅤࣶ࣬࣪.ㅤ࣯ࣩࣥ var1) {
                            String var2x = ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(var1.data());
                            var4.execute(() -> {
                                ㅤࣩࣸࣻ.this.ㅤࣲࣶࣥ = false;
                                ㅤࣩࣸࣻ.this.ㅤࣦࣵࣥ(var3, var2x, var1, () -> {
                                    var2.accept(var2x);
                                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(ㅤࣩࣸࣻ.this.ㅤࣦࣵࣥ, "fetch", (byte)2, 100, "");
                                });
                            });
                        }

                        @Override
                        public void ㅤࣦࣵࣥ(String var1) {
                            var4.execute(() -> {
                                ㅤࣩࣸࣻ.this.ㅤࣲࣶࣥ = false;
                                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(ㅤࣩࣸࣻ.this.ㅤࣦࣵࣥ, "fetch", (byte)3, 0, var1);
                            });
                        }
                    })) {
                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, "fetch", (byte)3, 0, "busy");
                    } else {
                        this.ㅤࣲࣶࣥ = true;
                        this.ㅤࣩࣴࣻ = this.ㅤࣺ࣬ࣾ();
                        ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, "fetch", (byte)1, 0, "");
                    }
                }
            }
        }

        void ㅤࣦࣵࣥ() {
            this.ㅤࣥࣼࣷ = Math.min(49152, this.ㅤࣥࣼࣷ + 16384);
            if (this.ㅤࣦࣨࣻ != null && this.ㅤࣺ࣬ࣾ() - this.ㅤࣹࣳࣷ > 600L) {
                ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, this.ㅤࣦࣨࣻ, (byte)3, 0, "timeout");
                this.ㅤ࣮࣭ࣺ();
            }

            if (this.ㅤࣰࣥࣳ == null) {
                if (!this.ㅤࣹࣦ࣪ && !this.ㅤࣺ࣬ࣾ.isEmpty()) {
                    String var4 = (String)this.ㅤࣺ࣬ࣾ.dequeue();
                    this.ㅤ࣮࣭ࣺ.remove(var4);
                    ㅤ࣮ࣹࣷ var5;
                    if ((var5 = ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.server)) != null) {
                        this.ㅤࣹࣦ࣪ = true;
                        var5.ㅤࣦࣵࣥ(var4, var2x -> {
                            this.ㅤࣹࣦ࣪ = false;
                            if (!this.ㅤࣦࣵࣥ.isRemoved()) {
                                if (var2x == null) {
                                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, var4, (byte)4, 0, "");
                                } else {
                                    this.ㅤ࣭ࣤࣳ = var4;
                                    this.ㅤࣰࣥࣳ = var2x;
                                    this.ㅤ࣭ࣩࣶ = 0;
                                }
                            }
                        });
                    }
                }
            } else {
                int var1 = ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.server, 16384);

                while (var1 > 0 && this.ㅤ࣭ࣩࣶ < this.ㅤࣰࣥࣳ.length) {
                    int var2;
                    byte[] var3 = new byte[var2 = Math.min(Math.min(16384, var1), this.ㅤࣰࣥࣳ.length - this.ㅤ࣭ࣩࣶ)];
                    System.arraycopy(this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ, var3, 0, var2);
                    ㅤࣻ࣪ࣽ.ㅤࣰࣥࣳ.send(this.ㅤࣦࣵࣥ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ.length, this.ㅤ࣭ࣩࣶ, var3);
                    this.ㅤ࣭ࣩࣶ += var2;
                    var1 -= var2;
                }

                if (this.ㅤ࣭ࣩࣶ >= this.ㅤࣰࣥࣳ.length) {
                    this.ㅤࣰࣥࣳ = null;
                    this.ㅤ࣭ࣤࣳ = null;
                    this.ㅤ࣭ࣩࣶ = 0;
                }
            }
        }
    }
}
