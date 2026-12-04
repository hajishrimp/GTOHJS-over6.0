package com.gtolib;

import com.gtolib.monitor.MonitorPanelType;
import com.gtolib.monitor.MonitorPanelTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣯࣮ࣽ {
    public static final byte ㅤࣦࣵࣥ = 1;
    public static final byte ㅤࣺ࣬ࣾ = 2;
    public static final byte ㅤ࣮࣭ࣺ = -1;
    public static final Codec<ㅤ࣯࣮ࣽ> ㅤࣦࣨࣻ = RecordCodecBuilder.create(
        var0 -> var0.group(
                Codec.BYTE.fieldOf("kind").forGetter(var0x -> var0x.ㅤ࣯ࣴ࣪),
                Codec.BYTE.optionalFieldOf("type", (byte)0).forGetter(var0x -> var0x.ㅤࣱࣳࣥ),
                Codec.BYTE.optionalFieldOf("color", (byte)-1).forGetter(var0x -> var0x.ㅤࣥࣼࣷ),
                Codec.BYTE.optionalFieldOf("spin", (byte)0).forGetter(var0x -> var0x.ㅤࣹࣳࣷ),
                UUIDUtil.CODEC.optionalFieldOf("placer").forGetter(var0x -> Optional.ofNullable(var0x.ㅤࣲ࣯ࣣ)),
                UUIDUtil.CODEC.optionalFieldOf("id").forGetter(var0x -> Optional.ofNullable(var0x.ㅤࣲࣦࣻ)),
                Codec.INT.optionalFieldOf("du", 0).forGetter(var0x -> var0x.ㅤ࣭ࣤࣳ),
                Codec.INT.optionalFieldOf("dv", 0).forGetter(var0x -> var0x.ㅤࣰࣥࣳ),
                Codec.INT.optionalFieldOf("w", 0).forGetter(var0x -> var0x.ㅤ࣭ࣩࣶ),
                Codec.INT.optionalFieldOf("h", 0).forGetter(var0x -> var0x.ㅤࣹࣦ࣪),
                Codec.INT.optionalFieldOf("gen", 0).forGetter(var0x -> var0x.ㅤࣲࣶࣥ),
                Codec.BYTE.optionalFieldOf("rs", (byte)0).forGetter(var0x -> var0x.ㅤࣩࣴࣻ),
                ㅤࣺࣣࣻ.ㅤ࣯ࣴ࣪.optionalFieldOf("screen").forGetter(var0x -> Optional.ofNullable(var0x.ㅤ࣮ࣽࣨ)),
                Codec.STRING.optionalFieldOf("label", "").forGetter(var0x -> var0x.ㅤࣹ࣪ࣵ),
                ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ.listOf().optionalFieldOf("members", List.of()).forGetter(var0x -> var0x.ㅤ࣫ࣼࣴ)
            )
            .apply(var0, (var0x, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14) -> {
                ㅤ࣯࣮ࣽ var15;
                (var15 = new ㅤ࣯࣮ࣽ(var0x, var1, var2, var3, (UUID)var4.orElse(null))).ㅤࣲࣦࣻ = (UUID)var5.orElse(null);
                var15.ㅤ࣭ࣤࣳ = var6;
                var15.ㅤࣰࣥࣳ = var7;
                var15.ㅤ࣭ࣩࣶ = var8;
                var15.ㅤࣹࣦ࣪ = var9;
                var15.ㅤࣲࣶࣥ = var10;
                var15.ㅤࣩࣴࣻ = (byte)Mth.clamp(var11, 0, 15);
                var15.ㅤ࣮ࣽࣨ = (ㅤࣺࣣࣻ)var12.orElse(null);
                var15.ㅤࣹ࣪ࣵ = var13.length() > 32 ? var13.substring(0, 32) : var13;
                var15.ㅤ࣫ࣼࣴ.addAll(var14.size() > 32 ? var14.subList(0, 32) : var14);
                return var15;
            })
    );
    public final byte ㅤ࣯ࣴ࣪;
    public final byte ㅤࣱࣳࣥ;
    public byte ㅤࣥࣼࣷ;
    public byte ㅤࣹࣳࣷ;
    @Nullable
    public UUID ㅤࣲ࣯ࣣ;
    @Nullable
    public UUID ㅤࣲࣦࣻ;
    public int ㅤ࣭ࣤࣳ;
    public int ㅤࣰࣥࣳ;
    public int ㅤ࣭ࣩࣶ;
    public int ㅤࣹࣦ࣪;
    public int ㅤࣲࣶࣥ;
    public byte ㅤࣩࣴࣻ;
    @Nullable
    public ㅤࣺࣣࣻ ㅤ࣮ࣽࣨ;
    public String ㅤࣹ࣪ࣵ = "";
    public final List<ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ> ㅤ࣫ࣼࣴ = new ArrayList<>();

    public ㅤ࣯࣮ࣽ(byte var1, byte var2, byte var3, byte var4, @Nullable UUID var5) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
        this.ㅤࣥࣼࣷ = var3;
        this.ㅤࣹࣳࣷ = var4;
        this.ㅤࣲ࣯ࣣ = var5;
    }

    public static ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(byte var0, byte var1, @Nullable UUID var2) {
        return new ㅤ࣯࣮ࣽ((byte)1, (byte)0, var0, var1, var2);
    }

    public static ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(MonitorPanelType var0, byte var1, @Nullable UUID var2) {
        ㅤ࣯࣮ࣽ var3;
        (var3 = new ㅤ࣯࣮ࣽ((byte)2, var0.index(), var1, (byte)0, var2)).ㅤࣲࣦࣻ = UUID.randomUUID();
        return var3;
    }

    public MonitorPanelType ㅤࣦࣵࣥ() {
        return MonitorPanelTypes.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ);
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣯ࣴ࣪ == 1;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯ࣴ࣪ == 2;
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ() && this.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ();
    }

    public boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣮࣭ࣺ() && this.ㅤࣦࣵࣥ().ㅤࣺ࣬ࣾ();
    }

    @Nullable
    public ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪() && !this.ㅤ࣫ࣼࣴ.isEmpty() ? this.ㅤ࣫ࣼࣴ.get(0) : null;
    }

    public boolean ㅤࣦࣵࣥ(UUID var1) {
        Iterator var2 = this.ㅤ࣫ࣼࣴ.iterator();

        while (var2.hasNext()) {
            if (((ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ)var2.next()).id().equals(var1)) {
                return true;
            }
        }

        return false;
    }

    public boolean ㅤࣥࣼࣷ() {
        return this.ㅤ࣮࣭ࣺ() && this.ㅤࣦࣵࣥ().redstone();
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤࣺ࣬ࣾ() && this.ㅤ࣭ࣩࣶ > 0 && this.ㅤࣹࣦ࣪ > 0;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣹࣳࣷ() && this.ㅤ࣭ࣤࣳ == 0 && this.ㅤࣰࣥࣳ == 0;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ() && this.ㅤ࣮ࣽࣨ != null;
    }

    public void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣭ࣤࣳ = 0;
        this.ㅤࣰࣥࣳ = 0;
        this.ㅤ࣭ࣩࣶ = 0;
        this.ㅤࣹࣦ࣪ = 0;
    }
}
