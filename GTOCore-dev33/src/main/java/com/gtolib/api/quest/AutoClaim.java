package com.gtolib.api.quest;

public final class AutoClaim {
    public static final AutoClaim ㅤࣦࣵࣥ = new AutoClaim("default", false, false, true);
    public static final AutoClaim ㅤࣺ࣬ࣾ = new AutoClaim("disabled", false, false, true);
    public static final AutoClaim ENABLED = new AutoClaim("enabled", true, true, true);
    public static final AutoClaim NO_TOAST = new AutoClaim("no_toast", true, false, true);
    public static final AutoClaim INVISIBLE = new AutoClaim("invisible", true, false, false);
    private final String ㅤࣱࣳࣥ;
    private final boolean ㅤࣥࣼࣷ;
    private final boolean ㅤࣹࣳࣷ;
    private final boolean ㅤࣲ࣯ࣣ;

    private AutoClaim(String var1, boolean var2, boolean var3, boolean var4) {
        this.ㅤࣱࣳࣥ = var1;
        this.ㅤࣥࣼࣷ = var2;
        this.ㅤࣹࣳࣷ = var3;
        this.ㅤࣲ࣯ࣣ = var4;
    }

    public String ㅤࣦࣵࣥ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣥࣼࣷ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣹࣳࣷ;
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Override
    public String toString() {
        return this.ㅤࣱࣳࣥ;
    }
}
