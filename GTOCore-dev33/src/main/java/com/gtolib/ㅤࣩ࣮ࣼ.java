package com.gtolib;

import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.api.rule.RulePreset;
import net.minecraft.network.FriendlyByteBuf;

public enum ㅤࣩ࣮ࣼ {
    BOOL(ByteBufCodecs.BOOL.cast()),
    INT(ByteBufCodecs.INT.cast()),
    LONG(ByteBufCodecs.LONG.cast()),
    FLOAT(ByteBufCodecs.FLOAT.cast()),
    DOUBLE(ByteBufCodecs.DOUBLE.cast()),
    TIER(RulePreset.CODEC);

    private static final ㅤࣩ࣮ࣼ[] VALUES = values();
    private final StreamCodec<FriendlyByteBuf, ?> codec;

    ㅤࣩ࣮ࣼ(StreamCodec<FriendlyByteBuf, ?> var3) {
        this.codec = var3;
    }

    void ㅤࣦࣵࣥ(FriendlyByteBuf var1, Object var2) {
        var1.writeByte(this.ordinal());
        this.codec.encode(var1, var2);
    }

    static Object ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        byte var1;
        if ((var1 = var0.readByte()) >= 0 && var1 < VALUES.length) {
            return VALUES[var1].codec.decode(var0);
        } else {
            throw new IllegalArgumentException("Unknown rule value type " + var1);
        }
    }
}
