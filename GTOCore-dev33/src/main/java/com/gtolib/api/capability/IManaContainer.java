package com.gtolib.api.capability;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.machine.ManaDistributorMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public interface IManaContainer extends IIWirelessInteractor<ManaDistributorMachine> {
    @Override
    default Level getLevel() {
        return this.getMachine().getLevel();
    }

    @Override
    default Class<ManaDistributorMachine> getProviderClass() {
        return ManaDistributorMachine.class;
    }

    default boolean firstTestMachine(ManaDistributorMachine var1) {
        if (this.acceptDistributor() && this.testMachine(var1)) {
            BlockPos var2 = this.getMachine().getPos();
            return var1.getLevel() == null ? false : this.testUUID(var1) && var1.ㅤࣦࣵࣥ(var2);
        } else {
            return false;
        }
    }

    default boolean testMachine(ManaDistributorMachine var1) {
        return var1.isFormed() && var1.isWorkingEnabled();
    }

    @Override
    default void removeNetMachineCache() {
        IIWirelessInteractor.NetCache var1;
        ManaDistributorMachine var2;
        if ((var2 = (ManaDistributorMachine)(var1 = this.getNetCache()).ㅤࣦࣵࣥ()) != null) {
            var2.ㅤࣦࣵࣥ();
            var1.ㅤࣺ࣬ࣾ();
        }
    }

    boolean acceptDistributor();

    MetaMachine getMachine();

    long getMaxMana();

    long getCurrentMana();

    void setCurrentMana(long var1);

    long getMaxIORate();

    default long addMana(long var1, int var3, boolean var4) {
        long var5;
        if ((var5 = Math.min(this.getMaxMana() - this.getCurrentMana(), Math.min(var3 * this.getMaxIORate(), var1))) <= 0L) {
            return 0L;
        }

        if (!var4) {
            this.setCurrentMana(this.getCurrentMana() + var5);
        }

        return var5;
    }

    default long removeMana(long var1, int var3, boolean var4) {
        long var5;
        if ((var5 = Math.min(this.getCurrentMana(), Math.min(var3 * this.getMaxIORate(), var1))) <= 0L) {
            return 0L;
        }

        if (!var4) {
            this.setCurrentMana(this.getCurrentMana() - var5);
        }

        return var5;
    }

    default long addManaUnrestricted(long var1, boolean var3) {
        long var4;
        if ((var4 = Math.min(this.getMaxMana() - this.getCurrentMana(), var1)) <= 0L) {
            return 0L;
        }

        if (!var3) {
            this.setCurrentMana(this.getCurrentMana() + var4);
        }

        return var4;
    }

    default long removeManaUnrestricted(long var1, boolean var3) {
        long var4;
        if ((var4 = Math.min(this.getCurrentMana(), var1)) <= 0L) {
            return 0L;
        }

        if (!var3) {
            this.setCurrentMana(this.getCurrentMana() - var4);
        }

        return var4;
    }
}
