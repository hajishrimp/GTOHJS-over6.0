package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import java.util.List;
import net.minecraft.network.chat.Component;

public class ㅤࣱ࣯࣯ extends RuntimeException {
    public ㅤࣱ࣯࣯(Component var1, IPatternDetails var2) {
        this(var1, var2, null, null);
    }

    public ㅤࣱ࣯࣯(Component var1, IPatternDetails var2, List<ㅤࣦࣣࣨ> var3, Throwable var4) {
        super(var1.getString(), var4);
    }
}
