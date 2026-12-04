package com.gtolib.api.machine.mana.trait;

import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gtolib.api.machine.mana.feature.IWirelessManaContainerHolder;
import com.gtolib.api.wireless.TeamContainerCache;
import com.gtolib.api.wireless.WirelessManaContainer;
import com.hepdd.gtmthings.utils.BigIntegerUtils;
import java.math.BigInteger;
import java.util.UUID;
import javax.annotation.Nullable;
import lombok.Generated;

public final class NotifiableWirelessManaContainer extends NotifiableManaContainer implements IWirelessManaContainerHolder {
    private final TeamContainerCache<WirelessManaContainer> ㅤࣦࣵࣥ = new TeamContainerCache<>(WirelessManaContainer::getOrCreateContainer);

    public NotifiableWirelessManaContainer(MetaMachine var1, IO var2, long var3, long var5) {
        super(var1, var2, var3, var5);
    }

    @Override
    protected void ㅤࣺ࣬ࣾ() {
        MetaMachine var2 = this.machine;
        IControllable var1;
        if (!(this.machine instanceof IControllable) || (var1 = (IControllable)var2).isWorkingEnabled()) {
            WirelessManaContainer var6;
            if ((var6 = this.getWirelessManaContainer()) != null) {
                long var7 = this.getCurrentMana();
                if (this.getHandlerIO() == IO.IN) {
                    long var4;
                    if ((var4 = Math.min(this.getMaxMana() - var7, BigIntegerUtils.getLongValue(var6.getStorage()))) > 0L) {
                        var6.ㅤࣦࣵࣥ(var6.getStorage().subtract(BigInteger.valueOf(var4)));
                        this.setCurrentMana(var7 + var4);
                        this.notifyListeners();
                    }

                    return;
                }

                if (var7 > 0L) {
                    var6.ㅤࣦࣵࣥ(var6.getStorage().add(BigInteger.valueOf(var7)));
                    this.setCurrentMana(0L);
                    this.notifyListeners();
                }
            }
        }
    }

    @Nullable
    public UUID getUUID() {
        return this.getMachine().getOwnerUUID();
    }

    @Override
    public boolean acceptDistributor() {
        return false;
    }

    @Generated
    @Override
    public TeamContainerCache<WirelessManaContainer> getWirelessManaContainerCache() {
        return this.ㅤࣦࣵࣥ;
    }
}
