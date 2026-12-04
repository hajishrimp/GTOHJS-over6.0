package com.gtolib;

import appeng.api.stacks.AEKey;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public sealed interface ㅤ࣬ࣷࣾ permits ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪, ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ, ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬, ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ, ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ, ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ, ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ, ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ, ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ {
    int ㅤࣦࣵࣥ = 24;
    int ㅤࣺ࣬ࣾ = 120;

    ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ();

    void ㅤࣦࣵࣥ(FriendlyByteBuf var1);

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, ㅤ࣬ࣷࣾ var1) {
        var0.writeByte(var1.ㅤࣦࣵࣥ().ordinal());
        var1.ㅤࣦࣵࣥ(var0);
    }

    static ㅤ࣬ࣷࣾ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        switch (ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.values()[Math.floorMod(var0.readByte(), ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.values().length)]) {
            case LINE:
                return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(var0.readComponent(), AEKey.readOptionalKey(var0));
            case RATIO:
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣻࣤ(var0.readFloat(), var0.readComponent());
            case SERIES:
                return ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬.ㅤ࣮࣭ࣺ(var0);
            case TOPOLOGY:
                return ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ.ㅤ࣮࣭ࣺ(var0);
            case MACHINE:
                return ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ.ㅤ࣮࣭ࣺ(var0);
            case TOGGLE:
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣧࣷ(var0.readBoolean(), var0.readComponent());
            case LEVEL:
                return ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ.ㅤ࣮࣭ࣺ(var0);
            case LIST:
                return ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ.ㅤ࣮࣭ࣺ(var0);
            case IDLE:
                return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(var0.readComponent());
            default:
                throw new MatchException(null, null);
        }
    }

    record ㅤ࣮ࣤ࣪(Component text, @Nullable AEKey icon) implements ㅤ࣬ࣷࣾ {
        public ㅤ࣮ࣤ࣪(Component text, AEKey icon) {
            this.text = text;
            this.icon = icon;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LINE;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeComponent(this.text);
            AEKey.writeOptionalKey(var1, this.icon);
        }
    }

    record ㅤࣩࣧࣷ(boolean on, Component label) implements ㅤ࣬ࣷࣾ {
        public ㅤࣩࣧࣷ(boolean on, Component label) {
            this.on = on;
            this.label = label;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOGGLE;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeBoolean(this.on);
            var1.writeComponent(this.label);
        }
    }

    record ㅤࣩࣶࣤ(int value, int max, Component label, @Nullable Component reading) implements ㅤ࣬ࣷࣾ {
        public ㅤࣩࣶࣤ(int var1, int var2, Component var3) {
            this(var1, var2, var3, null);
        }

        public ㅤࣩࣶࣤ(int value, int max, Component label, Component reading) {
            this.value = value;
            this.max = max;
            this.label = label;
            this.reading = reading;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LEVEL;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeVarInt(this.value);
            var1.writeVarInt(this.max);
            var1.writeComponent(this.label);
            var1.writeBoolean(this.reading != null);
            if (this.reading != null) {
                var1.writeComponent(this.reading);
            }
        }

        static ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
            int var1 = var0.readVarInt();
            int var2 = Math.max(1, Math.min(var0.readVarInt(), 65536));
            Component var3 = var0.readComponent();
            Component var4 = var0.readBoolean() ? var0.readComponent() : null;
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣶࣤ(Math.max(0, Math.min(var1, var2)), var2, var3, var4);
        }
    }

    record ㅤࣩࣻࣤ(float ratio, Component label) implements ㅤ࣬ࣷࣾ {
        public ㅤࣩࣻࣤ(float ratio, Component label) {
            this.ratio = ratio;
            this.label = label;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.RATIO;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeFloat(this.ratio);
            var1.writeComponent(this.label);
        }
    }

    record ㅤ࣯࣬ࣾ(List<ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ> rows, Component empty) implements ㅤ࣬ࣷࣾ {
        public ㅤ࣯࣬ࣾ(List<ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ> rows, Component empty) {
            this.rows = rows;
            this.empty = empty;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.LIST;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = Math.min(this.rows.size(), 24);
            var1.writeVarInt(var2);

            for (int var3 = 0; var3 < var2; var3++) {
                ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ var4 = this.rows.get(var3);
                var1.writeComponent(var4.label());
                var1.writeComponent(var4.value());
                var1.writeInt(var4.swatch());
                var1.writeByte(var4.style());
                AEKey.writeOptionalKey(var1, var4.icon());
                if (var4.style() == 5) {
                    var1.writeFloat(var4.ratio());
                }

                var1.writeBoolean(var4.target() != null);
                if (var4.target() != null) {
                    var1.writeGlobalPos(var4.target());
                }
            }

            var1.writeComponent(this.empty);
        }

        static ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
            int var1 = Math.min(var0.readVarInt(), 24);
            ArrayList var2 = new ArrayList(var1);

            for (int var3 = 0; var3 < var1; var3++) {
                Component var4 = var0.readComponent();
                Component var5 = var0.readComponent();
                int var6 = var0.readInt();
                byte var7 = var0.readByte();
                AEKey var8 = AEKey.readOptionalKey(var0);
                float var9 = var7 == 5 ? var0.readFloat() : 0.0F;
                var2.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var4, var5, var6, var7, var8, var9, var0.readBoolean() ? var0.readGlobalPos() : null));
            }

            return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var2, var0.readComponent());
        }
    }

    enum ㅤ࣯ࣩࣥ {
        LINE,
        RATIO,
        SERIES,
        TOPOLOGY,
        MACHINE,
        TOGGLE(true, false),
        LEVEL(true, true),
        LIST,
        IDLE;

        private final boolean interactive;
        private final boolean draggable;

        ㅤ࣯ࣩࣥ() {
            this(false, false);
        }

        ㅤ࣯ࣩࣥ(boolean var3, boolean var4) {
            this.interactive = var3;
            this.draggable = var4;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.interactive;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return this.draggable;
        }
    }

    record ㅤࣣࣵࣼ(Component label, Component value, int swatch, byte style, @Nullable AEKey icon, float ratio, @Nullable GlobalPos target) {
        public static final byte ㅤࣦࣵࣥ = 0;
        public static final byte ㅤࣺ࣬ࣾ = 1;
        public static final byte ㅤ࣮࣭ࣺ = 2;
        public static final byte ㅤࣦࣨࣻ = 3;
        public static final byte ㅤ࣯ࣴ࣪ = 4;
        public static final byte ㅤࣱࣳࣥ = 5;

        public ㅤࣣࣵࣼ(Component var1, Component var2, int var3, byte var4) {
            this(var1, var2, var3, var4, null, 0.0F, null);
        }

        public ㅤࣣࣵࣼ(Component var1, Component var2, int var3, byte var4, @Nullable AEKey var5) {
            this(var1, var2, var3, var4, var5, 0.0F, null);
        }

        public ㅤࣣࣵࣼ(Component var1, Component var2, int var3, byte var4, @Nullable AEKey var5, @Nullable GlobalPos var6) {
            this(var1, var2, var3, var4, var5, 0.0F, var6);
        }

        public ㅤࣣࣵࣼ(Component label, Component value, int swatch, byte style, AEKey icon, float ratio, GlobalPos target) {
            this.label = label;
            this.value = value;
            this.swatch = swatch;
            this.style = style;
            this.icon = icon;
            this.ratio = ratio;
            this.target = target;
        }

        public static ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ ㅤࣦࣵࣥ(Component var0, float var1) {
            return new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var0, Component.empty(), 0, (byte)5, null, var1, null);
        }
    }

    record ㅤࣩࣸࣻ(Component label) implements ㅤ࣬ࣷࣾ {
        public ㅤࣩࣸࣻ(Component label) {
            this.label = label;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.IDLE;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeComponent(this.label);
        }
    }

    record ㅤࣺࣸࣽ(Component[] labels, int[] edges) implements ㅤ࣬ࣷࣾ {
        public ㅤࣺࣸࣽ(Component[] labels, int[] edges) {
            this.labels = labels;
            this.edges = edges;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.TOPOLOGY;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = Math.min(this.labels.length, 64);
            var1.writeVarInt(var2);

            for (int var3 = 0; var3 < var2; var3++) {
                var1.writeComponent(this.labels[var3]);
            }

            int var5 = Math.min(this.edges.length, 512) & -2;
            var1.writeVarInt(var5);

            for (int var4 = 0; var4 < var5; var4++) {
                var1.writeVarInt(this.edges[var4]);
            }
        }

        static ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
            int var1;
            Component[] var2 = new Component[var1 = Math.min(var0.readVarInt(), 64)];

            for (int var3 = 0; var3 < var1; var3++) {
                var2[var3] = var0.readComponent();
            }

            int var6;
            int[] var5 = new int[var6 = Math.min(var0.readVarInt(), 512)];

            for (int var4 = 0; var4 < var6; var4++) {
                var5[var4] = var0.readVarInt();
            }

            return new ㅤ࣬ࣷࣾ.ㅤࣺࣸࣽ(var2, var5);
        }
    }

    record ㅤࣹࣽ࣬(List<BigInteger> points, int intervalSeconds, double divisor, String unit, boolean milli, @Nullable AEKey icon) implements ㅤ࣬ࣷࣾ {
        public ㅤࣹࣽ࣬(List<BigInteger> points, int intervalSeconds, double divisor, String unit, boolean milli, AEKey icon) {
            this.points = points;
            this.intervalSeconds = intervalSeconds;
            this.divisor = divisor;
            this.unit = unit;
            this.milli = milli;
            this.icon = icon;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.SERIES;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = Math.min(this.points.size(), 120);
            var1.writeVarInt(var2);

            for (int var3 = this.points.size() - var2; var3 < this.points.size(); var3++) {
                var1.writeByteArray(this.points.get(var3).toByteArray());
            }

            var1.writeVarInt(this.intervalSeconds);
            var1.writeDouble(this.divisor);
            var1.writeUtf(this.unit, 32);
            var1.writeBoolean(this.milli);
            AEKey.writeOptionalKey(var1, this.icon);
        }

        static ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬ ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
            int var1 = Math.min(var0.readVarInt(), 120);
            ArrayList var2 = new ArrayList(var1);

            for (int var3 = 0; var3 < var1; var3++) {
                var2.add(new BigInteger(var0.readByteArray(64)));
            }

            return new ㅤ࣬ࣷࣾ.ㅤࣹࣽ࣬(var2, var0.readVarInt(), var0.readDouble(), var0.readUtf(32), var0.readBoolean(), AEKey.readOptionalKey(var0));
        }
    }

    record ㅤࣺࣾࣴ(Component[] lines, float progress) implements ㅤ࣬ࣷࣾ {
        public ㅤࣺࣾࣴ(Component[] lines, float progress) {
            this.lines = lines;
            this.progress = progress;
        }

        @Override
        public ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            return ㅤ࣬ࣷࣾ.ㅤ࣯ࣩࣥ.MACHINE;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            int var2 = Math.min(this.lines.length, 24);
            var1.writeVarInt(var2);

            for (int var3 = 0; var3 < var2; var3++) {
                var1.writeComponent(this.lines[var3]);
            }

            var1.writeFloat(this.progress);
        }

        static ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
            int var1;
            Component[] var2 = new Component[var1 = Math.min(var0.readVarInt(), 24)];

            for (int var3 = 0; var3 < var1; var3++) {
                var2[var3] = var0.readComponent();
            }

            return new ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ(var2, var0.readFloat());
        }
    }
}
