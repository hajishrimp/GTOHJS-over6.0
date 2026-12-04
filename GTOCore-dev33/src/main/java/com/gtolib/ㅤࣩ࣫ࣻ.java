package com.gtolib;

import java.util.Map;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.tags.TagKey;

public interface ㅤࣩ࣫ࣻ<T> {
    Map<TagKey<T>, Named<T>> gtolib$getTags();

    void gtolib$setTags(Map<TagKey<T>, Named<T>> var1);

    Named<T> gtolib$createTag(TagKey<T> var1);
}
