package com.gtolib;

import com.gtolib.utils.RLUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.server.packs.resources.IoSupplier;

public class ㅤ࣮ࣤࣳ implements ㅤࣺࣻࣤ {
    private final byte[] ㅤࣦࣵࣥ;

    public ㅤ࣮ࣤࣳ(byte[] var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    @Override
    public IoSupplier<InputStream> ㅤࣦࣵࣥ(String[] var1, Function<String[], Path> var2) {
        return () -> new ByteArrayInputStream(this.ㅤࣦࣵࣥ);
    }

    @Override
    public void ㅤࣦࣵࣥ(String var1, Path var2, String var3, BiConsumer var4) {
        var4.accept(RLUtils.fromNamespaceAndPath(var1, var3), this.ㅤࣦࣵࣥ(null, null));
    }
}
