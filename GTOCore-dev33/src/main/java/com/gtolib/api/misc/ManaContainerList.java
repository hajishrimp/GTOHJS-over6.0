package com.gtolib.api.misc;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.capability.IManaContainer;
import com.gtolib.api.machine.ManaDistributorMachine;
import java.util.UUID;

public final class ManaContainerList implements IManaContainer {
    public static final ManaContainerList EMPTY = new ManaContainerList();
    private final IManaContainer[] ㅤࣺ࣬ࣾ;
    private final IIWirelessInteractor.NetCache<ManaDistributorMachine> ㅤ࣮࣭ࣺ = new IIWirelessInteractor.NetCache<>();
    private final long ㅤࣦࣨࣻ;
    private final long ㅤ࣯ࣴ࣪;

    public ManaContainerList(IManaContainer... var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        long var2 = 0L;
        IManaContainer[] var4 = var1;
        int var5 = var1.length;

        for (int var6 = 0; var6 < var5; var6++) {
            IManaContainer var7 = var4[var6];
            var2 += var7.getMaxMana();
        }

        this.ㅤࣦࣨࣻ = var2;
        long var10 = 0L;
        IManaContainer[] var11 = var1;
        int var12 = var1.length;

        for (int var8 = 0; var8 < var12; var8++) {
            IManaContainer var9 = var11[var8];
            var10 += var9.getMaxIORate();
        }

        this.ㅤ࣯ࣴ࣪ = var10;
    }

    @Override
    public boolean acceptDistributor() {
        return false;
    }

    @Override
    public MetaMachine getMachine() {
        return null;
    }

    @Override
    public long getMaxMana() {
        return this.ㅤࣦࣨࣻ;
    }

    @Override
    public long getCurrentMana() {
        long var1 = 0L;
        IManaContainer[] var3 = this.ㅤࣺ࣬ࣾ;
        int var4 = this.ㅤࣺ࣬ࣾ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            IManaContainer var6 = var3[var5];
            var1 += var6.getCurrentMana();
        }

        return var1;
    }

    @Override
    public long getMaxIORate() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Override
    public void setCurrentMana(long var1) {
    }

    @Override
    public UUID getOwnerUUID() {
        return null;
    }

    @Override
    public IIWirelessInteractor.NetCache<ManaDistributorMachine> getNetCache() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public long addMana(long var1, int var3, boolean var4) {
        long var5 = 0L;
        IManaContainer[] var7 = this.ㅤࣺ࣬ࣾ;
        int var8 = this.ㅤࣺ࣬ࣾ.length;

        for (int var9 = 0; var9 < var8; var9++) {
            IManaContainer var10 = var7[var9];
            if (var1 <= 0L) {
                return var5;
            }

            long var11 = var10.addMana(var1, var3, var4);
            var5 += var11;
            var1 -= var11;
        }

        return var5;
    }

    @Override
    public long removeMana(long var1, int var3, boolean var4) {
        long var5 = 0L;
        IManaContainer[] var7 = this.ㅤࣺ࣬ࣾ;
        int var8 = this.ㅤࣺ࣬ࣾ.length;

        for (int var9 = 0; var9 < var8; var9++) {
            IManaContainer var10 = var7[var9];
            if (var1 <= 0L) {
                return var5;
            }

            long var11 = var10.removeMana(var1, var3, var4);
            var5 += var11;
            var1 -= var11;
        }

        return var5;
    }

    @Override
    public long addManaUnrestricted(long var1, boolean var3) {
        long var4 = 0L;
        IManaContainer[] var6 = this.ㅤࣺ࣬ࣾ;
        int var7 = this.ㅤࣺ࣬ࣾ.length;

        for (int var8 = 0; var8 < var7; var8++) {
            IManaContainer var9 = var6[var8];
            if (var1 <= 0L) {
                return var4;
            }

            long var10 = var9.addManaUnrestricted(var1, var3);
            var4 += var10;
            var1 -= var10;
        }

        return var4;
    }

    @Override
    public long removeManaUnrestricted(long var1, boolean var3) {
        long var4 = 0L;
        IManaContainer[] var6 = this.ㅤࣺ࣬ࣾ;
        int var7 = this.ㅤࣺ࣬ࣾ.length;

        for (int var8 = 0; var8 < var7; var8++) {
            IManaContainer var9 = var6[var8];
            if (var1 <= 0L) {
                return var4;
            }

            long var10 = var9.removeManaUnrestricted(var1, var3);
            var4 += var10;
            var1 -= var10;
        }

        return var4;
    }
}
