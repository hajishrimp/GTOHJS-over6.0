package com.gtolib.utils;

import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣥࣻ;
import com.gtolib.ㅤࣦࣷࣴ;
import com.gtolib.ㅤࣧࣼࣨ;
import com.gtolib.ㅤ࣭࣫ࣥ;
import com.gtolib.ㅤࣵࣤ࣬;
import com.gtolib.ㅤࣾࣴ࣪;
import com.gtolib.ㅤࣹࣾࣤ;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class WalletUtils {
    private WalletUtils() {
    }

    private static ㅤࣾࣴ࣪ ㅤ࣮࣭ࣺ(Level var0) {
        if (var0 != null && !var0.isClientSide()) {
            ServerLevel var1;
            if ((var1 = var0 instanceof ServerLevel ? (ServerLevel)var0 : null) == null) {
                GTOCore.LOGGER
                    .error(
                        "\u83b7\u53d6\u94b1\u5305\u6570\u636e\u5931\u8d25\uff1a\u65e2\u4e0d\u662f\u5ba2\u6237\u7aef\u4e16\u754c\u4e5f\u4e0d\u662f\u670d\u52a1\u7aef\u4e16\u754c\uff1a[{}]",
                        var0.getClass().getName()
                    );
                return null;
            }

            try {
                return ㅤࣾࣴ࣪.ㅤࣦࣵࣥ(var1);
            } catch (Exception var2) {
                GTOCore.LOGGER.error("\u83b7\u53d6WalletSavedData\u5b9e\u4f8b\u5f02\u5e38", var2);
                return null;
            }
        } else {
            return null;
        }
    }

    private static ㅤࣹࣾࣤ ㅤ࣯ࣴ࣪(UUID var0, Level var1) {
        if (var0 == null) {
            return null;
        }

        ㅤࣾࣴ࣪ var2;
        return (var2 = ㅤ࣮࣭ࣺ(var1)) != null ? var2.ㅤࣦࣵࣥ(var0) : null;
    }

    private static ㅤࣹࣾࣤ ㅤࣦࣵࣥ(UUID var0, String var1, Level var2) {
        if (var0 != null && var2 != null) {
            var1 = var1 != null && !var1.isEmpty() ? var1 : "Unknown player";
            ㅤࣾࣴ࣪ var5;
            if ((var5 = ㅤ࣮࣭ࣺ(var2)) == null) {
                return null;
            }

            try {
                return var5.ㅤࣦࣵࣥ(var0, var1);
            } catch (Exception var3) {
                GTOCore.LOGGER.error("\u83b7\u53d6/\u521b\u5efa\u73a9\u5bb6[{}]\u94b1\u5305\u5f02\u5e38", var0, var3);
                return null;
            }
        } else {
            GTOCore.LOGGER.error("\u83b7\u53d6/\u521b\u5efa\u94b1\u5305\u5931\u8d25\uff1a\u73a9\u5bb6UUID={}, \u4e16\u754c\u5b9e\u4f8b={}", var0, var2);
            return null;
        }
    }

    public static boolean ㅤࣦࣵࣥ(UUID var0, Level var1) {
        return var0 == null || var1 == null ? false : ㅤ࣯ࣴ࣪(var0, var1) != null;
    }

    public static boolean hasWallet(Player var0) {
        return var0 != null && ㅤࣦࣵࣥ(var0.getUUID(), var0.level());
    }

    public static boolean createAndInitializeWallet(UUID var0, Level var1, String var2) {
        if (var0 != null && var1 != null) {
            return ㅤࣦࣵࣥ(var0, var2, var1) != null;
        }

        GTOCore.LOGGER.error("\u521b\u5efa\u94b1\u5305\u5931\u8d25\uff1a\u73a9\u5bb6UUID={}, \u4e16\u754c\u5b9e\u4f8b={}", var0, var1);
        return false;
    }

    public static Object2ObjectMap<UUID, String> getAllWalletPlayers(Level var0) {
        if (var0 == null) {
            return Object2ObjectMaps.emptyMap();
        }

        ㅤࣾࣴ࣪ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0)) == null) {
            return Object2ObjectMaps.emptyMap();
        }

        Object2ObjectOpenHashMap var1 = new Object2ObjectOpenHashMap();
        var2.ㅤࣦࣵࣥ().forEach(var1x -> var1.put(var1x.ㅤ࣯ࣴ࣪(), var1x.ㅤࣱࣳࣥ()));
        return Object2ObjectMaps.unmodifiable(var1);
    }

    public static long addCurrency(UUID var0, Level var1, String var2, long var3) {
        if (var3 > 0L && var2 != null && !var2.isEmpty() && var0 != null && var1 != null) {
            ㅤࣹࣾࣤ var5;
            return (var5 = ㅤ࣯ࣴ࣪(var0, var1)) == null ? 0L : var5.ㅤࣦࣵࣥ(var2, var3);
        } else {
            return 0L;
        }
    }

    public static long subtractCurrency(UUID var0, Level var1, String var2, long var3) {
        if (var3 > 0L && var2 != null && !var2.isEmpty() && var0 != null && var1 != null) {
            ㅤࣹࣾࣤ var5;
            return (var5 = ㅤ࣯ࣴ࣪(var0, var1)) == null ? 0L : var5.ㅤࣦࣵࣥ(var2, -var3);
        } else {
            return 0L;
        }
    }

    public static void setCurrencies(UUID var0, Level var1, O2LOpenCacheHashMap<String> var2) {
        if (var0 != null && var1 != null) {
            ㅤࣹࣾࣤ var3;
            if ((var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null) {
                var3.ㅤࣦࣵࣥ(var2);
            }
        }
    }

    public static void updatePlayerName(UUID var0, Level var1, String var2) {
        if (var0 != null && var1 != null && var2 != null && !var2.isEmpty()) {
            ㅤࣹࣾࣤ var3;
            if ((var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null) {
                var3.ㅤ࣮࣭ࣺ(var2);
            }
        }
    }

    public static long getCurrencyAmount(UUID var0, Level var1, String var2) {
        ㅤࣹࣾࣤ var3;
        return (var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var3.ㅤࣦࣵࣥ(var2) : 0L;
    }

    public static long getCurrencyAmount(Player var0, String var1) {
        return var0 == null ? 0L : getCurrencyAmount(var0.getUUID(), var0.level(), var1);
    }

    public static Object2LongMap<String> ㅤࣺ࣬ࣾ(UUID var0, Level var1) {
        ㅤࣹࣾࣤ var2;
        return (var2 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var2.ㅤࣺ࣬ࣾ() : Object2LongMaps.emptyMap();
    }

    public static Object2LongMap<String> ㅤࣺ࣬ࣾ(Player var0) {
        return var0 == null ? Object2LongMaps.emptyMap() : ㅤࣺ࣬ࣾ(var0.getUUID(), var0.level());
    }

    public static long ㅤࣦࣵࣥ(UUID var0, Level var1, String var2, ㅤ࣭࣫ࣥ var3, long var4) {
        if (var0 != null && var2 != null && !var2.isEmpty() && var3 != null && var1 != null && var4 > 0L) {
            ㅤࣹࣾࣤ var6;
            if ((var6 = ㅤ࣯ࣴ࣪(var0, var1)) == null) {
                return 0L;
            }

            try {
                return var6.ㅤࣦࣵࣥ(var2, var3, var4, var1);
            } catch (Exception var7) {
                GTOCore.LOGGER.error("\u73a9\u5bb6[{}]\u6dfb\u52a0\u4ea4\u6613[{}]\u5f02\u5e38", new Object[]{var0, var2, var7});
                return 0L;
            }
        } else {
            return 0L;
        }
    }

    public static long ㅤ࣮࣭ࣺ(UUID var0, Level var1, String var2, long var3) {
        return ㅤࣦࣵࣥ(var0, var1, var2, new ㅤࣦࣷࣴ(), var3);
    }

    public static long addTimingCompressionStrategyTransaction(UUID var0, Level var1, String var2, long var3, long var5) {
        return ㅤࣦࣵࣥ(var0, var1, var2, new ㅤࣰࣥࣻ(var3), var5);
    }

    public static long addScheduledDeletion(UUID var0, Level var1, String var2, long var3, long var5) {
        return ㅤࣦࣵࣥ(var0, var1, var2, new ㅤࣧࣼࣨ(var3), var5);
    }

    public static long ㅤࣦࣵࣥ(UUID var0, Level var1, String var2, long var3, long var5, String var7, long var8) {
        ㅤࣵࣤ࣬ var10 = new ㅤࣵࣤ࣬(var5, var7, var8);
        return ㅤࣦࣵࣥ(var0, var1, var2, var10, var3);
    }

    public static long getTransactionMinuteAmount(UUID var0, Level var1, String var2, long var3) {
        if (var0 != null && var2 != null && var1 != null) {
            ㅤࣹࣾࣤ var5;
            return (var5 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var5.ㅤࣦࣵࣥ(var2, var3, var1) : 0L;
        } else {
            return 0L;
        }
    }

    public static long getTransactionTotalAmount(UUID var0, Level var1, String var2) {
        if (var0 != null && var2 != null && var1 != null) {
            ㅤࣹࣾࣤ var3;
            return (var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var3.ㅤࣦࣵࣥ(var2, var1) : 0L;
        } else {
            return 0L;
        }
    }

    public static Set<String> ㅤ࣮࣭ࣺ(UUID var0, Level var1) {
        if (var0 != null && var1 != null) {
            ㅤࣹࣾࣤ var2;
            return (var2 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var2.ㅤ࣮࣭ࣺ() : Collections.emptySet();
        } else {
            return Collections.emptySet();
        }
    }

    public static Set<String> ㅤ࣮࣭ࣺ(Player var0) {
        return var0 == null ? Collections.emptySet() : ㅤ࣮࣭ࣺ(var0.getUUID(), var0.level());
    }

    public static String ㅤ࣯ࣴ࣪(UUID var0, Level var1, String var2) {
        if (var0 != null && var2 != null && var1 != null) {
            ㅤࣹࣾࣤ var3;
            return (var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var3.ㅤࣺ࣬ࣾ(var2) : null;
        } else {
            return null;
        }
    }

    public static Long2LongMap ㅤࣱࣳࣥ(UUID var0, Level var1, String var2) {
        if (var0 != null && var2 != null) {
            ㅤࣹࣾࣤ var3;
            return (Long2LongMap)((var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var3.ㅤࣺ࣬ࣾ(var2, var1) : Long2LongMaps.EMPTY_MAP);
        } else {
            return Long2LongMaps.EMPTY_MAP;
        }
    }

    public static long getGameMinuteKey(Level var0) {
        return var0 == null ? 0L : ㅤࣹࣾࣤ.ㅤࣦࣵࣥ(var0.getGameTime());
    }

    public static long ㅤࣦࣨࣻ(Player var0) {
        return ㅤࣹࣾࣤ.ㅤࣦࣵࣥ(var0.getCommandSenderWorld().getGameTime());
    }

    public static void addTagToWallet(UUID var0, Level var1, String var2, String var3) {
        if (var0 != null && var1 != null && var2 != null && var3 != null) {
            ㅤࣹࣾࣤ var4;
            if ((var4 = ㅤ࣯ࣴ࣪(var0, var1)) != null) {
                var4.ㅤࣦࣵࣥ(var2, var3);
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ(UUID var0, Level var1, String var2, String var3) {
        if (var0 != null && var1 != null && var2 != null && var3 != null) {
            ㅤࣹࣾࣤ var4;
            if ((var4 = ㅤ࣯ࣴ࣪(var0, var1)) != null) {
                var4.ㅤࣺ࣬ࣾ(var2, var3);
            }
        }
    }

    public static boolean containsTagValueInWallet(UUID var0, Level var1, String var2, String var3) {
        ㅤࣹࣾࣤ var4;
        return var0 != null && var1 != null && var2 != null && var3 != null ? (var4 = ㅤ࣯ࣴ࣪(var0, var1)) != null && var4.ㅤ࣮࣭ࣺ(var2, var3) : false;
    }

    public static Set<String> ㅤࣦࣨࣻ(UUID var0, Level var1) {
        if (var0 != null && var1 != null) {
            ㅤࣹࣾࣤ var2;
            return (var2 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var2.ㅤࣦࣨࣻ() : Collections.emptySet();
        } else {
            return Collections.emptySet();
        }
    }

    public static Set<String> ㅤࣥࣼࣷ(UUID var0, Level var1, String var2) {
        if (var0 != null && var1 != null && var2 != null) {
            ㅤࣹࣾࣤ var3;
            return (var3 = ㅤ࣯ࣴ࣪(var0, var1)) != null ? var3.ㅤࣦࣨࣻ(var2) : Collections.emptySet();
        } else {
            return Collections.emptySet();
        }
    }
}
