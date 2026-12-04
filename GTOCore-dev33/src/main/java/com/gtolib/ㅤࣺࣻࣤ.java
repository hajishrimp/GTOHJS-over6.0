package com.gtolib;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.server.packs.resources.IoSupplier;

public interface ㅤࣺࣻࣤ {
    default IoSupplier<InputStream> ㅤࣦࣵࣥ(String[] var1, Function<String[], Path> var2) {
        return () -> Files.newInputStream((Path)var2.apply(var1));
    }

    void ㅤࣦࣵࣥ(String var1, Path var2, String var3, BiConsumer var4);
}
