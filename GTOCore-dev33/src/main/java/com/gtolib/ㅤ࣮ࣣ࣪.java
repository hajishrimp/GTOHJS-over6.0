package com.gtolib;

import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import java.util.UUID;
import net.minecraft.Util;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣮ࣣ࣪ {
    public static final byte ㅤࣦࣵࣥ = 0;
    public static final byte ㅤࣺ࣬ࣾ = 1;
    public static final byte ㅤ࣮࣭ࣺ = 2;
    public static final byte ㅤࣦࣨࣻ = 3;
    public static final byte ㅤ࣯ࣴ࣪ = 4;
    public static final byte ㅤࣱࣳࣥ = 5;
    public static final byte ㅤࣥࣼࣷ = 6;
    public static final byte ㅤࣹࣳࣷ = 7;
    public static final byte ㅤࣲ࣯ࣣ = 8;
    public static final byte ㅤࣲࣦࣻ = 9;
    public static final byte ㅤ࣭ࣤࣳ = 10;
    public static final byte ㅤࣰࣥࣳ = 11;
    public static final byte ㅤ࣭ࣩࣶ = 12;
    static final byte ㅤࣹࣦ࣪ = 13;
    private final byte ㅤࣲࣶࣥ;
    private final int ㅤࣩࣴࣻ;
    private final long ㅤ࣮ࣽࣨ;
    @Nullable
    private final UUID ㅤࣹ࣪ࣵ;

    ㅤ࣮ࣣ࣪(byte var1, int var2, long var3, @Nullable UUID var5) {
        this.ㅤࣲࣶࣥ = var1;
        this.ㅤࣩࣴࣻ = var2;
        this.ㅤ࣮ࣽࣨ = var3;
        this.ㅤࣹ࣪ࣵ = var5;
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(int var0, long var1) {
        return new ㅤ࣮ࣣ࣪((byte)0, var0, var1, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(Task var0, long var1) {
        return ㅤࣦࣵࣥ(var0.ㅤࣲࣵࣴ(), var1);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(int var0, long var1) {
        return new ㅤ࣮ࣣ࣪((byte)1, var0, var1, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(QuestObject var0, long var1) {
        return ㅤࣺ࣬ࣾ(var0.ㅤࣴ࣫ࣧ(), var1);
    }

    public static ㅤ࣮ࣣ࣪ ㅤ࣮࣭ࣺ(int var0, long var1) {
        return new ㅤ࣮ࣣ࣪((byte)2, var0, var1, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(QuestObject var0, long var1) {
        return ㅤ࣮࣭ࣺ(var0.ㅤࣴ࣫ࣧ(), var1);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(int var0) {
        return new ㅤ࣮ࣣ࣪((byte)3, var0, 0L, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(QuestObject var0) {
        return ㅤࣦࣵࣥ(var0.ㅤࣴ࣫ࣧ());
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(int var0) {
        return new ㅤ࣮ࣣ࣪((byte)4, var0, 0L, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(QuestObject var0) {
        return ㅤࣺ࣬ࣾ(var0.ㅤࣴ࣫ࣧ());
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(UUID var0, int var1) {
        return new ㅤ࣮ࣣ࣪((byte)5, var1, 0L, var0);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(Reward var0, UUID var1) {
        return ㅤࣦࣵࣥ(var0.ㅤࣲ࣮ࣤ() ? Util.NIL_UUID : var1, var0.ㅤࣲࣵࣴ());
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(UUID var0, int var1) {
        return new ㅤ࣮ࣣ࣪((byte)6, var1, 0L, var0);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(Reward var0, UUID var1) {
        return ㅤࣺ࣬ࣾ(var0.ㅤࣲ࣮ࣤ() ? Util.NIL_UUID : var1, var0.ㅤࣲࣵࣴ());
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(int var0, int var1) {
        return new ㅤ࣮ࣣ࣪((byte)7, var0, var1, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(Quest var0, int var1) {
        return ㅤࣦࣵࣥ(var0.ㅤࣲࣵࣴ(), var1);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣨࣻ(int var0, long var1) {
        return new ㅤ࣮ࣣ࣪((byte)8, var0, var1, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(Quest var0, long var1) {
        return ㅤࣦࣨࣻ(var0.ㅤࣲࣵࣴ(), var1);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(boolean var0) {
        return new ㅤ࣮ࣣ࣪((byte)9, 0, var0 ? 1L : 0L, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣺ࣬ࣾ(boolean var0) {
        return new ㅤ࣮ࣣ࣪((byte)10, 0, var0 ? 1L : 0L, null);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(UUID var0, int var1, boolean var2) {
        return new ㅤ࣮ࣣ࣪((byte)11, var1, var2 ? 1L : 0L, var0);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(UUID var0, Quest var1, boolean var2) {
        return ㅤࣦࣵࣥ(var0, var1.ㅤࣲࣵࣴ(), var2);
    }

    public static ㅤ࣮ࣣ࣪ ㅤࣦࣵࣥ(UUID var0, boolean var1) {
        return new ㅤ࣮ࣣ࣪((byte)12, 0, var1 ? 1L : 0L, var0);
    }

    public byte ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣩࣴࣻ;
    }

    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤ࣮ࣽࣨ != 0L;
    }

    @Nullable
    public UUID ㅤ࣯ࣴ࣪() {
        return this.ㅤࣹ࣪ࣵ;
    }

    @Override
    public String toString() {
        return "QuestOp[" + this.ㅤࣲࣶࣥ + "," + this.ㅤࣩࣴࣻ + "," + this.ㅤ࣮ࣽࣨ + (this.ㅤࣹ࣪ࣵ == null ? "" : "," + this.ㅤࣹ࣪ࣵ) + "]";
    }
}
