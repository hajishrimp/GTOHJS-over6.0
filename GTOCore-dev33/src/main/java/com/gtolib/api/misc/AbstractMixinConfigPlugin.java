package com.gtolib.api.misc;

import com.gtolib.ㅤࣱࣴࣥ;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public abstract class AbstractMixinConfigPlugin implements IMixinConfigPlugin {
    protected AbstractMixinConfigPlugin() {
        ㅤࣱࣴࣥ.ㅤࣺ࣬ࣾ++;
    }

    public void onLoad(String var1) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public void acceptTargets(Set<String> var1, Set<String> var2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
    }

    public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
    }
}
