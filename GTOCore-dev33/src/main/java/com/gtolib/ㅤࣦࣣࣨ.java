package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.List;
import net.minecraft.network.chat.Component;

public abstract sealed class ㅤࣦࣣࣨ permits ㅤ࣭࣭ࣵ, ㅤࣲ࣮࣬, ㅤ࣯ࣾࣾ, ㅤࣱࣲ࣭, ㅤ࣮ࣳࣽ {
    public final AEKey ㅤࣺ࣬ࣾ;
    public final ㅤࣣࣷࣥ ㅤ࣮࣭ࣺ;
    public ㅤ࣮ࣻࣽ ㅤࣦࣨࣻ;
    public boolean ㅤ࣯ࣴ࣪;
    public int ㅤࣱࣳࣥ;
    public int ㅤࣥࣼࣷ;
    public long ㅤࣹࣳࣷ = 1L;
    public boolean ㅤࣲ࣯ࣣ;

    protected ㅤࣦࣣࣨ(AEKey var1, ㅤࣣࣷࣥ var2) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
    }

    public abstract List<AEKey> ㅤࣦࣵࣥ();

    public abstract Component ㅤࣺ࣬ࣾ();

    public ㅤ࣮ࣻࣽ ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ;
    }

    public long ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ.ㅤ࣮ࣽࣨ.get();
    }

    public final void ㅤࣦࣵࣥ(AEKey var1, long var2, ㅤࣣࣷࣥ var4, ㅤࣣࣤࣾ var5) {
        var4.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.component_request", new Object[]{this.ㅤࣺ࣬ࣾ.getDisplayName(), var2, this.ㅤࣺ࣬ࣾ()}));
        ㅤ࣮ࣻࣽ var6;
        (var6 = new ㅤ࣮ࣻࣽ(var1, var4, this, var5)).ㅤࣦࣵࣥ(var2);
        var6.ㅤࣦࣵࣥ();
        this.ㅤࣦࣵࣥ(var6);
        this.ㅤࣱࣳࣥ();
        this.ㅤࣥࣼࣷ();
        this.ㅤࣹࣳࣷ();
        var4.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
    }

    public void ㅤࣦࣵࣥ(ㅤ࣮ࣻࣽ var1) {
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = false;
        this.ㅤࣱࣳࣥ = 0;
        this.ㅤࣥࣼࣷ = 0;
    }

    public void ㅤࣱࣳࣥ() {
    }

    public void ㅤࣥࣼࣷ() {
    }

    public void ㅤࣹࣳࣷ() {
        ㅤࣰࣵࣻ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ, this.ㅤࣦࣨࣻ.ㅤࣩࣴࣻ);
        ObjectIterator var1 = this.ㅤࣦࣨࣻ.ㅤࣲࣦࣻ.object2LongEntrySet().iterator();

        while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            this.ㅤ࣮࣭ࣺ.ㅤࣲࣦࣻ.addTo((IPatternDetails)var2.getKey(), var2.getLongValue());
        }
    }

    protected final boolean ㅤࣦࣵࣥ(ㅤࣺࣤࣵ var1) {
        if (this.ㅤ࣮࣭ࣺ.ㅤࣹࣳࣷ.get() == 0L) {
            return false;
        }

        long var4;
        if ((var4 = Math.min(var1.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ.ㅤࣦࣨࣻ.get(this.ㅤࣺ࣬ࣾ), this.ㅤࣦࣨࣻ.finalOutput().amount(), this.ㅤࣹࣳࣷ), this.ㅤࣦࣨࣻ.finalOutput().amount())) > 0L) {
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var4);
            this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ.remove(this.ㅤࣺ࣬ࣾ, var4);
            if (this.ㅤࣦࣨࣻ.finalOutput().amount() <= 0L) {
                this.ㅤࣥࣼࣷ = 1;
                this.ㅤ࣯ࣴ࣪ = true;
                return true;
            }
        }

        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ.ㅤ࣮ࣽࣨ.get() - var4);
        return false;
    }
}
