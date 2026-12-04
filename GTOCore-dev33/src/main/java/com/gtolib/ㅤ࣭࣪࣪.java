package com.gtolib;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.DecoderException;
import net.minecraft.network.FriendlyByteBuf;

public final class ㅤ࣭࣪࣪ {
    public static final int ㅤࣦࣵࣥ = 67;

    private ㅤ࣭࣪࣪() {
    }

    public static <T> StreamCodec<FriendlyByteBuf, T> ㅤࣦࣵࣥ(StreamCodec<FriendlyByteBuf, T> var0) {
        return ㅤࣦࣵࣥ(var0, 67);
    }

    public static <T> StreamCodec<FriendlyByteBuf, T> ㅤࣦࣵࣥ(StreamCodec<FriendlyByteBuf, T> var0, int var1) {
        var1 &= 255;
        return StreamCodec.of((var2x, var3) -> {
            ByteBuf var4 = ByteBufAllocator.DEFAULT.buffer();

            try {
                var0.encode(new FriendlyByteBuf(var4), var3);
                int var9 = var4.readerIndex();
                var3 = var4.readableBytes();
                int var5 = var9;

                for (int var6 = var9 + var3; var5 < var6; var5++) {
                    var4.setByte(var5, var4.getByte(var5) ^ var1);
                }

                var2x.writeVarInt(var3);
                var2x.writeBytes(var4, var9, var3);
            } finally {
                var4.release();
            }
        }, var2x -> {
            int var3;
            if ((var3 = var2x.readVarInt()) >= 0 && var3 <= var2x.readableBytes()) {
                ByteBuf var4 = ByteBufAllocator.DEFAULT.buffer(var3, var3);

                try {
                    var2x.readBytes(var4, var3);

                    for (int var7 = 0; var7 < var3; var7++) {
                        var4.setByte(var7, var4.getByte(var7) ^ var1);
                    }

                    return var0.decode(new FriendlyByteBuf(var4));
                } finally {
                    var4.release();
                }
            } else {
                throw new DecoderException("Scrambled payload declares " + var3 + " bytes but " + var2x.readableBytes() + " are left");
            }
        });
    }
}
