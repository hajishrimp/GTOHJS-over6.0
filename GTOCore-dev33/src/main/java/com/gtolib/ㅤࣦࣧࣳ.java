package com.gtolib;

import com.gto.datasynclib.util.VersionedFriendlyByteBuf;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.level.LevelStore;
import com.suried.gtoutils.schedule.Cadence;
import io.netty.handler.codec.DecoderException;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainer.Strategy;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.level.ChunkEvent.Load;
import net.minecraftforge.eventbus.api.EventPriority;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦࣧࣳ extends FastSavedData {
    public static final String ㅤࣦࣵࣥ = "gtolib_explosions";
    private static final int ㅤࣺ࣬ࣾ = 1;
    private static final long ㅤ࣮࣭ࣺ = 8000000L;
    private static final int ㅤࣦࣨࣻ = 200;
    private static final int ㅤ࣯ࣴ࣪ = 1024;
    private static final LevelStore<ㅤࣦࣧࣳ> ㅤࣱࣳࣥ = LevelStore.create(() -> null);
    private static final BlockState ㅤࣥࣼࣷ = Blocks.AIR.defaultBlockState();
    private static final Predicate<BlockState> ㅤࣹࣳࣷ = var0 -> var0.is(Blocks.BEDROCK);
    private static final Predicate<BlockState> ㅤࣲ࣯ࣣ = var0 -> var0.getLightEmission() > 0;
    private static final EnumSet<Types> ㅤࣲࣦࣻ = EnumSet.of(Types.WORLD_SURFACE, Types.OCEAN_FLOOR, Types.MOTION_BLOCKING, Types.MOTION_BLOCKING_NO_LEAVES);
    private static boolean ㅤ࣭ࣤࣳ;
    @Nullable
    private static ServerLevel ㅤࣰࣥࣳ;
    private final ObjectArrayList<ㅤࣦࣧࣳ.ㅤࣩࣸࣻ> ㅤ࣭ࣩࣶ = new ObjectArrayList();
    @Nullable
    private ServerLevel ㅤࣹࣦ࣪;

    public static synchronized void ㅤࣦࣵࣥ() {
        if (!ㅤ࣭ࣤࣳ) {
            ㅤ࣭ࣤࣳ = true;
            MinecraftForge.EVENT_BUS.addListener(ㅤࣦࣧࣳ::ㅤࣦࣵࣥ);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, ㅤࣦࣧࣳ::ㅤࣦࣵࣥ);
        }
    }

    public static ㅤࣦࣧࣳ ㅤࣦࣵࣥ(ServerLevel var0) {
        ㅤࣦࣧࣳ var1;
        if ((var1 = ㅤࣺ࣬ࣾ(var0)) != null) {
            return var1;
        }

        (var1 = FastSavedData.get("gtolib_explosions", var0.getDataStorage(), ㅤࣦࣧࣳ::ㅤࣦࣵࣥ, ㅤࣦࣧࣳ::ㅤࣺ࣬ࣾ, ㅤࣦࣧࣳ::new)).ㅤ࣮࣭ࣺ(var0);
        return var1;
    }

    @Nullable
    public static ㅤࣦࣧࣳ ㅤࣺ࣬ࣾ(ServerLevel var0) {
        return (ㅤࣦࣧࣳ)ㅤࣱࣳࣥ.getIfPresent(var0);
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣭ࣩࣶ.size();
    }

    public long ㅤ࣮࣭ࣺ() {
        long var1 = 0L;
        ObjectListIterator var3 = this.ㅤ࣭ࣩࣶ.iterator();

        while (var3.hasNext()) {
            ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var4 = (ㅤࣦࣧࣳ.ㅤࣩࣸࣻ)var3.next();
            var1 += var4.ㅤࣹࣳࣷ;
        }

        return var1;
    }

    public void ㅤࣦࣵࣥ(ㅤࣩࣣࣹ var1, boolean var2, int var3, int var4) {
        ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var5;
        if ((var5 = new ㅤࣦࣧࣳ.ㅤࣩࣸࣻ(var1, var2)).ㅤࣹࣳࣷ != 0) {
            this.ㅤ࣭ࣩࣶ.add(var5);
            var5.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, var3, var4);
            this.setDirty();
        }
    }

    private void ㅤ࣮࣭ࣺ(ServerLevel var1) {
        this.ㅤࣹࣦ࣪ = var1;
        ㅤࣱࣳࣥ.set(var1, this);
        ObjectListIterator var2 = this.ㅤ࣭ࣩࣶ.iterator();

        while (var2.hasNext()) {
            ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var3;
            ㅤࣩࣣࣹ var4 = (var3 = (ㅤࣦࣧࣳ.ㅤࣩࣸࣻ)var2.next()).ㅤࣦࣵࣥ;
            var3.ㅤࣦࣵࣥ(var1, var4.minX() + var4.maxX() >> 1 >> 4, var4.minZ() + var4.maxZ() >> 1 >> 4);
        }
    }

    public static void ㅤࣦࣨࣻ() {
        GTOScopes.LEVEL
            .install(
                "explosions",
                (var0, var1) -> {
                    ㅤࣦࣧࣳ var2;
                    if (ㅤࣺ࣬ࣾ(var1) == null
                        && (var2 = FastSavedData.getFromFile("gtolib_explosions", var1.getDataStorage(), ㅤࣦࣧࣳ::ㅤࣦࣵࣥ, ㅤࣦࣧࣳ::ㅤࣺ࣬ࣾ)) != null
                        && !var2.ㅤ࣭ࣩࣶ.isEmpty()) {
                        var2.ㅤ࣮࣭ࣺ(var1);
                    }

                    var0.repeat(Cadence.every(1), () -> {
                        ㅤࣦࣧࣳ var1x;
                        if ((var1x = ㅤࣺ࣬ࣾ(var1)) != null && !var1x.ㅤ࣭ࣩࣶ.isEmpty()) {
                            var1x.ㅤࣦࣵࣥ(System.nanoTime() + 8000000L);
                        }
                    });
                }
            );
    }

    private static void ㅤࣦࣵࣥ(Load var0) {
        LevelAccessor var2;
        if ((var2 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            if (var0.getChunk() instanceof LevelChunk) {
                ㅤࣦࣧࣳ var4;
                if ((var4 = ㅤࣺ࣬ࣾ(var1)) != null && !var4.ㅤ࣭ࣩࣶ.isEmpty()) {
                    ChunkPos var3 = var0.getChunk().getPos();
                    if (var1.getServer().isSameThread()) {
                        var4.ㅤࣦࣵࣥ(var3.x, var3.z);
                        return;
                    }

                    var1.getServer().execute(() -> var4.ㅤࣦࣵࣥ(var3.x, var3.z));
                    return;
                }

                return;
            }
        }
    }

    private static void ㅤࣦࣵࣥ(EntityJoinLevelEvent var0) {
        if (ㅤࣰࣥࣳ != null && var0.getLevel() == ㅤࣰࣥࣳ && (var0.getEntity() instanceof ItemEntity || var0.getEntity() instanceof ExperienceOrb)) {
            var0.setCanceled(true);
        }
    }

    private void ㅤࣦࣵࣥ(int var1, int var2) {
        ObjectListIterator var3 = this.ㅤ࣭ࣩࣶ.iterator();

        while (var3.hasNext()) {
            ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var4;
            if ((var4 = (ㅤࣦࣧࣳ.ㅤࣩࣸࣻ)var3.next()).ㅤࣦࣵࣥ(var1, var2)) {
                var4.ㅤࣲ࣯ࣣ.enqueue(ChunkPos.asLong(var1, var2));
            }
        }
    }

    public void ㅤࣦࣵࣥ(long var1) {
        ServerLevel var3 = this.ㅤࣹࣦ࣪;
        if (this.ㅤࣹࣦ࣪ != null) {
            ServerChunkCache var4 = var3.getChunkSource();

            for (int var5 = 0; var5 < this.ㅤ࣭ࣩࣶ.size(); var5++) {
                ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var6;
                (var6 = (ㅤࣦࣧࣳ.ㅤࣩࣸࣻ)this.ㅤ࣭ࣩࣶ.get(var5)).ㅤࣦࣵࣥ();

                while (!var6.ㅤࣲ࣯ࣣ.isEmpty()) {
                    if (System.nanoTime() >= var1) {
                        return;
                    }

                    long var7;
                    int var9 = ChunkPos.getX(var7 = var6.ㅤࣲ࣯ࣣ.dequeueLong());
                    int var10 = ChunkPos.getZ(var7);
                    if (var6.ㅤࣦࣵࣥ(var9, var10)) {
                        LevelChunk var11;
                        if ((var11 = var4.getChunkNow(var9, var10)) == null) {
                            var6.ㅤࣦࣵࣥ(var7);
                        } else {
                            ㅤࣦࣵࣥ(var3, var11, var6.ㅤࣦࣵࣥ, var6.ㅤࣺ࣬ࣾ);
                            var6.ㅤࣺ࣬ࣾ(var9, var10);
                            this.setDirty();
                        }
                    }
                }

                if (var6.ㅤࣹࣳࣷ == 0) {
                    this.ㅤ࣭ࣩࣶ.remove(var5--);
                    this.setDirty();
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerLevel var0, LevelChunk var1, ㅤࣩࣣࣹ var2, boolean var3) {
        ChunkPos var4;
        int var5 = (var4 = var1.getPos()).getMinBlockX();
        int var6 = var4.getMinBlockZ();
        int var7 = var0.getMinBuildHeight();
        int var8 = var0.getMaxBuildHeight() - 1;
        int[] var9 = new int[256];
        int[] var10 = new int[256];
        int[] var11 = new int[256];
        int[] var12 = new int[2];
        boolean var13 = false;

        for (int var14 = 0; var14 < 256; var14++) {
            var11[var14] = -2147483648;
            if (var2.ㅤࣦࣵࣥ(var5 + (var14 & 15), var6 + (var14 >> 4), var7, var8, var12)) {
                var9[var14] = var12[0];
                var10[var14] = var12[1];
                var13 = true;
            } else {
                var9[var14] = 2147483647;
                var10[var14] = -2147483648;
            }
        }

        if (var13) {
            ObjectArrayList var37 = new ObjectArrayList();
            ObjectArrayList var29 = new ObjectArrayList();
            Iterator var30 = var1.getBlockEntities().keySet().iterator();

            while (var30.hasNext()) {
                BlockPos var32;
                int var34 = (var32 = (BlockPos)var30.next()).getX() & 15 | (var32.getZ() & 15) << 4;
                if (var32.getY() >= var9[var34] && var32.getY() <= var10[var34]) {
                    var37.add(var32);
                    var29.add(var1.getBlockState(var32));
                }
            }

            ThreadedLevelLightEngine var31 = var0.getChunkSource().getLightEngine();
            LevelChunkSection[] var33 = var1.getSections();
            LongArrayList var35 = new LongArrayList();
            LongArrayList var36 = new LongArrayList();
            boolean var15 = false;

            for (int var16 = 0; var16 < var33.length; var16++) {
                LevelChunkSection var17;
                if (!(var17 = var33[var16]).hasOnlyAir()) {
                    int var18;
                    int var19;
                    int var20 = (var19 = SectionPos.sectionToBlockCoord(var18 = var1.getSectionYFromSectionIndex(var16))) + 15;
                    boolean var21 = true;
                    int var22 = 0;

                    for (int var23 = 0; var23 < 256; var23++) {
                        if (var9[var23] <= var19 && var10[var23] >= var20) {
                            var22 = 1;
                        } else {
                            var21 = false;
                            if (var9[var23] <= var20 && var10[var23] >= var19) {
                                var22 = 1;
                            }
                        }
                    }

                    if (var22) {
                        PalettedContainer var52 = var17.getStates();
                        if (!var21 || !var3 && var52.maybeHas(ㅤࣹࣳࣷ)) {
                            for (int var50 = 0; var50 < 256; var50++) {
                                var22 = Math.max(var9[var50], var19);
                                int var53 = Math.min(var10[var50], var20);
                                if (var22 <= var53) {
                                    int var24 = var50 & 15;
                                    int var25 = var50 >> 4;

                                    while (var53 >= var22) {
                                        BlockState var26;
                                        if (!(var26 = var17.getBlockState(var24, var53 & 15, var25)).isAir() && (var3 || !var26.is(Blocks.BEDROCK))) {
                                            var17.setBlockState(var24, var53 & 15, var25, ㅤࣥࣼࣷ, false);
                                            if (var53 > var11[var50]) {
                                                var11[var50] = var53;
                                            }

                                            if (var26.getLightEmission() > 0) {
                                                var35.add(BlockPos.asLong(var5 + var24, var53, var6 + var25));
                                            }

                                            if (!var15) {
                                                if (var36.size() < 1024) {
                                                    var36.add(BlockPos.asLong(var5 + var24, var53, var6 + var25));
                                                } else {
                                                    var15 = true;
                                                }
                                            }
                                        }

                                        var53--;
                                    }
                                }
                            }

                            if (var17.hasOnlyAir()) {
                                var31.updateSectionStatus(SectionPos.of(var4.x, var18, var4.z), true);
                            }
                        } else {
                            if (var52.maybeHas(ㅤࣲ࣯ࣣ)) {
                                ㅤࣦࣵࣥ(var17, var5, var19, var6, var35);
                            }

                            var33[var16] = new LevelChunkSection(
                                new PalettedContainer(Block.BLOCK_STATE_REGISTRY, ㅤࣥࣼࣷ, Strategy.SECTION_STATES), var17.getBiomes()
                            );

                            for (int var49 = 0; var49 < 256; var49++) {
                                var11[var49] = Math.max(var11[var49], var20);
                            }

                            var31.updateSectionStatus(SectionPos.of(var4.x, var18, var4.z), true);
                            var15 = true;
                        }
                    }
                }
            }

            if (!var37.isEmpty()) {
                ServerLevel var38 = ㅤࣰࣥࣳ;
                ㅤࣰࣥࣳ = var0;

                try {
                    for (int var41 = 0; var41 < var37.size(); var41++) {
                        BlockPos var47 = (BlockPos)var37.get(var41);
                        if (var1.getBlockState(var47).isAir()) {
                            ((BlockState)var29.get(var41)).onRemove(var0, var47, ㅤࣥࣼࣷ, false);
                            var1.removeBlockEntity(var47);
                        }
                    }
                } finally {
                    ㅤࣰࣥࣳ = var38;
                }
            }

            for (Types var42 : ㅤࣲࣦࣻ) {
                Arrays.fill(var1.getOrCreateHeightmapUnprimed(var42).getRawData(), 0L);
            }

            Heightmap.primeHeightmaps(var1, ㅤࣲࣦࣻ);
            MutableBlockPos var40 = new MutableBlockPos();

            for (int var43 = 0; var43 < 256; var43++) {
                if (var11[var43] != -2147483648) {
                    var1.getSkyLightSources().update(var1, var43 & 15, var11[var43], var43 >> 4);
                    var31.checkBlock(var40.set(var5 + (var43 & 15), var11[var43], var6 + (var43 >> 4)));
                }
            }

            for (int var44 = 0; var44 < var35.size(); var44++) {
                var31.checkBlock(var40.set(var35.getLong(var44)));
            }

            if (var15) {
                ClientboundLevelChunkWithLightPacket var45 = new ClientboundLevelChunkWithLightPacket(var1, var31, null, null);
                Iterator var48 = var0.getChunkSource().chunkMap.getPlayers(var4, false).iterator();

                while (var48.hasNext()) {
                    ((ServerPlayer)var48.next()).connection.send(var45);
                }
            } else {
                for (int var46 = 0; var46 < var36.size(); var46++) {
                    var0.getChunkSource().blockChanged(var40.set(var36.getLong(var46)));
                }
            }

            var1.setUnsaved(true);
        }
    }

    private static void ㅤࣦࣵࣥ(LevelChunkSection var0, int var1, int var2, int var3, LongArrayList var4) {
        for (int var5 = 0; var5 < 16; var5++) {
            for (int var6 = 0; var6 < 16; var6++) {
                for (int var7 = 0; var7 < 16; var7++) {
                    if (var0.getBlockState(var7, var5, var6).getLightEmission() > 0) {
                        var4.add(BlockPos.asLong(var1 + var7, var2 + var5, var3 + var6));
                    }
                }
            }
        }
    }

    @Override
    public int version() {
        return 1;
    }

    @Override
    public void save(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤ࣭ࣩࣶ.size());
        ObjectListIterator var2 = this.ㅤ࣭ࣩࣶ.iterator();

        while (var2.hasNext()) {
            ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var3 = (ㅤࣦࣧࣳ.ㅤࣩࣸࣻ)var2.next();
            ㅤࣩࣣࣹ.ㅤࣦࣵࣥ.encode(var1, var3.ㅤࣦࣵࣥ);
            var1.writeBoolean(var3.ㅤࣺ࣬ࣾ);
            var1.writeVarInt(var3.ㅤࣥࣼࣷ.length);
            long[] var8;
            int var4 = (var8 = var3.ㅤࣥࣼࣷ).length;

            for (int var5 = 0; var5 < var4; var5++) {
                long var6 = var8[var5];
                var1.writeLong(var6);
            }
        }
    }

    private static ㅤࣦࣧࣳ ㅤࣦࣵࣥ(VersionedFriendlyByteBuf var0) {
        if (var0.version() != 1) {
            throw new DecoderException("gtolib_explosions declares version " + var0.version() + ", this build reads 1");
        } else {
            ㅤࣦࣧࣳ var1 = ㅤࣦࣵࣥ(var0);
            if (var0.isReadable()) {
                throw new DecoderException("gtolib_explosions has trailing bytes");
            } else {
                return var1;
            }
        }
    }

    private static ㅤࣦࣧࣳ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        throw new DecoderException("gtolib_explosions has no legacy format");
    }

    public static ㅤࣦࣧࣳ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        ㅤࣦࣧࣳ var1 = new ㅤࣦࣧࣳ();
        int var2 = var0.readVarInt();

        for (int var3 = 0; var3 < var2; var3++) {
            ㅤࣩࣣࣹ var4 = (ㅤࣩࣣࣹ)ㅤࣩࣣࣹ.ㅤࣦࣵࣥ.decode(var0);
            boolean var5 = var0.readBoolean();
            long[] var6 = new long[var0.readVarInt()];

            for (int var7 = 0; var7 < var6.length; var7++) {
                var6[var7] = var0.readLong();
            }

            ㅤࣦࣧࣳ.ㅤࣩࣸࣻ var8;
            if ((var8 = new ㅤࣦࣧࣳ.ㅤࣩࣸࣻ(var4, var5, var6)).ㅤࣹࣳࣷ > 0) {
                var1.ㅤ࣭ࣩࣶ.add(var8);
            }
        }

        return var1;
    }

    static final class ㅤࣩࣸࣻ {
        final ㅤࣩࣣࣹ ㅤࣦࣵࣥ;
        final boolean ㅤࣺ࣬ࣾ;
        private final int ㅤ࣮࣭ࣺ;
        private final int ㅤࣦࣨࣻ;
        private final int ㅤ࣯ࣴ࣪;
        private final int ㅤࣱࣳࣥ;
        final long[] ㅤࣥࣼࣷ;
        int ㅤࣹࣳࣷ;
        final LongArrayFIFOQueue ㅤࣲ࣯ࣣ = new LongArrayFIFOQueue();
        private final Long2IntOpenHashMap ㅤࣲࣦࣻ = new Long2IntOpenHashMap();
        private final LongArrayList ㅤ࣭ࣤࣳ = new LongArrayList();

        ㅤࣩࣸࣻ(ㅤࣩࣣࣹ var1, boolean var2) {
            this(var1, var2, null);
        }

        ㅤࣩࣸࣻ(ㅤࣩࣣࣹ var1, boolean var2, long @Nullable [] var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = (boolean)var2;
            this.ㅤ࣮࣭ࣺ = var1.minX() >> 4;
            this.ㅤࣦࣨࣻ = var1.minZ() >> 4;
            this.ㅤ࣯ࣴ࣪ = (var1.maxX() >> 4) - this.ㅤ࣮࣭ࣺ + 1;
            this.ㅤࣱࣳࣥ = (var1.maxZ() >> 4) - this.ㅤࣦࣨࣻ + 1;
            var2 = this.ㅤ࣯ࣴ࣪ * this.ㅤࣱࣳࣥ;
            if (var3 != null && var3.length == var2 + 63 >> 6) {
                this.ㅤࣥࣼࣷ = var3;
            } else {
                this.ㅤࣥࣼࣷ = new long[var2 + 63 >> 6];

                for (int var10 = 0; var10 < this.ㅤ࣯ࣴ࣪; var10++) {
                    for (int var4 = 0; var4 < this.ㅤࣱࣳࣥ; var4++) {
                        int var5 = this.ㅤ࣮࣭ࣺ + var10 << 4;
                        int var6 = this.ㅤࣦࣨࣻ + var4 << 4;
                        if (!var1.ㅤࣦࣵࣥ(var5, var6, var5 + 15, var6 + 15)) {
                            this.ㅤࣦࣵࣥ(var10 * this.ㅤࣱࣳࣥ + var4);
                        }
                    }
                }
            }

            int var11 = 0;
            long[] var12 = this.ㅤࣥࣼࣷ;
            int var13 = this.ㅤࣥࣼࣷ.length;

            for (int var14 = 0; var14 < var13; var14++) {
                long var7 = var12[var14];
                var11 += Long.bitCount(var7);
            }

            this.ㅤࣹࣳࣷ = var2 - var11;
        }

        private void ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣥࣼࣷ[var1 >> 6] = this.ㅤࣥࣼࣷ[var1 >> 6] | 1L << (var1 & 63);
        }

        boolean ㅤࣦࣵࣥ(int var1, int var2) {
            var1 -= this.ㅤ࣮࣭ࣺ;
            var2 -= this.ㅤࣦࣨࣻ;
            if (var1 >= 0 && var2 >= 0 && var1 < this.ㅤ࣯ࣴ࣪ && var2 < this.ㅤࣱࣳࣥ) {
                var1 = var1 * this.ㅤࣱࣳࣥ + var2;
                return (this.ㅤࣥࣼࣷ[var1 >> 6] & 1L << (var1 & 63)) == 0L;
            } else {
                return false;
            }
        }

        void ㅤࣺ࣬ࣾ(int var1, int var2) {
            this.ㅤࣦࣵࣥ((var1 - this.ㅤ࣮࣭ࣺ) * this.ㅤࣱࣳࣥ + var2 - this.ㅤࣦࣨࣻ);
            this.ㅤࣹࣳࣷ--;
            this.ㅤࣲࣦࣻ.remove(ChunkPos.asLong(var1, var2));
        }

        void ㅤࣦࣵࣥ(long var1) {
            if (this.ㅤࣲࣦࣻ.addTo(var1, 1) + 1 <= 200) {
                this.ㅤ࣭ࣤࣳ.add(var1);
            } else {
                this.ㅤࣲࣦࣻ.remove(var1);
            }
        }

        void ㅤࣦࣵࣥ() {
            if (!this.ㅤ࣭ࣤࣳ.isEmpty()) {
                for (int var1 = 0; var1 < this.ㅤ࣭ࣤࣳ.size(); var1++) {
                    this.ㅤࣲ࣯ࣣ.enqueue(this.ㅤ࣭ࣤࣳ.getLong(var1));
                }

                this.ㅤ࣭ࣤࣳ.clear();
            }
        }

        void ㅤࣦࣵࣥ(@Nullable ServerLevel var1, int var2, int var3) {
            if (var1 != null) {
                ServerChunkCache var12 = var1.getChunkSource();
                LongArrayList var4 = new LongArrayList();

                for (int var5 = 0; var5 < this.ㅤ࣯ࣴ࣪; var5++) {
                    for (int var6 = 0; var6 < this.ㅤࣱࣳࣥ; var6++) {
                        int var7 = this.ㅤ࣮࣭ࣺ + var5;
                        int var8 = this.ㅤࣦࣨࣻ + var6;
                        if (this.ㅤࣦࣵࣥ(var7, var8) && var12.getChunkNow(var7, var8) != null) {
                            var4.add(ChunkPos.asLong(var7, var8));
                        }
                    }
                }

                long[] var13;
                long[] var14 = new long[(var13 = var4.toLongArray()).length];

                for (int var15 = 0; var15 < var13.length; var15++) {
                    long var17 = ChunkPos.getX(var13[var15]) - var2;
                    long var10 = ChunkPos.getZ(var13[var15]) - var3;
                    var14[var15] = var17 * var17 + var10 * var10 << 32 | var15;
                }

                Arrays.sort(var14);
                long[] var16 = var14;
                int var18 = var14.length;

                for (int var9 = 0; var9 < var18; var9++) {
                    long var19 = var16[var9];
                    this.ㅤࣲ࣯ࣣ.enqueue(var13[(int)var19]);
                }
            }
        }
    }
}
