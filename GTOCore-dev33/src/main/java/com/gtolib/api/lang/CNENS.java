package com.gtolib.api.lang;

import java.util.Arrays;

public record CNENS(String[] cns, String[] ens) {
    public CNENS(String[] cns, String[] ens) {
        this.cns = cns;
        this.ens = ens;
    }

    @Override
    public boolean equals(Object var1) {
        CNENS var2;
        return var1 instanceof CNENS ? Arrays.equals((var2 = (CNENS)var1).ens, this.ens) && Arrays.equals(var2.cns, this.cns) : false;
    }

    public int ㅤࣦࣵࣥ() {
        return this.ens.length;
    }
}
