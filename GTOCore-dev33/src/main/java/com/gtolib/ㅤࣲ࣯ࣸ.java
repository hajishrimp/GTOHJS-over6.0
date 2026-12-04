package com.gtolib;

import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.io.DataInput;
import java.io.IOException;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagType;
import net.minecraft.nbt.TagTypes;

public final class ㅤࣲ࣯ࣸ {
    private static final String ㅤࣦࣵࣥ = "scheduled_random_ticks_v2";
    private static final String ㅤࣺ࣬ࣾ = "scheduled_random_ticks";
    private static final int ㅤ࣮࣭ࣺ = 16384;

    private ㅤࣲ࣯ࣸ() {
    }

    public static Tag ㅤࣦࣵࣥ(String var0, DataInput var1, int var2, NbtAccounter var3) throws IOException {
        if ("scheduled_random_ticks_v2".equals(var0)) {
            return ㅤࣦࣵࣥ(var1, var2, var3);
        } else if ("scheduled_random_ticks".equals(var0)) {
            var3.accountBytes(37L);
            ListTag.TYPE.skip(var1);
            return new ListTag();
        } else {
            return ListTag.TYPE.load(var1, var2, var3);
        }
    }

    private static ListTag ㅤࣦࣵࣥ(DataInput var0, int var1, NbtAccounter var2) throws IOException {
        var2.accountBytes(37L);
        if (var1 > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }

        byte var3 = var0.readByte();
        int var4 = var0.readInt();
        if (var3 == 0 && var4 > 0) {
            throw new RuntimeException("Missing type on ListTag");
        }

        int var5 = Math.min(var4, 16384);
        var2.accountBytes(4L * var5);
        TagType var6 = TagTypes.getType(var3);
        OpenCacheHashSet var7 = new OpenCacheHashSet(var5);
        ObjectArrayList var8 = new ObjectArrayList(var5);

        for (int var9 = 0; var9 < var5; var9++) {
            Tag var10 = var6.load(var0, var1 + 1, var2);
            if (var7.add(var10)) {
                var8.add(var10);
            }
        }

        if (var4 > var5) {
            var6.skip(var0, var4 - var5);
        }

        return new ListTag(var8, var3);
    }
}
