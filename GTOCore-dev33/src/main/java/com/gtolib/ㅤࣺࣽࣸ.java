package com.gtolib;

import com.gtocore.config.GTOConfig;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.time.Duration;
import java.time.Instant;

public class ㅤࣺࣽࣸ implements ㅤࣷࣥࣧ {
    private static final String ㅤࣦࣵࣥ = "[g..t.o ae\u8ba1\u7b97]";
    private static final String ㅤࣺ࣬ࣾ = "[ae\u8ba1\u7b97\u8fc7\u957f]";

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        if (GTOConfig.INSTANCE.devMode.aeLog && var1.ㅤࣲ࣯ࣣ != null) {
            Instant var2 = Instant.now();
            Duration var6;
            ㅤࣦࣵࣥ(
                var6 = Duration.between(var1.ㅤࣲ࣯ࣣ, var2),
                "G.T..O \u4f18\u5316ae\u7b97\u6cd5, \u8bf7\u6c42\u8005 {} , \u8ba1\u7b97\u65f6\u95f4: {} \u03bcs , \u5b57\u8282\u6570: {} bytes",
                var1.ㅤࣦࣵࣥ.getActionSource(),
                var6.toNanos() / 1000L,
                var1.ㅤࣲࣦࣻ
            );
            ㅤࣦࣵࣥ(var6, "\u6a21\u62df : {}", var1.ㅤࣰࣥࣳ);
            ㅤࣦࣵࣥ(var6, "\u76ee\u6807 : {}", var1.ㅤ࣭ࣤࣳ);
            long var3 = 0L;
            ObjectIterator var5 = var1.ㅤ࣮ࣽࣨ.object2LongEntrySet().fastIterator();

            while (var5.hasNext()) {
                var3 += ((Entry)var5.next()).getLongValue();
            }

            ㅤࣦࣵࣥ(var6, "\u6b65\u6570 : {}", var3);
        }
    }

    private static void ㅤࣦࣵࣥ(Duration var0, String var1, Object... var2) {
        if (var0.toMillis() <= 50L) {
            if (GTOConfig.INSTANCE.devMode.aeLog) {
                String var3 = "[g..t.o ae\u8ba1\u7b97]" + var1;
                GTOCore.LOGGER.info(var3, var2);
                return;
            }
        } else {
            String var4 = "[ae\u8ba1\u7b97\u8fc7\u957f]" + var1;
            GTOCore.LOGGER.error(var4, var2);
        }
    }
}
