package com.gtolib;

import com.gtolib.api.wireless.energy.EnergyPort;
import it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue;

public final class ㅤࣲࣺࣼ {
    static final int ㅤࣦࣵࣥ = 20;
    static final int ㅤࣺ࣬ࣾ = 1200;
    private final ObjectHeapPriorityQueue<ㅤࣲࣺࣼ.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ = new ObjectHeapPriorityQueue((var0, var1) -> Integer.compare(var0.at, var1.at));

    public void ㅤࣦࣵࣥ(EnergyPort var1, int var2) {
        this.ㅤ࣮࣭ࣺ.enqueue(new ㅤࣲࣺࣼ.ㅤࣩࣸࣻ(var1, var2));
    }

    public void ㅤࣦࣵࣥ(int var1) {
        while (!this.ㅤ࣮࣭ࣺ.isEmpty()) {
            ㅤࣲࣺࣼ.ㅤࣩࣸࣻ var2;
            if ((var2 = (ㅤࣲࣺࣼ.ㅤࣩࣸࣻ)this.ㅤ࣮࣭ࣺ.first()).at > var1) {
                return;
            }

            this.ㅤ࣮࣭ࣺ.dequeue();
            if (var2.port.ㅤࣦࣨࣻ == var2.at) {
                var2.port.ㅤࣲࣦࣻ();
            }
        }
    }

    public static int ㅤࣺ࣬ࣾ(int var0) {
        return var0 <= 0 ? 20 : Math.min(var0 << 1, 1200);
    }

    record ㅤࣩࣸࣻ(EnergyPort port, int at) {
        ㅤࣩࣸࣻ(EnergyPort port, int at) {
            this.port = port;
            this.at = at;
        }
    }
}
