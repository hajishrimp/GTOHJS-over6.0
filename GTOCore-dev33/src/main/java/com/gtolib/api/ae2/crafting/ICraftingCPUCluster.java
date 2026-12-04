package com.gtolib.api.ae2.crafting;

import appeng.me.cluster.implementations.CraftingCPUCluster;
import appeng.me.helpers.MachineSource;
import com.gtolib.api.machine.impl.part.CraftingInterfacePartMachine;

public interface ICraftingCPUCluster {
    void ㅤࣦࣵࣥ(CraftingInterfacePartMachine var1);

    static ICraftingCPUCluster ㅤࣦࣵࣥ(CraftingCPUCluster var0) {
        return (ICraftingCPUCluster)var0;
    }

    static CraftingCPUCluster ㅤࣦࣵࣥ(CraftingInterfacePartMachine var0, MachineSource var1, long var2, int var4) {
        CraftingCPUCluster var5;
        ㅤࣦࣵࣥ(var5 = new CraftingCPUCluster(var0.getPos(), var0.getPos())).ㅤࣦࣵࣥ(var0);
        var5.setMachineSrc(var1);
        var5.setStorage(var2);
        var5.setAccelerator(var4);
        return var5;
    }
}
