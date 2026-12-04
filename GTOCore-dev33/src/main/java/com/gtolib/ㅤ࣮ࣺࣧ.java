package com.gtolib;

import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeSlot;
import com.suried.gtoutils.schedule.TickScheduler;
import java.util.function.BiConsumer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣮ࣺࣧ {
    private final ScopeSlot ㅤࣦࣵࣥ = new ScopeSlot();
    private volatile int ㅤࣺ࣬ࣾ;

    public <H> void ㅤࣦࣵࣥ(@Nullable Level var1, @Nullable Object var2, H var3, BiConsumer<Scope, ? super H> var4) {
        if (var1 instanceof ServerLevel var6) {
            int var5 = this.ㅤࣺ࣬ࣾ + 1;
            this.ㅤࣺ࣬ࣾ = var5;
            TickScheduler var7;
            (var7 = Schedulers.of(var6)).schedule(0, var2, () -> {
                if (this.ㅤࣺ࣬ࣾ == var5) {
                    this.ㅤࣦࣵࣥ.open(var3, var7, var3, var4);
                    if (this.ㅤࣺ࣬ࣾ != var5) {
                        this.ㅤࣦࣵࣥ.close();
                    }
                }
            });
        }
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ++;
        this.ㅤࣦࣵࣥ.close();
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.isOpen();
    }
}
