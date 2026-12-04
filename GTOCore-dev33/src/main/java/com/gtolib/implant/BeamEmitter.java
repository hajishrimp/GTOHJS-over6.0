package com.gtolib.implant;

import com.gtolib.ㅤࣦ࣬ࣳ;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class BeamEmitter {
    public static final int RANGE = 32;
    public static final int HIT_PERIOD = 4;
    public static final float DAMAGE = 8.0F;

    private BeamEmitter() {
    }

    static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1, ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ var2) {
        var0.repeat(Cadence.every(4), () -> {
            if (var1.isAlive() && Implants.ㅤࣦࣵࣥ(var1, Implants.BEAM)) {
                Entity var2x;
                if ((var2x = ㅤࣦࣵࣥ(var1, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var1, 32.0, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ))) != null) {
                    if (!Implants.ㅤࣺ࣬ࣾ(var1, Implants.BEAM, Implants.BEAM.active() << 2)) {
                        var2.ㅤࣱࣳࣥ();
                    } else {
                        var2x.invulnerableTime = 0;
                        Vec3 var3 = var2x.getDeltaMovement();
                        var2x.hurt(var1.damageSources().playerAttack(var1), 8.0F);
                        var2x.setDeltaMovement(var3);
                    }
                }
            } else {
                var2.ㅤࣱࣳࣥ();
            }
        });
    }

    static void ㅤࣦࣵࣥ(Player var0, float var1, float var2, List<Entity> var3) {
        Entity var4;
        if ((var4 = ㅤࣦࣵࣥ(var0, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, 32.0, ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ, var1))) != null) {
            var3.add(var4);
        }
    }

    @Nullable
    private static Entity ㅤࣦࣵࣥ(Player var0, @Nullable EntityHitResult var1) {
        if (var1 == null) {
            return null;
        }

        Entity var3;
        if ((var3 = var1.getEntity()) instanceof Player) {
            Player var2 = (Player)var3;
            if (!var0.canHarmPlayer(var2)) {
                return null;
            }
        }

        return var3;
    }
}
