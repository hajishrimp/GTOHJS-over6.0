package com.gtolib.api.wireless;

import com.gregtechceu.gtceu.api.capability.IOpticalComputationProvider;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.hepdd.gtmthings.utils.TeamUtil;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Map;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class WirelessComputationContainer {
    private static final Map<UUID, WirelessComputationContainer> ㅤࣺ࣬ࣾ = new O2OOpenCacheHashMap();
    private final UUID ㅤ࣮࣭ࣺ;
    private final ReferenceOpenHashSet<IOpticalComputationProvider> ㅤࣦࣨࣻ = new ReferenceOpenHashSet();
    public IOpticalComputationProvider[] ㅤࣦࣵࣥ = new IOpticalComputationProvider[0];

    public static WirelessComputationContainer ㅤࣦࣵࣥ(UUID var0) {
        return ㅤࣺ࣬ࣾ.computeIfAbsent(TeamUtil.getTeamUUID(var0), WirelessComputationContainer::new);
    }

    @Nullable
    public static WirelessComputationContainer ㅤࣺ࣬ࣾ(UUID var0) {
        return ㅤࣺ࣬ࣾ.get(TeamUtil.getTeamUUID(var0));
    }

    private WirelessComputationContainer(UUID var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    public void addProvider(IOpticalComputationProvider var1) {
        this.ㅤࣦࣨࣻ.add(var1);
        this.ㅤࣦࣵࣥ = (IOpticalComputationProvider[])this.ㅤࣦࣨࣻ.toArray(new IOpticalComputationProvider[0]);
    }

    public void removeProvider(IOpticalComputationProvider var1) {
        this.ㅤࣦࣨࣻ.remove(var1);
        this.ㅤࣦࣵࣥ = (IOpticalComputationProvider[])this.ㅤࣦࣨࣻ.toArray(new IOpticalComputationProvider[0]);
    }

    public static void ㅤࣦࣵࣥ() {
        ㅤࣺ࣬ࣾ.clear();
    }

    @Generated
    public UUID ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public ReferenceOpenHashSet<IOpticalComputationProvider> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public IOpticalComputationProvider[] ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ;
    }
}
