package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.capability.IOpticalComputationProvider;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gtolib.api.capability.IWirelessComputationContainerHolder;
import com.gtolib.api.wireless.TeamContainerCache;
import com.gtolib.api.wireless.WirelessComputationContainer;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class WirelessComputationContainerTrait
    extends NotifiableRecipeHandlerTrait
    implements IOpticalComputationProvider,
    IWirelessComputationContainerHolder {
    private final TeamContainerCache<WirelessComputationContainer> ㅤࣺ࣬ࣾ = new TeamContainerCache<>(WirelessComputationContainer::ㅤࣦࣵࣥ);
    public final boolean ㅤࣦࣵࣥ;

    public WirelessComputationContainerTrait(MetaMachine var1, boolean var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
    }

    public long requestCWU(long var1, boolean var3) {
        WirelessComputationContainer var4;
        if ((var4 = this.getWirelessComputationContainer()) == null) {
            return 0L;
        }

        long var5 = 0L;
        IOpticalComputationProvider[] var10;
        int var7 = (var10 = var4.ㅤࣦࣵࣥ).length;

        for (int var8 = 0; var8 < var7; var8++) {
            IOpticalComputationProvider var9 = var10[var8];
            if ((var5 += var9.requestCWU(var1 - var5, var3)) >= var1) {
                break;
            }
        }

        return var5;
    }

    public IO getHandlerIO() {
        return this.ㅤࣦࣵࣥ ? IO.NONE : IO.IN;
    }

    @Nullable
    public UUID getUUID() {
        return this.machine.getOwnerUUID();
    }

    @Generated
    @Override
    public TeamContainerCache<WirelessComputationContainer> getWirelessComputationContainerCache() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
