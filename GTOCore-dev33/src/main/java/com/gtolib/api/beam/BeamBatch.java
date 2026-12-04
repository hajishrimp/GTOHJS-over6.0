package com.gtolib.api.beam;

import com.gtolib.ㅤ࣭࣫ࣤ;
import com.gtolib.ㅤࣰࣹࣤ;
import com.gtolib.ㅤࣻࣳࣵ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

public final class BeamBatch {
    public final ObjectArrayList<ㅤࣰࣹࣤ> ㅤࣦࣵࣥ = new ObjectArrayList(2);
    private ㅤࣻࣳࣵ ㅤࣺ࣬ࣾ;

    public int size() {
        return this.ㅤࣦࣵࣥ.size();
    }

    public ㅤࣰࣹࣤ pass(int var1) {
        return (ㅤࣰࣹࣤ)this.ㅤࣦࣵࣥ.get(var1);
    }

    public ㅤࣻࣳࣵ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public void ㅤࣦࣵࣥ(ㅤࣻࣳࣵ var1) {
        this.ㅤࣺ࣬ࣾ = var1;

        for (int var4 = 0; var4 < this.ㅤࣦࣵࣥ.size(); var4++) {
            ㅤ࣭࣫ࣤ var2;
            (var2 = ((ㅤࣰࣹࣤ)this.ㅤࣦࣵࣥ.get(var4)).ㅤࣦࣵࣥ).ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(var2.ㅤࣱࣳࣥ);

            for (int var3 = 0; var3 < var2.ㅤࣹࣳࣷ.size(); var3++) {
                ((ㅤ࣭࣫ࣤ)var2.ㅤࣹࣳࣷ.get(var3)).ㅤࣱࣳࣥ.ㅤࣦࣵࣥ();
            }
        }
    }
}
