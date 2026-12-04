package com.gtolib;

import it.unimi.dsi.fastutil.Pair;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import net.minecraft.server.packs.PackType;

public interface ㅤ࣮ࣩࣵ {
    List<Pair<Path, ㅤࣲࣺࣶ>> gtolib$getRootTreesCache();

    void gtolib$setRootTreesCache(List<Pair<Path, ㅤࣲࣺࣶ>> var1);

    Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> gtolib$getTreeForTypeCache();

    void gtolib$setTreeForTypeCache(Map<PackType, List<Pair<Path, ㅤࣲࣺࣶ>>> var1);
}
