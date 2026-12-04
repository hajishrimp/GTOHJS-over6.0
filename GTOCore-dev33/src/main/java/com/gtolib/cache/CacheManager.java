package com.gtolib.cache;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.holder.IntHolder;
import com.gto.datasynclib.util.holder.LongHolder;
import com.gto.datasynclib.util.holder.ObjHolder;
import com.gtocore.config.GTOConfig;
import com.gtolib.GTOCore;
import com.gtolib.MixinConfigPlugin;
import com.gtolib.ㅤࣰࣩࣺ;
import com.gtolib.ㅤ࣭ࣧ࣬;
import com.gtolib.ㅤࣲࣺࣶ;
import com.gtolib.ㅤࣳࣽ࣫;
import com.gtolib.ㅤࣺࣸࣵ;
import com.gtolib.ㅤࣰࣾࣼ;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.utils.FileUtils;
import it.unimi.dsi.fastutil.Pair;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.packs.PackType;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;

public final class CacheManager {
    public static Map<String, Pair<Map<String, byte[]>, Map<PackType, ㅤ࣭ࣧ࣬>>> ㅤࣦࣵࣥ = Collections.emptyMap();
    public static final StreamCodec<FriendlyByteBuf, Map<String, byte[]>> ㅤࣺ࣬ࣾ = ByteBufCodecs.map(
        ConcurrentHashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.BYTE_ARRAY
    );
    public static boolean ㅤ࣮࣭ࣺ = false;
    private static List<ㅤࣳࣽ࣫> ㅤࣦࣨࣻ = new ArrayList<>();
    private static boolean ㅤ࣯ࣴ࣪;

    private CacheManager() {
    }

    public static synchronized void ㅤࣦࣵࣥ(ㅤࣳࣽ࣫ var0) {
        if (ㅤࣦࣨࣻ != null) {
            ㅤࣦࣨࣻ.add(var0);
        }
    }

    public static synchronized void ㅤࣦࣵࣥ() {
        if (!ㅤ࣯ࣴ࣪ && ㅤ࣯ࣴ࣪()) {
            ㅤ࣯ࣴ࣪ = true;
            FileUtils.ㅤࣺ࣬ࣾ(getCacheFile("resources"), var0 -> {
                try {
                    long var1 = System.currentTimeMillis();
                    int var3 = var0.readVarInt();
                    ㅤࣦࣵࣥ = new HashMap<>(var3);

                    for (int var4 = 0; var4 < var3; var4++) {
                        String var5 = var0.readUtf();
                        Map var6 = (Map)ㅤࣺ࣬ࣾ.decode(var0);
                        Map var7;
                        if ((var7 = ㅤࣦࣵࣥ(var0)) != null) {
                            ㅤࣦࣵࣥ.put(var5, Pair.of(var6, var7));
                        }
                    }

                    GTOCore.LOGGER.info("Loaded cached resources took {} ms", System.currentTimeMillis() - var1);
                } catch (Exception var8) {
                    GTOCore.LOGGER.error("Failed to load cached resources", var8);
                }
            });
            ㅤ࣮࣭ࣺ = true;
        }
    }

    public static synchronized void ㅤࣺ࣬ࣾ() {
        if (ㅤ࣮࣭ࣺ) {
            ㅤ࣮࣭ࣺ = false;
            ㅤࣦࣵࣥ(() -> {
                ㅤࣲࣺࣶ.ㅤ࣮࣭ࣺ();
                ㅤࣦࣨࣻ.forEach(ㅤࣳࣽ࣫::clearCache);
                ㅤࣦࣨࣻ = null;
            });
        }
    }

    private static Map<PackType, ㅤ࣭ࣧ࣬> ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        EnumMap var1 = new EnumMap(PackType.class);
        ㅤࣰࣩࣺ var2;
        ㅤࣰࣩࣺ var3;
        if ((var2 = ㅤࣰࣩࣺ.ㅤࣦࣵࣥ(var0)) != null && (var3 = ㅤࣰࣩࣺ.ㅤࣦࣵࣥ(var0)) != null) {
            var1.put(PackType.CLIENT_RESOURCES, var2 instanceof ㅤࣰࣾࣼ ? null : (ㅤ࣭ࣧ࣬)var2);
            var1.put(PackType.SERVER_DATA, var3 instanceof ㅤࣰࣾࣼ ? null : (ㅤ࣭ࣧ࣬)var3);
        }

        return var1.isEmpty() ? null : var1;
    }

    public static void ㅤ࣮࣭ࣺ() {
        if (FMLLoader.isProduction()) {
            ㅤࣦࣵࣥ(
                () -> {
                    Set var0 = Set.of("ldlib", "gtceu", "gtocore", "ad_astra", "deeperdarker");
                    ArrayList var1 = new ArrayList();
                    List var7 = FMLLoader.getLoadingModList().getMods().stream().filter(var2x -> {
                        if (var1.size() < var0.size() && var0.contains(var2x.getModId())) {
                            var1.add(var2x);
                            return false;
                        } else {
                            return true;
                        }
                    }).toList();
                    FMLLoader.getLoadingModList().getMods().clear();
                    FMLLoader.getLoadingModList().getMods().addAll(var1);
                    FMLLoader.getLoadingModList().getMods().addAll(var7);
                    ObjHolder var8 = new ObjHolder();
                    IntHolder var9 = new IntHolder(0);
                    LongHolder var2 = new LongHolder(0L);
                    File var3;
                    if ((var3 = GTOCore.ㅤࣺ࣬ࣾ("hash")).exists() && var3.canRead()) {
                        try {
                            FileUtils.loadFromFile(var3, var3x -> {
                                var8.value = var3x.readUtf();
                                var9.value = var3x.readVarInt();
                                var2.value = var3x.readLong();
                                return null;
                            });
                        } catch (Exception var6) {
                        }
                    }

                    MixinConfigPlugin.hash = FileUtils.ㅤࣦࣵࣥ(FMLLoader.getLoadingModList().getModFileById("gtocore").getFile().getFilePath().toFile(), "MD5")
                        .substring(0, 6);
                    FileUtils.saveToFile(null, var3, (var0x, var1x) -> {
                        var0x.writeUtf(MixinConfigPlugin.hash);
                        var0x.writeVarInt(FMLLoader.getLoadingModList().getModFiles().size());
                        var0x.writeLong(RuleManager.ㅤࣦࣵࣥ().ㅤࣦࣨࣻ());
                    });
                    if (var9.value != FMLLoader.getLoadingModList().getModFiles().size() || !MixinConfigPlugin.hash.equals(var8.value)) {
                        FileUtils.ㅤࣺ࣬ࣾ(GTOCore.ㅤࣺ࣬ࣾ("cache"));
                    }

                    if (var2.value != RuleManager.ㅤࣦࣵࣥ().ㅤࣦࣨࣻ()) {
                        try {
                            Files.deleteIfExists(getCacheFile("json/recipes").toPath());
                        } catch (IOException var5) {
                        }
                    }

                    if (FMLEnvironment.dist.isClient()) {
                        ㅤࣺࣸࣵ.ㅤࣦࣵࣥ();
                    }

                    ㅤࣦࣵࣥ();
                }
            );
        }
    }

    public static void ㅤࣦࣨࣻ() {
        if (FMLLoader.isProduction() && FMLEnvironment.dist.isClient()) {
            ㅤࣺࣸࣵ.ㅤࣺ࣬ࣾ();
        }
    }

    public static File getCacheFile(String var0) {
        return GTOCore.ㅤࣺ࣬ࣾ("cache/" + var0);
    }

    private static void ㅤࣦࣵࣥ(Runnable var0) {
        Thread var1;
        (var1 = new Thread(var0)).setPriority(1);
        var1.setDaemon(true);
        var1.start();
    }

    public static boolean ㅤ࣯ࣴ࣪() {
        return GTOConfig.INSTANCE.misc.cacheResources && FMLLoader.isProduction();
    }
}
