package com.gtolib;

import com.gtolib.api.scope.GTOScopes;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkLevel;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkStatus;

public final class ㅤࣲࣵࣥ {
    private static final long ㅤࣦࣵࣥ = 10000L;
    private static final int ㅤࣺ࣬ࣾ = 16;

    private ㅤࣲࣵࣥ() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.SERVER.install("chunk_stall_watchdog", (var0, var1) -> {
            Thread var2;
            (var2 = new Thread(() -> ㅤࣦࣵࣥ(var1), "GTO Chunk Stall Watchdog")).setDaemon(true);
            var2.start();
            var0.onDispose(var2::interrupt);
        });
    }

    private static void ㅤࣦࣵࣥ(MinecraftServer var0) {
        int var1 = -2147483648;
        long var2 = System.currentTimeMillis();
        boolean var4 = false;

        while (true) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException var8) {
                return;
            }

            int var5 = var0.getTickCount();
            long var6 = System.currentTimeMillis();
            if (var5 != var1) {
                var1 = var5;
                var2 = var6;
                var4 = false;
            } else {
                Thread var10;
                StackTraceElement[] var11;
                if (!var4 && var6 - var2 >= 10000L && (var10 = var0.getRunningThread()) != null && ㅤࣦࣵࣥ(var11 = var10.getStackTrace())) {
                    var4 = true;

                    try {
                        GTOCore.LOGGER.warn(ㅤࣦࣵࣥ(var0, var11, var6 - var2));
                    } catch (Throwable var9) {
                        GTOCore.LOGGER.warn("Chunk stall report failed", var9);
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(StackTraceElement[] var0) {
        int var1 = 0;

        while (var1 < var0.length && !var0[var1].getClassName().equals("net.minecraft.util.thread.BlockableEventLoop")) {
            var1++;
        }

        while (var1 < var0.length && var0[var1].getClassName().equals("net.minecraft.util.thread.BlockableEventLoop")) {
            var1++;
        }

        return var1 < var0.length && var0[var1].getClassName().startsWith("net.minecraft.server.level.ServerChunkCache");
    }

    private static String ㅤࣦࣵࣥ(MinecraftServer var0, StackTraceElement[] var1, long var2) {
        StringBuilder var15 = new StringBuilder("Server thread has been blocked on a chunk load for ")
            .append(var2)
            .append(" ms, tick ")
            .append(var0.getTickCount());
        int var3 = ChunkLevel.byStatus(ChunkStatus.FULL);
        Iterator var12 = var0.getAllLevels().iterator();

        while (var12.hasNext()) {
            ServerLevel var4;
            ServerChunkCache var5 = (var4 = (ServerLevel)var12.next()).getChunkSource();
            int var6 = 0;
            int var7 = 0;
            StringBuilder var8 = new StringBuilder();
            ObjectIterator var9 = var5.chunkMap.visibleChunkMap.values().iterator();

            while (var9.hasNext()) {
                ChunkHolder var10;
                if ((var10 = (ChunkHolder)var9.next()).getTicketLevel() <= var3 && !var10.getFullChunkFuture().isDone()) {
                    var7++;
                    if (var6++ < 16) {
                        var8.append("\n    ")
                            .append(var10.getPos())
                            .append(" ticket=")
                            .append(var10.getTicketLevel())
                            .append(" queue=")
                            .append(var10.getQueueLevel())
                            .append(" full=")
                            .append(var10.getFullStatus())
                            .append(" last=")
                            .append(var10.getLastAvailableStatus())
                            .append(" save=")
                            .append(ㅤࣦࣵࣥ(var10.getChunkToSave()))
                            .append(" futures=");

                        for (Pair var11 : var10.getAllFutures()) {
                            var8.append(ㅤࣦࣵࣥ((CompletableFuture<?>)var11.getSecond()));
                        }
                    }
                }
            }

            if (var7 != 0) {
                var15.append("\n  ")
                    .append(var4.dimension().location())
                    .append(": ")
                    .append(var7)
                    .append(" holders below FULL with ticket, ")
                    .append(var5.getPendingTasksCount())
                    .append(" pending main thread chunk tasks, ")
                    .append(var5.chunkMap.visibleChunkMap.size())
                    .append(" visible")
                    .append(var8);
            }
        }

        var15.append("\n  threads:");
        Iterator var13 = Thread.getAllStackTraces().entrySet().iterator();

        while (var13.hasNext()) {
            Entry var16;
            String var17;
            if ((var17 = ((Thread)(var16 = (Entry)var13.next()).getKey()).getName()).startsWith("Worker-") || var17.startsWith("IO-Worker")) {
                StackTraceElement[] var18 = (StackTraceElement[])var16.getValue();
                var15.append(' ')
                    .append(var17)
                    .append('=')
                    .append(((Thread)var16.getKey()).getState())
                    .append('@')
                    .append(var18.length > 0 ? var18[0].getMethodName() : "-");
            }
        }

        var15.append("\n  server thread:");

        for (int var14 = 0; var14 < Math.min(24, var1.length); var14++) {
            var15.append("\n    at ").append(var1[var14]);
        }

        return var15.toString();
    }

    private static char ㅤࣦࣵࣥ(CompletableFuture<?> var0) {
        if (var0 == null) {
            return '.';
        } else if (!var0.isDone()) {
            return 'P';
        } else if (var0.isCompletedExceptionally()) {
            return 'E';
        } else {
            Object var1;
            if ((var1 = var0.getNow(null)) instanceof Either) {
                Either var2;
                return (char)((var2 = (Either)var1).left().isPresent() ? 'O' : 'U');
            } else {
                return 'D';
            }
        }
    }
}
