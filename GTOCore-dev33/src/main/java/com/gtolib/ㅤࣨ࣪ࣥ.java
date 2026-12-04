package com.gtolib;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;

public record ㅤࣨ࣪ࣥ(ServerLevel level, BlockPos pos, Direction side) {
    public ㅤࣨ࣪ࣥ(ServerLevel level, BlockPos pos, Direction side) {
        this.level = level;
        this.pos = pos;
        this.side = side;
    }

    static long ㅤࣦࣵࣥ(BlockPos var0, Direction var1) {
        return var0.asLong() * 6L + var1.get3DDataValue();
    }

    long ㅤࣦࣵࣥ() {
        return ㅤࣦࣵࣥ(this.pos, this.side);
    }
}
