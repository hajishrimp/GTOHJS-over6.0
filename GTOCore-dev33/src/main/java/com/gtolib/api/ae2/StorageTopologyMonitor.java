package com.gtolib.api.ae2;

import appeng.me.storage.NetworkStorage;
import java.util.Arrays;

public final class StorageTopologyMonitor {
    private static final int ㅤࣦࣵࣥ = 30;
    private static final long ㅤࣺ࣬ࣾ = 1000000000L;
    private static final int[] ㅤ࣮࣭ࣺ = new int[30];
    private static int ㅤࣦࣨࣻ;
    private static int ㅤ࣯ࣴ࣪;
    private static long ㅤࣱࣳࣥ;
    private static long ㅤࣥࣼࣷ;

    private StorageTopologyMonitor() {
    }

    public static void ㅤࣦࣵࣥ() {
        int var0;
        if ((var0 = (int)((System.nanoTime() - ㅤࣱࣳࣥ) / 1000000000L)) > 0) {
            ㅤࣱࣳࣥ += var0 * 1000000000L;
            long var1;
            int var3 = (int)((var1 = NetworkStorage.topologyVersion()) - ㅤࣥࣼࣷ);
            ㅤࣥࣼࣷ = var1;
            if (var0 >= 30) {
                Arrays.fill(ㅤ࣮࣭ࣺ, 0);
                ㅤ࣯ࣴ࣪ = 0;
                ㅤࣦࣨࣻ = 0;
            } else {
                for (int var4 = 0; var4 < var0; var4++) {
                    ㅤࣦࣨࣻ = ㅤࣦࣨࣻ + 1 == 30 ? 0 : ㅤࣦࣨࣻ + 1;
                    ㅤ࣯ࣴ࣪ = ㅤ࣯ࣴ࣪ - ㅤ࣮࣭ࣺ[ㅤࣦࣨࣻ];
                    ㅤ࣮࣭ࣺ[ㅤࣦࣨࣻ] = 0;
                }

                if (var3 > 0) {
                    ㅤ࣮࣭ࣺ[ㅤࣦࣨࣻ] = var3;
                    ㅤ࣯ࣴ࣪ += var3;
                }
            }
        }
    }

    public static int recentChanges() {
        return ㅤ࣯ࣴ࣪;
    }
}
