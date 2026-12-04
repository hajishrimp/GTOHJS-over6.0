package com.gtolib.api.ae2;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import java.util.Set;

public enum BlockingType {
    NONE(BlockingType.ㅤࣩࣸࣻ.NEVER, 1024),
    ALL(BlockingType.ㅤࣩࣸࣻ.ANY_CONTENT, 1),
    CONTAIN(BlockingType.ㅤࣩࣸࣻ.PROVIDER_INPUTS, 1),
    NON_CONTAIN(BlockingType.ㅤࣩࣸࣻ.OTHER_PATTERN, 1024),
    PARALLEL(BlockingType.ㅤࣩࣸࣻ.PROVIDER_INPUTS, 1024);

    public final BlockingType.ㅤࣩࣸࣻ rule;
    public final int limit;

    BlockingType(BlockingType.ㅤࣩࣸࣻ var3, int var4) {
        this.rule = var3;
        this.limit = var4;
    }

    public enum ㅤࣩࣸࣻ {
        NEVER {
            @Override
            public boolean ㅤࣦࣵࣥ(PatternTarget var1, IPatternDetails var2, Set<AEKey> var3) {
                return false;
            }
        },
        ANY_CONTENT {
            @Override
            public boolean ㅤࣦࣵࣥ(PatternTarget var1, IPatternDetails var2, Set<AEKey> var3) {
                return var1.ㅤࣦࣵࣥ().containsAny(null);
            }
        },
        PROVIDER_INPUTS {
            @Override
            public boolean ㅤࣦࣵࣥ(PatternTarget var1, IPatternDetails var2, Set<AEKey> var3) {
                return var1.ㅤࣦࣵࣥ().containsAny(var3);
            }
        },
        OTHER_PATTERN {
            @Override
            public boolean ㅤࣦࣵࣥ(PatternTarget var1, IPatternDetails var2, Set<AEKey> var3) {
                return var1.ㅤ࣮࣭ࣺ().ㅤࣦࣵࣥ(var2, var1.ㅤࣦࣵࣥ());
            }
        };

        public abstract boolean ㅤࣦࣵࣥ(PatternTarget var1, IPatternDetails var2, Set<AEKey> var3);
    }
}
