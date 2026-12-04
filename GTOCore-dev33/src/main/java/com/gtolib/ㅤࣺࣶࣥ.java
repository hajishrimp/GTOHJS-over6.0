package com.gtolib;

public final class ㅤࣺࣶࣥ {
    public static final ㅤࣺࣶࣥ ㅤࣦࣵࣥ = new ㅤࣺࣶࣥ("all_completed", false, false);
    public static final ㅤࣺࣶࣥ ㅤࣺ࣬ࣾ = new ㅤࣺࣶࣥ("one_completed", true, false);
    public static final ㅤࣺࣶࣥ ㅤ࣮࣭ࣺ = new ㅤࣺࣶࣥ("all_started", false, true);
    public static final ㅤࣺࣶࣥ ㅤࣦࣨࣻ = new ㅤࣺࣶࣥ("one_started", true, true);
    private final String ㅤ࣯ࣴ࣪;
    private final boolean ㅤࣱࣳࣥ;
    private final boolean ㅤࣥࣼࣷ;

    private ㅤࣺࣶࣥ(String var1, boolean var2, boolean var3) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
        this.ㅤࣥࣼࣷ = var3;
    }

    public String ㅤࣦࣵࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Override
    public String toString() {
        return this.ㅤ࣯ࣴ࣪;
    }
}
