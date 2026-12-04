package com.gtolib;

import com.gtolib.utils.RLUtils;
import java.nio.file.Path;
import java.util.function.BiConsumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.packs.resources.IoSupplier;

public class ㅤࣰࣾࣼ implements ㅤࣰࣩࣺ {
    public static final ㅤࣰࣾࣼ ㅤࣺ࣬ࣾ = new ㅤࣰࣾࣼ();

    protected ㅤࣰࣾࣼ() {
    }

    @Override
    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, boolean var2) {
        var1.writeByte(0);
    }

    @Override
    public void ㅤࣦࣵࣥ(String var1, Path var2, String var3, BiConsumer var4) {
        var4.accept(RLUtils.fromNamespaceAndPath(var1, var3), IoSupplier.create(var2.resolve(var3)));
    }
}
