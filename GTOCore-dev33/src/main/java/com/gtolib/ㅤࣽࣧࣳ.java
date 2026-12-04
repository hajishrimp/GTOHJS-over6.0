package com.gtolib;

import appeng.api.stacks.AEKey;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣽࣧࣳ {
    public static final int ㅤࣦࣵࣥ = 72;
    private final ObjectArrayList<ㅤࣩࣷ࣫> ㅤࣺ࣬ࣾ = new ObjectArrayList(72);

    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ.size();
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ.isEmpty();
    }

    public ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(int var1) {
        return (ㅤࣩࣷ࣫)this.ㅤࣺ࣬ࣾ.get(var1);
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣩࣷ࣫ var1) {
        if (var1 == null) {
            return false;
        }

        int var2 = 0;

        for (int var3 = this.ㅤࣺ࣬ࣾ.size(); var2 < var3; var2++) {
            if (((ㅤࣩࣷ࣫)this.ㅤࣺ࣬ࣾ.get(var2)).ㅤࣦࣵࣥ(var1)) {
                if (var2 != 0) {
                    this.ㅤࣺ࣬ࣾ.remove(var2);
                    this.ㅤࣺ࣬ࣾ.add(0, var1);
                }

                return true;
            }
        }

        this.ㅤࣺ࣬ࣾ.add(0, var1);
        if (this.ㅤࣺ࣬ࣾ.size() > 72) {
            this.ㅤࣺ࣬ࣾ.remove(this.ㅤࣺ࣬ࣾ.size() - 1);
        }

        return false;
    }

    public void ㅤ࣮࣭ࣺ() {
        this.ㅤࣺ࣬ࣾ.clear();
    }

    @Nullable
    public ㅤࣩࣷ࣫ ㅤࣺ࣬ࣾ(int var1) {
        return var1 >= 0 && var1 < this.ㅤࣺ࣬ࣾ.size() ? (ㅤࣩࣷ࣫)this.ㅤࣺ࣬ࣾ.remove(var1) : null;
    }

    @Nullable
    public ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(AEKey var1) {
        ObjectListIterator var2 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var2.hasNext()) {
            ㅤࣩࣷ࣫ var3;
            if ((var3 = (ㅤࣩࣷ࣫)var2.next()).ㅤࣺ࣬ࣾ(var1)) {
                return var3;
            }
        }

        return null;
    }

    public ObjectArrayList<ㅤࣩࣷ࣫> ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public void ㅤࣦࣵࣥ(ObjectArrayList<ㅤࣩࣷ࣫> var1) {
        this.ㅤࣺ࣬ࣾ.clear();
        int var2 = 0;

        for (int var3 = var1.size(); var2 < var3 && this.ㅤࣺ࣬ࣾ.size() < 72; var2++) {
            ㅤࣩࣷ࣫ var4;
            if ((var4 = (ㅤࣩࣷ࣫)var1.get(var2)) != null) {
                this.ㅤࣺ࣬ࣾ.add(var4);
            }
        }
    }

    @Override
    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        }

        if (var1 instanceof ㅤࣽࣧࣳ var4) {
            if (this.ㅤࣺ࣬ࣾ.size() != var4.ㅤࣺ࣬ࣾ.size()) {
                return false;
            }

            int var2 = 0;

            for (int var3 = this.ㅤࣺ࣬ࣾ.size(); var2 < var3; var2++) {
                if (!((ㅤࣩࣷ࣫)this.ㅤࣺ࣬ࣾ.get(var2)).ㅤࣦࣵࣥ((ㅤࣩࣷ࣫)var4.ㅤࣺ࣬ࣾ.get(var2))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        int var1 = 1;
        ObjectListIterator var2 = this.ㅤࣺ࣬ࣾ.iterator();

        while (var2.hasNext()) {
            ㅤࣩࣷ࣫ var3 = (ㅤࣩࣷ࣫)var2.next();
            var1 = (var1 * 31 + var3.ㅤࣱࣳࣥ().length) * 31 + (int)var3.ㅤࣹࣳࣷ();
        }

        return var1;
    }
}
