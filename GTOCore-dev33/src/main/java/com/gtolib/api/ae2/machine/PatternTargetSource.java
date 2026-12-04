package com.gtolib.api.ae2.machine;

import appeng.api.networking.security.IActionSource;
import com.gtolib.api.ae2.PatternTarget;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public interface PatternTargetSource {
    @Nullable
    PatternTarget[] patternTargets(Direction var1, IActionSource var2);
}
