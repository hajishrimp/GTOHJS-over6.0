package com.gtolib;

import com.gtolib.patch.FastJsonOps;
import com.mojang.serialization.JsonOps;
import lombok.Generated;
import org.slf4j.LoggerFactory;

public final class ㅤࣺࣶࣻ {
    public static void ㅤࣦࣵࣥ() {
        try {
            if (!(JsonOps.INSTANCE instanceof FastJsonOps) || !(JsonOps.COMPRESSED instanceof FastJsonOps)) {
                boolean var0 = ㅤࣱࣣ࣬.ㅤࣦࣵࣥ(JsonOps.class, "INSTANCE", FastJsonOps.INSTANCE);
                boolean var1 = ㅤࣱࣣ࣬.ㅤࣦࣵࣥ(JsonOps.class, "COMPRESSED", FastJsonOps.ㅤࣺ࣬ࣾ);
                if (var0 && var1) {
                    LoggerFactory.getLogger("GTO Core").info("JsonOps.INSTANCE / JsonOps.COMPRESSED -> FastJsonOps");
                } else {
                    LoggerFactory.getLogger("GTO Core")
                        .error(
                            "JsonOps -> FastJsonOps \u5931\u8d25\uff08INSTANCE={} COMPRESSED={}\uff09\uff0cJSON \u89e3\u6790\u5c06\u4f7f\u7528\u539f\u7248\u5b9e\u73b0",
                            var0,
                            var1
                        );
                }
            }
        } catch (Throwable var2) {
            LoggerFactory.getLogger("GTO Core")
                .error("JsonOps -> FastJsonOps \u5931\u8d25\uff0cJSON \u89e3\u6790\u5c06\u4f7f\u7528\u539f\u7248\u5b9e\u73b0", var2);
        }
    }

    @Generated
    private ㅤࣺࣶࣻ() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
