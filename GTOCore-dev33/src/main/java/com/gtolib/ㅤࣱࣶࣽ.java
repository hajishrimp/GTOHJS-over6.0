package com.gtolib;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣱࣶࣽ {
    private static ㅤࣱࣶࣽ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new ㅤࣱࣶࣽ.ㅤࣩࣸࣻ() {
        @Override
        public void ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var1) {
        }

        @Override
        public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣧ࣫ var1) {
        }

        @Override
        public ModelData ㅤ࣮࣭ࣺ(ㅤ࣭ࣧ࣫ var1) {
            return ModelData.EMPTY;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        }
    };

    private ㅤࣱࣶࣽ() {
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣶࣽ.ㅤࣩࣸࣻ var0) {
        ㅤࣦࣵࣥ = var0;
    }

    static void ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var0) {
        ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0);
    }

    static void ㅤࣺ࣬ࣾ(ㅤ࣭ࣧ࣫ var0) {
        ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var0);
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0);
    }

    @Nullable
    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(BlockPos var0, Direction var1, int var2) {
        return ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0, var1, var2);
    }

    public static void ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var0, int var1, boolean var2) {
        ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0, var1, var2);
    }

    public static void ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var0);
    }

    public static void ㅤ࣮࣭ࣺ(FriendlyByteBuf var0) {
        ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ(var0);
    }

    public static void ㅤࣦࣨࣻ(FriendlyByteBuf var0) {
        ㅤࣦࣵࣥ.ㅤࣦࣨࣻ(var0);
    }

    public static void ㅤ࣯ࣴ࣪(FriendlyByteBuf var0) {
        ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪(var0);
    }

    static ModelData ㅤ࣮࣭ࣺ(ㅤ࣭ࣧ࣫ var0) {
        return ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ(var0);
    }

    public interface ㅤࣩࣸࣻ {
        void ㅤࣦࣵࣥ(ㅤ࣭ࣧ࣫ var1);

        void ㅤࣺ࣬ࣾ(ㅤ࣭ࣧ࣫ var1);

        ModelData ㅤ࣮࣭ࣺ(ㅤ࣭ࣧ࣫ var1);

        void ㅤࣦࣵࣥ(FriendlyByteBuf var1);

        default void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        }

        default void ㅤ࣮࣭ࣺ(FriendlyByteBuf var1) {
        }

        default void ㅤࣦࣨࣻ(FriendlyByteBuf var1) {
        }

        default void ㅤ࣯ࣴ࣪(FriendlyByteBuf var1) {
        }

        @Nullable
        default ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(BlockPos var1, Direction var2, int var3) {
            return null;
        }

        default void ㅤࣦࣵࣥ(@Nullable ㅤ࣬ࣷࣾ var1, int var2, boolean var3) {
        }
    }
}
