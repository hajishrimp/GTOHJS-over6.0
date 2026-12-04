package com.gtolib.monitor;

import com.gtolib.ㅤࣺࣣࣻ;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

public final class HudBoard {
    public static final int ㅤࣦࣵࣥ = 32;
    public static final int ㅤࣺ࣬ࣾ = 20;
    public static final float ㅤ࣮࣭ࣺ = 0.5F;
    public static final int ㅤࣦࣨࣻ = 24;
    public static final int ㅤ࣯ࣴ࣪ = 8192;
    public static final int ㅤࣱࣳࣥ = 9;
    public static final Codec<HudBoard> ㅤࣥࣼࣷ = RecordCodecBuilder.create(
        var0 -> var0.group(
                Codec.INT.optionalFieldOf("revision", 0).forGetter(var0x -> var0x.ㅤࣹࣳࣷ),
                Codec.INT.optionalFieldOf("next", 1).forGetter(var0x -> var0x.ㅤࣲ࣯ࣣ),
                HudBoard.Entry.ㅤࣦࣵࣥ.listOf().optionalFieldOf("cards", List.of()).forGetter(var0x -> var0x.ㅤࣲࣦࣻ),
                Codec.STRING.listOf().optionalFieldOf("seeded", List.of()).forGetter(var0x -> var0x.ㅤ࣭ࣤࣳ)
            )
            .apply(var0, (var0x, var1, var2, var3) -> {
                HudBoard var4;
                (var4 = new HudBoard()).ㅤࣹࣳࣷ = var0x;
                var4.ㅤࣲ࣯ࣣ = var1;
                var4.ㅤࣲࣦࣻ.addAll(var2);
                var4.ㅤ࣭ࣤࣳ.addAll(var3);
                return var4;
            })
    );
    public int ㅤࣹࣳࣷ;
    public int ㅤࣲ࣯ࣣ = 1;
    public final List<HudBoard.Entry> ㅤࣲࣦࣻ = new ArrayList<>();
    public final List<String> ㅤ࣭ࣤࣳ = new ArrayList<>();

    public static int ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3, int var4, int var5) {
        var0 += var2 / 2;
        var1 += var3 / 2;
        var0 = var0 * 3 < var4 ? 0 : (var0 * 3 < var4 << 1 ? 1 : 2);
        return (var1 * 3 < var5 ? 0 : (var1 * 3 < var5 << 1 ? 1 : 2)) * 3 + var0;
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1, int var2, int var3) {
        var0 %= 3;
        return var1 - var0 * var3 / 2 + var0 * var2 / 2;
    }

    public static int ㅤࣺ࣬ࣾ(int var0, int var1, int var2, int var3) {
        var0 /= 3;
        return var1 - var0 * var3 / 2 + var0 * var2 / 2;
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤࣲ࣯ࣣ++;
    }

    @Nullable
    public HudBoard.Entry ㅤࣦࣵࣥ(int var1) {
        Iterator var2 = this.ㅤࣲࣦࣻ.iterator();

        while (var2.hasNext()) {
            HudBoard.Entry var3;
            if ((var3 = (HudBoard.Entry)var2.next()).card().id() == var1) {
                return var3;
            }
        }

        return null;
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1, String var2) {
        Iterator var3 = this.ㅤࣲࣦࣻ.iterator();

        while (var3.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var4;
            if ((var4 = ((HudBoard.Entry)var3.next()).card()).source().equals(var1) && var4.channel().equals(var2)) {
                return true;
            }
        }

        return false;
    }

    public int ㅤࣺ࣬ࣾ(int var1) {
        for (int var2 = 0; var2 < this.ㅤࣲࣦࣻ.size(); var2++) {
            if (this.ㅤࣲࣦࣻ.get(var2).card().id() == var1) {
                return var2;
            }
        }

        return -1;
    }

    public void ㅤࣦࣵࣥ(HudBoard var1) {
        this.ㅤࣹࣳࣷ = var1.ㅤࣹࣳࣷ;
        this.ㅤࣲ࣯ࣣ = var1.ㅤࣲ࣯ࣣ;
        this.ㅤࣲࣦࣻ.clear();
        this.ㅤࣲࣦࣻ.addAll(var1.ㅤࣲࣦࣻ);
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤ࣭ࣤࣳ.addAll(var1.ㅤ࣭ࣤࣳ);
    }

    public CompoundTag ㅤࣺ࣬ࣾ() {
        CompoundTag var1 = new CompoundTag();
        ㅤࣥࣼࣷ.encodeStart(NbtOps.INSTANCE, this).result().ifPresent(var1x -> var1.put("board", var1x));
        return var1;
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        this.ㅤࣲࣦࣻ.clear();
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤࣹࣳࣷ = 0;
        this.ㅤࣲ࣯ࣣ = 1;
        if (var1.contains("board", 10)) {
            ㅤࣥࣼࣷ.parse(NbtOps.INSTANCE, var1.get("board")).result().ifPresent(this::ㅤࣦࣵࣥ);
        }
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        var1.writeNbt(this.ㅤࣺ࣬ࣾ());
    }

    public static HudBoard ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        HudBoard var1 = new HudBoard();
        CompoundTag var2;
        if ((var2 = var0.readNbt()) != null) {
            var1.ㅤࣦࣵࣥ(var2);
        }

        if (var1.ㅤࣲࣦࣻ.size() > 32) {
            var1.ㅤࣲࣦࣻ.subList(32, var1.ㅤࣲࣦࣻ.size()).clear();
        }

        return var1;
    }

    public record Entry(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, int anchor, boolean interactionOnly) {
        public static final Codec<HudBoard.Entry> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    ㅤࣺࣣࣻ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.fieldOf("card").forGetter(HudBoard.Entry::card),
                    Codec.INT.optionalFieldOf("anchor", 0).forGetter(HudBoard.Entry::anchor),
                    Codec.BOOL.optionalFieldOf("interactionOnly", Boolean.FALSE).forGetter(HudBoard.Entry::interactionOnly)
                )
                .apply(var0, HudBoard.Entry::new)
        );

        public Entry(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1, int var2) {
            this(var1, var2, false);
        }

        public Entry(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ card, int anchor, boolean interactionOnly) {
            this.card = card;
            this.anchor = anchor;
            this.interactionOnly = interactionOnly;
        }

        public int ㅤࣦࣵࣥ() {
            return this.card.w() * 20;
        }

        public int ㅤࣺ࣬ࣾ() {
            return this.card.h() * 20;
        }

        public int ㅤࣦࣵࣥ(int var1) {
            int var2;
            return Mth.clamp((var2 = this.anchor % 3) * var1 / 2 + this.card.x() - var2 * this.ㅤࣦࣵࣥ() / 2, 0, Math.max(0, var1 - this.ㅤࣦࣵࣥ()));
        }

        public int ㅤࣺ࣬ࣾ(int var1) {
            int var2;
            return Mth.clamp((var2 = this.anchor / 3) * var1 / 2 + this.card.y() - var2 * this.ㅤࣺ࣬ࣾ() / 2, 0, Math.max(0, var1 - this.ㅤࣺ࣬ࣾ()));
        }

        public HudBoard.Entry ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var1) {
            return new HudBoard.Entry(var1, this.anchor, this.interactionOnly);
        }
    }
}
