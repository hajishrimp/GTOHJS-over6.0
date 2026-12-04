package com.gtolib.api.ae2.crafting;

import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.crafting.ICraftingSimulationRequester;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import com.gtolib.ㅤ࣯ࣥࣥ;
import com.gtolib.ㅤࣩࣧࣷ;
import com.gtolib.ㅤࣨࣽࣥ;
import com.gtolib.ㅤࣱࣩ࣫;
import com.gtolib.ㅤ࣯࣬ࣾ;
import com.gtolib.ㅤࣱ࣯࣮;
import com.gtolib.ㅤࣰࣲࣴ;
import com.gtolib.ㅤࣳࣽࣳ;
import com.gtolib.ㅤࣵࣼࣤ;
import com.gtolib.ㅤ࣯࣮ࣻ;
import com.gtolib.ㅤࣩ࣭ࣽ;
import com.gtolib.ㅤࣺࣽࣸ;

public final class OptimizedCalculation {
    public static ICraftingPlan ㅤࣦࣵࣥ(IGrid var0, ICraftingSimulationRequester var1, AEKey var2, long var3, CalculationStrategy var5) {
        ㅤࣱ࣯࣮ var6;
        (var6 = new ㅤࣱ࣯࣮())
            .ㅤࣺ࣬ࣾ(new ㅤ࣯ࣥࣥ())
            .ㅤࣦࣵࣥ(new ㅤࣨࣽࣥ())
            .ㅤࣦࣵࣥ(new ㅤࣱࣩ࣫())
            .ㅤࣦࣵࣥ(new ㅤࣳࣽࣳ())
            .ㅤࣦࣵࣥ(new ㅤࣰࣲࣴ())
            .ㅤࣺ࣬ࣾ(new ㅤ࣯࣮ࣻ())
            .ㅤࣺ࣬ࣾ(new ㅤࣩ࣭ࣽ())
            .ㅤࣺ࣬ࣾ(new ㅤࣺࣽࣸ());
        return var6.ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ.ㅤࣦࣵࣥ(var1, var5, var0, new GenericStack(var2, var3), new ㅤࣩࣧࣷ(null), false)).ㅤࣹ࣪ࣵ;
    }

    public static ICraftingPlan executeV2(IGrid var0, KeyCounter var1, ICraftingSimulationRequester var2, AEKey var3, long var4, CalculationStrategy var6) {
        return ㅤࣵࣼࣤ.ㅤࣦࣵࣥ(var0, var1, var2, var3, var4, var6);
    }
}
