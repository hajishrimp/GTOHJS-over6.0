package com.gtolib;

import com.gtolib.monitor.HudBoard;
import com.mojang.serialization.Codec;
import com.suried.gtoutils.schedule.Signal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣩࣾࣷ {
    private static final Codec<List<String>> ㅤ࣭ࣩࣶ = Codec.STRING.listOf();
    private static final int ㅤࣹࣦ࣪ = 512;
    public final HudBoard ㅤࣦࣵࣥ = new HudBoard();
    public int ㅤࣺ࣬ࣾ = 10;
    public long ㅤ࣮࣭ࣺ;
    @Nullable
    public ㅤࣩࣤ࣪ ㅤࣦࣨࣻ;
    public long ㅤ࣯ࣴ࣪ = -9223372036854775808L;
    public int ㅤࣱࣳࣥ = -1;
    public final ArrayDeque<List<HudBoard.Entry>> ㅤࣥࣼࣷ = new ArrayDeque<>();
    public final ArrayDeque<List<HudBoard.Entry>> ㅤࣹࣳࣷ = new ArrayDeque<>();
    public int ㅤࣲ࣯ࣣ = -1;
    @Nullable
    List<String> ㅤࣲࣦࣻ;
    public long ㅤ࣭ࣤࣳ;
    public final Signal ㅤࣰࣥࣳ = new Signal();

    public void ㅤࣦࣵࣥ(ㅤࣩࣾࣷ var1) {
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ);
        this.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ == null ? null : new ArrayList<>(var1.ㅤࣲࣦࣻ);
    }

    public CompoundTag ㅤࣦࣵࣥ() {
        CompoundTag var1 = this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
        if (this.ㅤࣲࣦࣻ != null) {
            ㅤ࣭ࣩࣶ.encodeStart(NbtOps.INSTANCE, this.ㅤࣲࣦࣻ).result().ifPresent(var1x -> var1.put("known", var1x));
        }

        return var1;
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
        this.ㅤࣲࣦࣻ = var1.contains("known")
            ? ㅤ࣭ࣩࣶ.parse(NbtOps.INSTANCE, var1.get("known")).result().map(var0 -> new ArrayList<>(var0.subList(0, Math.min(var0.size(), 512)))).orElse(null)
            : null;
    }
}
