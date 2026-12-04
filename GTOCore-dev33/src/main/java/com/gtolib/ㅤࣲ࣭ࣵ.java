package com.gtolib;

import com.gtolib.api.quest.Quest;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.UUID;
import net.minecraft.Util;

public final class ㅤࣲ࣭ࣵ {
    public static final ㅤࣲ࣭ࣵ ㅤࣦࣵࣥ = new ㅤࣲ࣭ࣵ(Util.NIL_UUID);
    private final UUID ㅤࣦࣨࣻ;
    boolean ㅤࣺ࣬ࣾ;
    final IntOpenHashSet ㅤ࣮࣭ࣺ = new IntOpenHashSet();

    ㅤࣲ࣭ࣵ(UUID var1) {
        this.ㅤࣦࣨࣻ = var1;
    }

    public UUID ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣨࣻ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public IntOpenHashSet ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public boolean ㅤࣦࣵࣥ(Quest var1) {
        return this.ㅤ࣮࣭ࣺ.contains(var1.ㅤࣲࣵࣴ());
    }

    public boolean ㅤࣦࣨࣻ() {
        return !this.ㅤࣺ࣬ࣾ && this.ㅤ࣮࣭ࣺ.isEmpty();
    }
}
