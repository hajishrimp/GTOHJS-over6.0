package com.gtolib.implant;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.MEStorage;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public final class AutoRestock {
    public static final int PERIOD = 40;
    private static final int ㅤࣺ࣬ࣾ = 36;

    private AutoRestock() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER
            .install(
                "auto_restock",
                (var0, var1) -> var0.when(() -> Implants.ㅤࣦࣵࣥ(var1, Implants.RESTOCK), var1x -> var1x.repeat(Cadence.every(40), () -> ㅤࣦࣵࣥ(var1)))
            );
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        if (var0.isAlive() && !var0.isSpectator()) {
            Inventory var1 = var0.getInventory();
            IGrid var2 = null;
            IActionSource var3 = null;

            for (int var4 = 0; var4 < 36; var4++) {
                ItemStack var5;
                int var6 = (var5 = var1.getItem(var4)).getMaxStackSize() - var5.getCount();
                if (!var5.isEmpty() && var6 > 0) {
                    if (var2 == null) {
                        if ((var2 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0)) == null) {
                            return;
                        }

                        var3 = IActionSource.ofPlayer(var0);
                    }

                    AEItemKey var7;
                    MEStorage var8;
                    long var9;
                    if ((var7 = AEItemKey.of(var5)) != null
                        && (var9 = (var8 = var2.getStorageService().getInventory()).extract(var7, var6, Actionable.SIMULATE, var3)) > 0L) {
                        if (!Implants.ㅤࣺ࣬ࣾ(var0, Implants.RESTOCK, var9 * Implants.RESTOCK.use())) {
                            return;
                        }

                        long var11;
                        if ((var11 = var8.extract(var7, var9, Actionable.MODULATE, var3)) > 0L) {
                            var5.grow((int)var11);
                        }
                    }
                }
            }
        }
    }
}
