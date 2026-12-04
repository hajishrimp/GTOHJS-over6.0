package com.gtolib;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ㅤࣱࣩ࣫ implements ㅤࣷࣥࣧ {
    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        try {
            ArrayList var2;
            if ((var2 = ㅤࣶࣾ࣫.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ)) != null) {
                Collections.reverse(var2);
                var1.ㅤࣥࣼࣷ = var2;
            }

            if (var2 == null) {
                var1.ㅤࣰࣥࣳ = true;
                var1.ㅤ࣯ࣴ࣪ = true;
                if (var1.ㅤࣦࣨࣻ().isEmpty()) {
                    var1.ㅤࣹࣳࣷ = new ㅤࣹࣽ࣬(var1, Collections.emptyList());
                    return;
                }

                List var6 = Collections.emptyList();

                try {
                    var6 = ㅤ࣯ࣴࣼ.ㅤࣦࣵࣥ(var1.ㅤࣱࣳࣥ);
                } catch (InterruptedException var4) {
                }

                var1.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ.addAll(var6);
            }
        } catch (InterruptedException var5) {
        }
    }
}
