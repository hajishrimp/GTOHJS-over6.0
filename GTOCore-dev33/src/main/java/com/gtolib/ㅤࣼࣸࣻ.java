package com.gtolib;

import com.gtolib.api.scope.GTOScopes;
import com.gtolib.api.wireless.energy.WirelessGrid;
import net.minecraft.world.level.Level;

public final class ㅤࣼࣸࣻ {
    private ㅤࣼࣸࣻ() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.LEVEL.install("wireless_grid", (var0, var1) -> {
            if (var1.dimension() == Level.OVERWORLD) {
                WirelessGrid.ㅤࣦࣵࣥ(var1.getServer(), var1.getDataStorage());
            }
        });
        GTOScopes.SERVER.install("wireless_grid", (var0, var1) -> var0.onDispose(WirelessGrid::ㅤࣦࣵࣥ));
    }
}
