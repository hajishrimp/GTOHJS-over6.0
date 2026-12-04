package com.gtolib;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.api.misc.FastSavedData;
import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.io.File;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.LevelEvent.Load;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣺ࣭ࣽ extends FastSavedData {
    public static final String ㅤࣦࣵࣥ = "gtocore_records";
    private static final int ㅤࣺ࣬ࣾ = 1;
    private static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ> ㅤ࣮࣭ࣺ;
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ>> ㅤࣦࣨࣻ = ByteBufCodecs.list(
        ㅤ࣮࣭ࣺ = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ::id, ByteBufCodecs.INT, ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ::version, ByteBufCodecs.BYTE_ARRAY, ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ::payload, ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ::new
        )
    );
    private static final O2OOpenCacheHashMap<String, ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<?>> ㅤ࣯ࣴ࣪ = new O2OOpenCacheHashMap();
    @Nullable
    private static ㅤࣺ࣭ࣽ ㅤࣱࣳࣥ;
    private static boolean ㅤࣥࣼࣷ;
    private final O2OOpenCacheHashMap<ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<?>, ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ> ㅤࣹࣳࣷ = new O2OOpenCacheHashMap();
    private final ObjectArrayList<ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ> ㅤࣲ࣯ࣣ = new ObjectArrayList();
    @Nullable
    private File ㅤࣲࣦࣻ;

    private ㅤࣺ࣭ࣽ() {
    }

    public static synchronized <T extends ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ> ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<T> ㅤࣦࣵࣥ(String var0, Supplier<T> var1) {
        if (ㅤ࣯ࣴ࣪.containsKey(var0)) {
            throw new IllegalStateException("\u91cd\u590d\u7684\u8bb0\u5f55\u8868 id\uff1a" + var0);
        }

        ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ var2 = new ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ(var0, var1);
        ㅤ࣯ࣴ࣪.put(var0, var2);
        return var2;
    }

    public static void ㅤࣦࣵࣥ() {
        if (!ㅤࣥࣼࣷ) {
            ㅤࣥࣼࣷ = true;
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, ㅤࣺ࣭ࣽ::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(ㅤࣺ࣭ࣽ::ㅤࣦࣵࣥ);
        }
    }

    @Nullable
    public static <T extends ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ> T ㅤࣦࣵࣥ(ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<T> var0) {
        ㅤࣺ࣭ࣽ var1 = ㅤࣱࣳࣥ;
        if (ㅤࣱࣳࣥ == null) {
            return null;
        }

        ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ var2;
        if ((var2 = (ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ)var1.ㅤࣹࣳࣷ.get(var0)) == null) {
            var2 = (ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ)var0.factory().get();
            var1.ㅤࣹࣳࣷ.put(var0, var2);
        }

        return (T)var2;
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣺ࣭ࣽ var0 = ㅤࣱࣳࣥ;
        if (ㅤࣱࣳࣥ != null) {
            var0.setDirty();
        }
    }

    public static void ㅤ࣮࣭ࣺ() {
        ㅤࣺ࣭ࣽ var0 = ㅤࣱࣳࣥ;
        if (ㅤࣱࣳࣥ != null && var0.ㅤࣲࣦࣻ != null) {
            var0.save(var0.ㅤࣲࣦࣻ);
        }
    }

    private static void ㅤࣦࣵࣥ(Load var0) {
        LevelAccessor var1;
        ServerLevel var2;
        if ((var1 = var0.getLevel()) instanceof ServerLevel && (var2 = (ServerLevel)var1).dimension() == Level.OVERWORLD && ㅤࣱࣳࣥ == null) {
            ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(var2.getDataStorage());
        }
    }

    private static void ㅤࣦࣵࣥ(ServerStoppedEvent var0) {
        ㅤࣱࣳࣥ = null;
    }

    private static ㅤࣺ࣭ࣽ ㅤࣦࣵࣥ(DimensionDataStorage var0) {
        ㅤࣺ࣭ࣽ var1;
        if ((var1 = FastSavedData.getFromFile("gtocore_records", var0, ㅤࣺ࣭ࣽ::ㅤࣦࣵࣥ, ㅤࣺ࣭ࣽ::ㅤࣦࣵࣥ)) == null) {
            var1 = new ㅤࣺ࣭ࣽ();
            var0.cache.put("gtocore_records", var1);
        }

        var1.ㅤࣲࣦࣻ = var0.getDataFile("gtocore_records");
        return var1;
    }

    @Override
    public int version() {
        return 1;
    }

    @Override
    public void save(FriendlyByteBuf var1) {
        ObjectArrayList var2 = new ObjectArrayList(this.ㅤࣹࣳࣷ.size() + this.ㅤࣲ࣯ࣣ.size());
        ObjectIterator var3 = this.ㅤࣹࣳࣷ.object2ObjectEntrySet().fastIterator();

        while (var3.hasNext()) {
            Entry var4;
            ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ var5;
            if (!(var5 = (ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ)(var4 = (Entry)var3.next()).getValue()).ㅤࣺ࣬ࣾ()) {
                FriendlyByteBuf var6 = new FriendlyByteBuf(Unpooled.buffer());

                try {
                    var5.ㅤࣦࣵࣥ(var6);
                    byte[] var7 = new byte[var6.readableBytes()];
                    var6.readBytes(var7);
                    var2.add(new ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ(((ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ)var4.getKey()).id(), var5.ㅤࣦࣵࣥ(), var7));
                } finally {
                    var6.release();
                }
            }
        }

        var2.addAll(this.ㅤࣲ࣯ࣣ);
        ㅤࣦࣨࣻ.encode(var1, var2);
    }

    private static ㅤࣺ࣭ࣽ ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        return ㅤࣦࣵࣥ(var0);
    }

    private static ㅤࣺ࣭ࣽ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        List var5 = (List)ㅤࣦࣨࣻ.decode(var0);
        ㅤࣺ࣭ࣽ var1 = new ㅤࣺ࣭ࣽ();

        for (ㅤࣺ࣭ࣽ.ㅤ࣯ࣩࣥ var2 : var5) {
            ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ var3;
            if ((var3 = (ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ)ㅤ࣯ࣴ࣪.get(var2.id())) == null) {
                var1.ㅤࣲ࣯ࣣ.add(var2);
            } else {
                ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ var4;
                (var4 = (ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ)var3.factory().get()).ㅤࣦࣵࣥ(new FriendlyByteBuf(Unpooled.wrappedBuffer(var2.payload())), var2.version());
                var1.ㅤࣹࣳࣷ.put(var3, var4);
            }
        }

        return var1;
    }

    public record ㅤࣩࣶࣤ<T extends ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ>(String id, Supplier<T> factory) {
        public ㅤࣩࣶࣤ(String id, Supplier<T> factory) {
            this.id = id;
            this.factory = factory;
        }
    }

    record ㅤ࣯ࣩࣥ(String id, int version, byte[] payload) {
        ㅤ࣯ࣩࣥ(String id, int version, byte[] payload) {
            this.id = id;
            this.version = version;
            this.payload = payload;
        }
    }

    public interface ㅤࣩࣸࣻ {
        int ㅤࣦࣵࣥ();

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1);

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1, int var2);

        boolean ㅤࣺ࣬ࣾ();
    }
}
