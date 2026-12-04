package com.gtolib;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.suried.gtoutils.schedule.Signal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣯ࣦࣴ extends SavedData {
    public static final int ㅤࣦࣵࣥ = 32;
    public static final int ㅤࣺ࣬ࣾ = 32;
    public static final ResourceLocation ㅤ࣮࣭ࣺ = GTOCore.id("share");
    public static final ㅤࣰࣤࣻ<?> ㅤࣦࣨࣻ = new ㅤࣰࣤࣻ.ㅤ࣮ࣤ࣪() {
        @Override
        public ResourceLocation ㅤࣦࣵࣥ() {
            return ㅤ࣯ࣦࣴ.ㅤ࣮࣭ࣺ;
        }

        @Override
        public String ㅤࣺ࣬ࣾ() {
            return "gtocore.monitor.source.share";
        }

        @Override
        public List<ㅤࣰࣤࣻ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
            return List.of();
        }

        @Override
        public boolean ㅤࣦࣵࣥ(ServerLevel var1, BlockPos var2, Direction var3) {
            return true;
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var2, ㅤࣷࣷࣧ var3, ㅤࣰࣤࣻ.ㅤࣩࣶࣤ var4) {
            return null;
        }
    };
    private static final Codec<Map<UUID, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ>> ㅤ࣯ࣴ࣪ = Codec.unboundedMap(UUIDUtil.STRING_CODEC, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
    private static final String ㅤࣱࣳࣥ = "gtocore_monitor_shares";
    private final Map<UUID, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ> ㅤࣥࣼࣷ = new LinkedHashMap<>();
    private int ㅤࣹࣳࣷ;
    private final Signal ㅤࣲ࣯ࣣ = new Signal();

    private ㅤ࣯ࣦࣴ() {
    }

    public static ㅤ࣯ࣦࣴ ㅤࣦࣵࣥ(MinecraftServer var0) {
        return (ㅤ࣯ࣦࣴ)var0.overworld().getDataStorage().computeIfAbsent(ㅤ࣯ࣦࣴ::ㅤࣦࣵࣥ, ㅤ࣯ࣦࣴ::new, "gtocore_monitor_shares");
    }

    private static ㅤ࣯ࣦࣴ ㅤࣦࣵࣥ(CompoundTag var0) {
        ㅤ࣯ࣦࣴ var1 = new ㅤ࣯ࣦࣴ();
        if (var0.contains("shares", 10)) {
            ㅤ࣯ࣴ࣪.parse(NbtOps.INSTANCE, var0.get("shares")).result().ifPresent(var1.ㅤࣥࣼࣷ::putAll);
        }

        return var1;
    }

    public CompoundTag save(CompoundTag var1) {
        ㅤ࣯ࣴ࣪.encodeStart(NbtOps.INSTANCE, this.ㅤࣥࣼࣷ).result().ifPresent(var1x -> var1.put("shares", var1x));
        return var1;
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Nullable
    public ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(UUID var1) {
        this.ㅤࣲ࣯ࣣ.track();
        return this.ㅤࣥࣼࣷ.get(var1);
    }

    public List<Entry<UUID, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ>> ㅤࣺ࣬ࣾ(UUID var1) {
        this.ㅤࣲ࣯ࣣ.track();
        ArrayList var2 = new ArrayList();
        Iterator var3 = this.ㅤࣥࣼࣷ.entrySet().iterator();

        while (var3.hasNext()) {
            Entry var4;
            if (((ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ)(var4 = (Entry)var3.next()).getValue()).ㅤࣦࣵࣥ(var1)) {
                var2.add(var4);
            }
        }

        return var2;
    }

    public void ㅤࣦࣵࣥ(ServerLevel var1, BlockPos var2, Direction var3, ㅤ࣯࣮ࣽ var4) {
        if (var4.ㅤࣲࣦࣻ != null && var4.ㅤࣦࣨࣻ()) {
            ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var5;
            if (!(var5 = new ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ(var1.dimension(), var2.immutable(), var3, var4.ㅤࣲ࣯ࣣ, var4.ㅤࣹ࣪ࣵ, List.copyOf(var4.ㅤ࣫ࣼࣴ)))
                .equals(this.ㅤࣥࣼࣷ.get(var4.ㅤࣲࣦࣻ))) {
                this.ㅤࣥࣼࣷ.put(var4.ㅤࣲࣦࣻ, var5);
                this.ㅤࣹࣳࣷ++;
                this.setDirty();
                this.ㅤࣲ࣯ࣣ.emit();
            }
        }
    }

    public void ㅤ࣮࣭ࣺ(@Nullable UUID var1) {
        if (var1 != null && this.ㅤࣥࣼࣷ.remove(var1) != null) {
            this.ㅤࣹࣳࣷ++;
            this.setDirty();
            this.ㅤࣲ࣯ࣣ.emit();
        }
    }

    @Nullable
    public static ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(MinecraftServer var0, UUID var1, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var2) {
        ServerLevel var3;
        if ((var3 = var0.getLevel(var2.dim())) != null && var3.isLoaded(var2.pos())) {
            BlockEntity var4;
            ㅤ࣭ࣧ࣫ var5;
            ㅤ࣯࣮ࣽ var6;
            return (var4 = var3.getBlockEntity(var2.pos())) instanceof ㅤ࣭ࣧ࣫
                    && (var6 = (var5 = (ㅤ࣭ࣧ࣫)var4).ㅤࣦࣵࣥ(var2.side())) != null
                    && var6.ㅤࣦࣨࣻ()
                    && var1.equals(var6.ㅤࣲࣦࣻ)
                ? var6
                : null;
        } else {
            return null;
        }
    }

    public void ㅤࣺ࣬ࣾ(MinecraftServer var1, UUID var2, ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ var3) {
        ServerLevel var4;
        if ((var4 = var1.getLevel(var3.dim())) != null && var4.isLoaded(var3.pos()) && ㅤࣦࣵࣥ(var1, var2, var3) == null) {
            this.ㅤ࣮࣭ࣺ(var2);
        }
    }

    public record ㅤ࣯ࣩࣥ(UUID id, String name) {
        public static final Codec<ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(UUIDUtil.CODEC.fieldOf("id").forGetter(ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ::id), Codec.STRING.optionalFieldOf("name", "").forGetter(ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ::name))
                .apply(var0, ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ::new)
        );

        public ㅤ࣯ࣩࣥ(UUID id, String name) {
            this.id = id;
            this.name = name;
        }

        public static ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Player var0) {
            return new ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ(var0.getUUID(), var0.getGameProfile().getName());
        }
    }

    public record ㅤࣩࣸࣻ(ResourceKey<Level> dim, BlockPos pos, Direction side, @Nullable UUID placer, String label, List<ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ> members) {
        public static final Codec<ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    ResourceKey.codec(Registries.DIMENSION).fieldOf("dim").forGetter(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ::dim),
                    BlockPos.CODEC.fieldOf("pos").forGetter(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ::pos),
                    Direction.CODEC.fieldOf("side").forGetter(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ::side),
                    UUIDUtil.CODEC.optionalFieldOf("placer").forGetter(var0x -> Optional.ofNullable(var0x.placer)),
                    Codec.STRING.optionalFieldOf("label", "").forGetter(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ::label),
                    ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.listOf().optionalFieldOf("members", List.of()).forGetter(ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ::members)
                )
                .apply(var0, (var0x, var1, var2, var3, var4, var5) -> new ㅤ࣯ࣦࣴ.ㅤࣩࣸࣻ(var0x, var1, var2, (UUID)var3.orElse(null), var4, var5))
        );

        public ㅤࣩࣸࣻ(ResourceKey<Level> dim, BlockPos pos, Direction side, UUID placer, String label, List<ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ> members) {
            this.dim = dim;
            this.pos = pos;
            this.side = side;
            this.placer = placer;
            this.label = label;
            this.members = members;
        }

        public boolean ㅤࣦࣵࣥ(UUID var1) {
            Iterator var2 = this.members.iterator();

            while (var2.hasNext()) {
                if (((ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ)var2.next()).id().equals(var1)) {
                    return true;
                }
            }

            return false;
        }
    }
}
