package com.gtolib.api.machine.mana.feature;

import com.gtolib.api.wireless.TeamContainerCache;
import com.gtolib.api.wireless.WirelessManaContainer;
import com.hepdd.gtmthings.api.capability.IBindable;
import javax.annotation.Nullable;

public interface IWirelessManaContainerHolder extends IBindable {
    TeamContainerCache<WirelessManaContainer> getWirelessManaContainerCache();

    @Nullable
    default WirelessManaContainer getWirelessManaContainer() {
        return this.getWirelessManaContainerCache().ㅤࣦࣵࣥ(this.getUUID());
    }
}
