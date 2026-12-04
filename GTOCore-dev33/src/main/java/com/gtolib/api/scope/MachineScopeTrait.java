/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.gregtechceu.gtceu.api.machine.MetaMachine
 *  com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController
 *  com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart
 *  com.gregtechceu.gtceu.api.machine.trait.MachineTrait
 *  com.suried.gtoutils.schedule.Cell
 *  com.suried.gtoutils.schedule.Scope
 *  org.jetbrains.annotations.Nullable
 */
package com.gtolib.api.scope;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.machine.trait.MachineTrait;
import com.gtolib.api.scope.TeamSignal;
import com.gtolib.\u3164\u08e7\u08ee\u08fa;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.Scope;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;

public final class MachineScopeTrait<M extends MetaMachine>
extends MachineTrait {
    private static final AtomicIntegerFieldUpdater<MachineScopeTrait> \u3164\u08f5\u08e5\u08e6 = AtomicIntegerFieldUpdater.newUpdater(MachineScopeTrait.class, "\u3164\u08f3\u08e5\u08f1");
    private static final BiConsumer<Scope, MachineScopeTrait<?>> \u3164\u08ec\u08fe\u08fa = (scope, machineScopeTrait) -> machineScopeTrait.\u3164\u08f5\u08e5\u08e6((Scope)scope);
    private final \u3164\u08f8\u08e9\u08fb<M> \u3164\u08ee\u08ed\u08fa;
    private final \u3164\u08e7\u08ee\u08fa \u3164\u08e6\u08e8\u08fb = new \u3164\u08e7\u08ee\u08fa();
    @Nullable
    private volatile Cell<Integer> \u3164\u08f4\u08ea\u08ef;
    private volatile int \u3164\u08f3\u08e5\u08f1;
    private int \u3164\u08e5\u08fc\u08f7;

    public MachineScopeTrait(M m, \u3164\u08f8\u08e9\u08fb<M> \u3164\u08f8\u08e9\u08fb2) {
        super(m);
        this.\u3164\u08ee\u08ed\u08fa = Objects.requireNonNull(\u3164\u08f8\u08e9\u08fb2, "body");
    }

    public static void changed(MetaMachine object) {
        object = object.getTraits();
        int n = object.size();
        for (int i = 0; i < n; ++i) {
            Object object2 = object.get(i);
            if (!(object2 instanceof MachineScopeTrait)) continue;
            object2 = (MachineScopeTrait)((Object)object2);
            ((MachineScopeTrait)((Object)object2)).\u3164\u08f2\u08fb\u08e6();
        }
    }

    public void onMachineLoad() {
        this.\u3164\u08e6\u08e8\u08fb.\u3164\u08f5\u08e5\u08e6(this.machine.getLevel(), (Object)this.machine.holder, this, \u3164\u08ec\u08fe\u08fa);
    }

    public void onMachineUnLoad() {
        this.\u3164\u08e6\u08e8\u08fb.\u3164\u08f5\u08e5\u08e6();
    }

    private void \u3164\u08f5\u08e5\u08e6(Scope scope) {
        this.\u3164\u08ee\u08ed\u08fa.mount(scope, this);
    }

    public M \u3164\u08f5\u08e5\u08e6() {
        return (M)this.machine;
    }

    public boolean \u3164\u08ec\u08fe\u08fa() {
        return this.\u3164\u08e6\u08e8\u08fb.\u3164\u08ec\u08fe\u08fa();
    }

    public <T> T get(Function<? super M, ? extends T> function) {
        this.\u3164\u08f3\u08f7\u08f9();
        return function.apply(this.\u3164\u08f5\u08e5\u08e6());
    }

    @Nullable
    public UUID owner() {
        this.\u3164\u08f3\u08f7\u08f9();
        return this.machine.getOwnerUUID();
    }

    @Nullable
    public UUID \u3164\u08e6\u08e8\u08fb() {
        return TeamSignal.teamOf(this.owner());
    }

    public boolean \u3164\u08f4\u08ea\u08ef() {
        this.\u3164\u08f3\u08f7\u08f9();
        MetaMachine metaMachine = this.machine;
        if (metaMachine instanceof IMultiController) {
            metaMachine = (IMultiController)metaMachine;
            return metaMachine.isFormed();
        }
        return this.\u3164\u08e5\u08fc\u08f7() != null;
    }

    @Nullable
    public IMultiController \u3164\u08f3\u08e5\u08f1() {
        this.\u3164\u08f3\u08f7\u08f9();
        return this.\u3164\u08e5\u08fc\u08f7();
    }

    @Nullable
    private IMultiController \u3164\u08e5\u08fc\u08f7() {
        Object object = this.machine;
        if (!(object instanceof IMultiPart)) {
            return null;
        }
        object = (IMultiPart)object;
        object = object.getControllers();
        Set set = object;
        synchronized (object) {
            object = object.iterator();
            while (object.hasNext()) {
                IMultiController iMultiController = (IMultiController)object.next();
                if (iMultiController == null || iMultiController.self().isRemoved()) continue;
                // ** MonitorExit[var2_3] (shouldn't be in output)
                return iMultiController;
            }
            // ** MonitorExit[var2_3] (shouldn't be in output)
            return null;
        }
    }

    private void \u3164\u08f3\u08f7\u08f9() {
        Cell<Integer> cell = this.\u3164\u08f4\u08ea\u08ef;
        if (cell == null) {
            cell = this.\u3164\u08ef\u08e3\u08f2();
        }
        cell.get();
        this.\u3164\u08e5\u08fc\u08f7 = this.\u3164\u08f3\u08e5\u08f1;
    }

    private synchronized Cell<Integer> \u3164\u08ef\u08e3\u08f2() {
        Cell cell = this.\u3164\u08f4\u08ea\u08ef;
        if (cell == null) {
            this.\u3164\u08f4\u08ea\u08ef = cell = Cell.of((Object)this.\u3164\u08f3\u08e5\u08f1);
        }
        return cell;
    }

    private void \u3164\u08f2\u08fb\u08e6() {
        int n = \u3164\u08f5\u08e5\u08e6.incrementAndGet(this);
        Cell<Integer> cell = this.\u3164\u08f4\u08ea\u08ef;
        if (cell != null) {
            cell.post((Object)n);
        }
    }

    public String toString() {
        return String.valueOf(this.machine.getDefinition().getId()) + " @ " + this.machine.getPos().toShortString();
    }

    @FunctionalInterface
    public static interface \u3164\u08f8\u08e9\u08fb<M extends MetaMachine> {
        public void mount(Scope var1, MachineScopeTrait<M> var2);
    }
}

