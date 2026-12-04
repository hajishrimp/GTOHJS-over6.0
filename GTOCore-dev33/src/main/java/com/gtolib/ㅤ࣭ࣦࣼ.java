package com.gtolib;

import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

public interface ㅤ࣭ࣦࣼ {
    Block ㅤࣦࣵࣥ();

    BlockEntityType<ㅤ࣭ࣧ࣫> ㅤࣺ࣬ࣾ();

    Item ㅤ࣮࣭ࣺ();

    Item ㅤࣦࣵࣥ(byte var1);

    int ㅤࣦࣨࣻ();

    boolean ㅤࣦࣵࣥ(@Nullable UUID var1, @Nullable UUID var2);

    boolean ㅤࣦࣵࣥ(Player var1);

    boolean ㅤࣦࣵࣥ(Player var1, Item var2);

    Item ㅤ࣯ࣴ࣪();

    boolean ㅤࣱࣳࣥ();

    static ㅤ࣭ࣦࣼ ㅤࣥࣼࣷ() {
        return ㅤ࣭ࣦࣼ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ;
    }

    static void ㅤࣦࣵࣥ(ㅤ࣭ࣦࣼ var0) {
        ㅤ࣭ࣦࣼ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ = var0;
    }

    final class ㅤࣩࣸࣻ {
        static ㅤ࣭ࣦࣼ ㅤࣦࣵࣥ;

        private ㅤࣩࣸࣻ() {
        }
    }
}
