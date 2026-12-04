package com.gtolib.implant;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gtocore.common.data.GTOBlockEntityIndexes;
import com.gtolib.ㅤࣰࣶࣾ;
import com.gtolib.ㅤࣾࣽ࣬;
import com.gtolib.api.scope.GTOScopes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.Signal;
import com.suried.gtoutils.spatial.BlockRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class FaultVision {
    public static final int RADIUS = 24;
    private static final int ㅤࣺ࣬ࣾ = 48;
    private static final ScopeKey<Cell<List<FaultVision.ㅤࣩࣸࣻ>>> ㅤ࣮࣭ࣺ = ScopeKey.of("implant_faults");

    private FaultVision() {
    }

    static void ㅤࣦࣵࣥ() {
        GTOScopes.PLAYER.install("fault_vision", (var0, var1) -> {
            Cell var2 = Cell.of(Collections.emptyList());
            var0.provide(ㅤ࣮࣭ࣺ, var2);
            var0.when(() -> Implants.ㅤࣦࣵࣥ(var1, Implants.FAULT_VISION), var2x -> {
                var2x.repeat(Cadence.every(20), () -> var2.set(ㅤ࣮࣭ࣺ(var1)));
                var2x.onDispose(() -> var2.set(Collections.emptyList()));
            });
            var0.watch(var2::get, var1x -> ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var1, var1xx -> {
                var1xx.writeByte(0);
                var1xx.writeVarInt(var1x.size());

                for (FaultVision.ㅤࣩࣸࣻ var2x : var1x) {
                    var1xx.writeBlockPos(var2x.pos);
                }
            }));
        });
    }

    public static List<FaultVision.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤ࣮࣭ࣺ)) == null ? Collections.emptyList() : (List)var1.peek();
    }

    @Nullable
    static Signal ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        Cell var1;
        return (var1 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤ࣮࣭ࣺ)) == null ? null : var1.changed();
    }

    private static List<FaultVision.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        ArrayList var1 = new ArrayList();
        GTOBlockEntityIndexes.MACHINES.forEach(var0.level(), var0.blockPosition(), BlockRange.sphere(24), null, var1x -> {
            if (var1.size() < 48) {
                MetaMachine var2;
                if ((var2 = var1x.getMetaMachine()) != null && !(var2 instanceof IMultiPart)) {
                    Component var3;
                    if ((var3 = ㅤࣰࣶࣾ.ㅤࣺ࣬ࣾ(var2, GTCapabilityHelper.getControllable(var1x, null))) != null) {
                        var1.add(new FaultVision.ㅤࣩࣸࣻ(var1x.getBlockPos().immutable(), var1x.getBlockState().getBlock().getName(), var3));
                    }
                }
            }
        });
        return var1.isEmpty() ? Collections.emptyList() : var1;
    }

    public record ㅤࣩࣸࣻ(BlockPos pos, Component name, Component reason) {
        public ㅤࣩࣸࣻ(BlockPos pos, Component name, Component reason) {
            this.pos = pos;
            this.name = name;
            this.reason = reason;
        }
    }
}
