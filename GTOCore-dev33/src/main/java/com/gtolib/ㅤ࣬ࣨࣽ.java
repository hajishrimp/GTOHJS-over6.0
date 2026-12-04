package com.gtolib;

import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;

public abstract class ㅤ࣬ࣨࣽ {
    public String ㅤࣥࣼࣷ = "";
    public Class<?> ㅤࣹࣳࣷ;
    public ㅤ࣬ࣨࣽ ㅤࣲ࣯ࣣ;
    public int ㅤࣲࣦࣻ = -1;
    public int ㅤ࣭ࣤࣳ = -1;
    public boolean ㅤࣰࣥࣳ;

    protected ㅤ࣬ࣨࣽ() {
    }

    protected ㅤ࣬ࣨࣽ(String var1) {
        this.ㅤࣥࣼࣷ = var1;
    }

    public final int ㅤࣲࣵࣴ() {
        return this.ㅤࣲࣦࣻ;
    }

    protected final String ㅤࣰࣦࣸ() {
        return this.ㅤࣥࣼࣷ;
    }

    protected final ㅤ࣬ࣨࣽ ㅤࣣࣾࣤ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    protected final int ㅤࣶࣶ࣫() {
        return this.ㅤ࣭ࣤࣳ;
    }

    protected final void ㅤࣦࣵࣥ(Class<?> var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    public void ㅤࣦࣵࣥ() {
    }

    public void ㅤࣦࣵࣥ(ObjectList<String> var1) {
    }

    public void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
    }
}
