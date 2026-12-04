package com.gtolib.api.wireless;

import com.gtolib.ㅤ࣮ࣻ࣪;
import com.gtolib.utils.MathUtil;
import com.hepdd.gtmthings.utils.TeamUtil;
import java.math.BigInteger;
import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class WirelessManaContainer {
    private BigInteger ㅤࣦࣵࣥ;
    private final UUID ㅤࣺ࣬ࣾ;

    public static WirelessManaContainer getOrCreateContainer(UUID var0) {
        return ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.computeIfAbsent(TeamUtil.getTeamUUID(var0), WirelessManaContainer::new);
    }

    @Nullable
    public static WirelessManaContainer ㅤࣺ࣬ࣾ(UUID var0) {
        return ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ.get(TeamUtil.getTeamUUID(var0));
    }

    private WirelessManaContainer(UUID var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤࣦࣵࣥ = BigInteger.ZERO;
    }

    public WirelessManaContainer(UUID var1, BigInteger var2) {
        this(var1);
        this.ㅤࣦࣵࣥ = var2;
    }

    public void ㅤࣦࣵࣥ(BigInteger var1) {
        this.ㅤࣦࣵࣥ = var1;
        ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ.setDirty();
    }

    public String ㅤࣦࣵࣥ() {
        return "MANA";
    }

    public BigInteger ㅤࣺ࣬ࣾ(BigInteger var1) {
        if ((var1 = MathUtil.min(this.getStorage(), var1)).compareTo(BigInteger.ZERO) <= 0) {
            return BigInteger.ZERO;
        }

        this.ㅤࣦࣵࣥ(this.getStorage().subtract(var1));
        return var1;
    }

    @Generated
    public BigInteger getStorage() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public UUID ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
