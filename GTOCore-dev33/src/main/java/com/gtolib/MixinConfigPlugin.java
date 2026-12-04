package com.gtolib;

import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.misc.AbstractMixinConfigPlugin;
import com.gtolib.utils.MathUtil;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@DataGeneratorScanned
public final class MixinConfigPlugin extends AbstractMixinConfigPlugin {
    static final Logger LOGGER = LoggerFactory.getLogger("GTO Core");
    public static String hash = null;

    @Override
    public void onLoad(String var1) {
        try {
            ClassLoader var5 = this.getClass().getClassLoader();

            try {
                ㅤࣥࣥࣵ.ㅤࣦࣵࣥ(var5.loadClass("gto.native0.plugins.GTOProvider"), "init_gtolib", ClassLoader.class).ㅤࣦࣵࣥ(var5);
            } catch (Throwable var3) {
                LOGGER.warn("GTO Seal Runtime \u672a\u52a0\u8f7d\uff0c\u4f7f\u7528\u5f00\u53d1\u56de\u9000\u521d\u59cb\u5316: {}", var3.toString());
                MathUtil.applyDevMaskFallback();
            }

            ㅤ࣮ࣤ࣪.ㅤࣺ࣬ࣾ();

            try {
                ㅤࣺࣶࣻ.ㅤࣦࣵࣥ();
            } catch (Throwable var2) {
                LOGGER.error("GTO patch \u521d\u59cb\u5316\u5931\u8d25", var2);
            }
        } catch (Throwable var4) {
            throw new RuntimeException(var4);
        }
    }

    @Override
    public List<String> getMixins() {
        try {
            ㅤ࣮ࣤ࣪.ㅤࣦࣵࣥ();
            return null;
        } catch (Throwable var2) {
            throw new RuntimeException(var2);
        }
    }

    public boolean shouldApplyMixin(String var1, String var2) {
        return true;
    }
}
