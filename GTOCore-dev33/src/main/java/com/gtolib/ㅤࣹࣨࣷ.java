package com.gtolib;

import com.gtolib.utils.RLUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.server.packs.resources.IoSupplier;

public class ㅤࣹࣨࣷ extends ㅤࣰࣾࣼ {
    byte[] ㅤࣦࣵࣥ;

    @Override
    public IoSupplier<InputStream> ㅤࣦࣵࣥ(String[] var1, Function<String[], Path> var2) {
        return () -> {
            if (this.ㅤࣦࣵࣥ == null) {
                this.ㅤࣦࣵࣥ = Files.readAllBytes((Path)var2.apply(var1));
            }

            return new ByteArrayInputStream(this.ㅤࣦࣵࣥ);
        };
    }

    @Override
    public void ㅤࣦࣵࣥ(String var1, Path var2, String var3, BiConsumer var4) {
        IoSupplier var5 = () -> {
            if (this.ㅤࣦࣵࣥ == null) {
                this.ㅤࣦࣵࣥ = Files.readAllBytes(var2.resolve(var3));
            }

            return new ByteArrayInputStream(this.ㅤࣦࣵࣥ);
        };
        var4.accept(RLUtils.fromNamespaceAndPath(var1, var3), var5);
    }
}
