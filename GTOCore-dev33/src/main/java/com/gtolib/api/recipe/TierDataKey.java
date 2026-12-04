package com.gtolib.api.recipe;

import com.gto.datasynclib.DataSyncCodec;
import com.gto.datasynclib.datastream.DataComponentKey;

public final class TierDataKey extends DataComponentKey<Integer> {
    public TierDataKey(String var1) {
        super(var1, DataSyncCodec.INT_CODEC);
    }
}
