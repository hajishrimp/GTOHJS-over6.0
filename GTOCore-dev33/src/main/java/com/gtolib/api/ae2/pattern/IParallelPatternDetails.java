package com.gtolib.api.ae2.pattern;

import appeng.api.crafting.IPatternDetails;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.AESmithingTablePattern;
import appeng.crafting.pattern.AEStonecuttingPattern;
import com.gtolib.ㅤࣰ࣭࣯;
import com.gtolib.ㅤ࣯ࣺࣷ;
import com.gtolib.ㅤࣰࣹࣳ;
import com.gtolib.ㅤࣽࣳࣸ;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public interface IParallelPatternDetails extends IDetails {
    IParallelPatternDetails ㅤࣦࣵࣥ(long var1, Level var3);

    IParallelPatternDetails getCopy();

    void parallel(long var1);

    long getParallel();

    @Nullable
    static IParallelPatternDetails of(@Nullable IPatternDetails var0, @Nullable Level var1, long var2) {
        if (var0 instanceof AEProcessingPattern var7) {
            return new ㅤ࣯ࣺࣷ(var7.getDefinition(), var2);
        } else if (var0 instanceof AECraftingPattern var6) {
            return new ㅤࣽࣳࣸ(var6.getDefinition(), var1, var2);
        } else if (var0 instanceof AEStonecuttingPattern var5) {
            return new ㅤࣰ࣭࣯(var5.getDefinition(), var1, var2);
        } else {
            return var0 instanceof AESmithingTablePattern var4 ? new ㅤࣰࣹࣳ(var4.getDefinition(), var1, var2) : null;
        }
    }
}
