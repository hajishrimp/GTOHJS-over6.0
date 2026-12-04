package com.gtolib.api.capability;

import com.gtolib.api.wireless.TeamContainerCache;
import com.gtolib.api.wireless.WirelessComputationContainer;
import com.hepdd.gtmthings.api.capability.IBindable;
import javax.annotation.Nullable;

public interface IWirelessComputationContainerHolder extends IBindable {
    TeamContainerCache<WirelessComputationContainer> getWirelessComputationContainerCache();

    @Nullable
    default WirelessComputationContainer getWirelessComputationContainer() {
        return this.getWirelessComputationContainerCache().ㅤࣦࣵࣥ(this.getUUID());
    }
}
