package com.gtolib.api.ae2;

import appeng.api.config.Setting;
import appeng.api.config.Settings;
import com.gtolib.ㅤࣶࣣࣳ;

public final class GTOSettings {
    public static final Setting<BlockingType> BLOCKING_TYPE = Settings.register(
        "blocking_type", BlockingType.NONE, new BlockingType[]{BlockingType.ALL, BlockingType.CONTAIN, BlockingType.NON_CONTAIN, BlockingType.PARALLEL}
    );
    public static final Setting<ㅤࣶࣣࣳ> ㅤࣺ࣬ࣾ = Settings.register(
        "me2in1_shift_transfer_to", ㅤࣶࣣࣳ.INVENTORY_OR_BUFFER, new ㅤࣶࣣࣳ[]{ㅤࣶࣣࣳ.CURRENTLY_VISIBLE_ACCESSOR}
    );
}
