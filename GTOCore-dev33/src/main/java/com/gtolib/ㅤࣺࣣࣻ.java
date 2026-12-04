package com.gtolib;

import appeng.api.stacks.AEKey;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣺࣣࣻ {
    public static final int ㅤࣦࣵࣥ = 4;
    public static final int ㅤࣺ࣬ࣾ = 40;
    public static final int ㅤ࣮࣭ࣺ = 64;
    public static final int ㅤࣦࣨࣻ = 256;
    public static final Codec<ㅤࣺࣣࣻ> ㅤ࣯ࣴ࣪ = RecordCodecBuilder.create(
        var0 -> var0.group(
                UUIDUtil.CODEC.optionalFieldOf("owner").forGetter(var0x -> Optional.ofNullable(var0x.ㅤࣱࣳࣥ)),
                Codec.INT.optionalFieldOf("revision", 0).forGetter(var0x -> var0x.ㅤࣥࣼࣷ),
                Codec.INT.optionalFieldOf("next", 1).forGetter(var0x -> var0x.ㅤࣹࣳࣷ),
                Codec.INT.optionalFieldOf("ou", 0).forGetter(var0x -> var0x.ㅤࣲ࣯ࣣ),
                Codec.INT.optionalFieldOf("ov", 0).forGetter(var0x -> var0x.ㅤࣲࣦࣻ),
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.listOf().optionalFieldOf("cards", List.of()).forGetter(var0x -> var0x.ㅤ࣭ࣤࣳ),
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.listOf().optionalFieldOf("unplaced", List.of()).forGetter(var0x -> var0x.ㅤࣰࣥࣳ)
            )
            .apply(var0, (var0x, var1, var2, var3, var4, var5, var6) -> {
                ㅤࣺࣣࣻ var7;
                (var7 = new ㅤࣺࣣࣻ()).ㅤࣱࣳࣥ = (UUID)var0x.orElse(null);
                var7.ㅤࣥࣼࣷ = var1;
                var7.ㅤࣹࣳࣷ = var2;
                var7.ㅤࣲ࣯ࣣ = var3;
                var7.ㅤࣲࣦࣻ = var4;
                var7.ㅤ࣭ࣤࣳ = new ArrayList<>(var5);
                var7.ㅤࣰࣥࣳ = new ArrayList<>(var6);
                return var7;
            })
    );
    @Nullable
    public UUID ㅤࣱࣳࣥ;
    public int ㅤࣥࣼࣷ;
    public int ㅤࣹࣳࣷ = 1;
    public int ㅤࣲ࣯ࣣ;
    public int ㅤࣲࣦࣻ;
    public List<ㅤࣺࣣࣻ.ㅤࣩࣸࣻ> ㅤ࣭ࣤࣳ = new ArrayList<>();
    public List<ㅤࣺࣣࣻ.ㅤࣩࣸࣻ> ㅤࣰࣥࣳ = new ArrayList<>();

    public int ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣤࣳ.size() + this.ㅤࣰࣥࣳ.size();
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹࣳࣷ++;
    }

    @Nullable
    public ㅤࣺࣣࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
        Iterator var2 = this.ㅤ࣭ࣤࣳ.iterator();

        while (var2.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
            if ((var3 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var2.next()).id() == var1) {
                return var3;
            }
        }

        return null;
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var8 = var5 < 0 ? null : this.ㅤࣺ࣬ࣾ(var5);
        return this.ㅤࣦࣵࣥ(var1, var2, var3, var4, var5, var6, var7, var8 != null && var8.ㅤࣦࣵࣥ());
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
        if (var1 >= 0 && var2 >= 0 && var3 > 0 && var4 > 0 && var1 + var3 <= var6 && var2 + var4 <= var7) {
            Iterator var9 = this.ㅤ࣭ࣤࣳ.iterator();

            while (var9.hasNext()) {
                ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var10;
                if ((var10 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var9.next()).id() != var5 && var10.ㅤࣦࣵࣥ() == var8 && var10.ㅤࣺ࣬ࣾ(var1, var2, var3, var4)) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Nullable
    private ㅤࣺࣣࣻ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var1) {
        ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var2;
        if ((var2 = this.ㅤࣦࣵࣥ(var1)) != null) {
            return var2;
        }

        Iterator var4 = this.ㅤࣰࣥࣳ.iterator();

        while (var4.hasNext()) {
            ㅤࣺࣣࣻ.ㅤࣩࣸࣻ var3;
            if ((var3 = (ㅤࣺࣣࣻ.ㅤࣩࣸࣻ)var4.next()).id() == var1) {
                return var3;
            }
        }

        return null;
    }

    public ㅤࣺࣣࣻ ㅤ࣮࣭ࣺ() {
        ㅤࣺࣣࣻ var1;
        (var1 = new ㅤࣺࣣࣻ()).ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ;
        var1.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ;
        var1.ㅤࣹࣳࣷ = this.ㅤࣹࣳࣷ;
        var1.ㅤࣲ࣯ࣣ = this.ㅤࣲ࣯ࣣ;
        var1.ㅤࣲࣦࣻ = this.ㅤࣲࣦࣻ;
        var1.ㅤ࣭ࣤࣳ = new ArrayList<>(this.ㅤ࣭ࣤࣳ);
        var1.ㅤࣰࣥࣳ = new ArrayList<>(this.ㅤࣰࣥࣳ);
        return var1;
    }

    public record ㅤࣩࣶࣤ(@Nullable ResourceLocation builtin, @Nullable UUID panel, @Nullable UUID share) {
        public static final Codec<ㅤࣺࣣࣻ.ㅤࣩࣶࣤ> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    ResourceLocation.CODEC.optionalFieldOf("builtin").forGetter(var0x -> Optional.ofNullable(var0x.builtin)),
                    UUIDUtil.CODEC.optionalFieldOf("panel").forGetter(var0x -> Optional.ofNullable(var0x.panel)),
                    UUIDUtil.CODEC.optionalFieldOf("share").forGetter(var0x -> Optional.ofNullable(var0x.share))
                )
                .apply(var0, (var0x, var1, var2) -> new ㅤࣺࣣࣻ.ㅤࣩࣶࣤ((ResourceLocation)var0x.orElse(null), (UUID)var1.orElse(null), (UUID)var2.orElse(null)))
        );

        public ㅤࣩࣶࣤ(ResourceLocation builtin, UUID panel, UUID share) {
            this.builtin = builtin;
            this.panel = panel;
            this.share = share;
        }

        public static ㅤࣺࣣࣻ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(ResourceLocation var0) {
            return new ㅤࣺࣣࣻ.ㅤࣩࣶࣤ(var0, null, null);
        }

        public static ㅤࣺࣣࣻ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(UUID var0) {
            return new ㅤࣺࣣࣻ.ㅤࣩࣶࣤ(null, var0, null);
        }

        public ㅤࣺࣣࣻ.ㅤࣩࣶࣤ ㅤࣺ࣬ࣾ(@Nullable UUID var1) {
            return new ㅤࣺࣣࣻ.ㅤࣩࣶࣤ(this.builtin, this.panel, var1);
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.builtin != null;
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return ㅤࣩࣤ࣪.ㅤࣺ࣬ࣾ.equals(this.builtin);
        }
    }

    public record ㅤ࣯ࣩࣥ(@Nullable AEKey key, int window, int fontSize, int hAlign, int vAlign, String text, boolean vertical, String galaxy, int opacity, String pixels, String image, String imageSource, int backgroundOpacity) {
        public static final ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ = new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(null, 0, 16, 1, 1, "", false, "", 0, "", "", "", 80);
        public static final int ㅤࣺ࣬ࣾ = 512;
        public static final char ㅤ࣮࣭ࣺ = '&';
        public static final int ㅤࣦࣨࣻ = 64;
        private static final ChatFormatting[] ㅤ࣫ࣼࣴ = ㅤ࣮ࣽࣨ();
        private static final Codec<AEKey> ㅤࣱࣾࣧ = CompoundTag.CODEC.xmap(AEKey::fromTagGeneric, AEKey::toTagGeneric);
        public static final Codec<ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ> ㅤ࣯ࣴ࣪ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    ㅤࣱࣾࣧ.optionalFieldOf("key").forGetter(var0x -> Optional.ofNullable(var0x.key)),
                    Codec.INT.optionalFieldOf("window", 0).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::window),
                    Codec.INT.optionalFieldOf("font", 16).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::fontSize),
                    Codec.INT.optionalFieldOf("h", 1).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::hAlign),
                    Codec.INT.optionalFieldOf("v", 1).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::vAlign),
                    Codec.STRING.optionalFieldOf("text", "").forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::text),
                    Codec.BOOL.optionalFieldOf("vertical", Boolean.FALSE).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::vertical),
                    Codec.STRING.optionalFieldOf("galaxy", "").forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::galaxy),
                    Codec.INT.optionalFieldOf("opacity", 0).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::opacity),
                    Codec.STRING.optionalFieldOf("pixels", "").forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::pixels),
                    Codec.STRING.optionalFieldOf("image", "").forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::image),
                    Codec.STRING.optionalFieldOf("image_source", "").forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::imageSource),
                    Codec.INT.optionalFieldOf("background_opacity", 80).forGetter(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ::backgroundOpacity)
                )
                .apply(
                    var0,
                    (var0x, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12) -> new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                        (AEKey)var0x.orElse(null), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12
                    )
                )
        );

        public ㅤ࣯ࣩࣥ(AEKey key, int window, int fontSize, int hAlign, int vAlign, String text, boolean vertical, String galaxy, int opacity, String pixels, String image, String imageSource, int backgroundOpacity) {
            this.key = key;
            this.window = window;
            this.fontSize = fontSize;
            this.hAlign = hAlign;
            this.vAlign = vAlign;
            this.text = text;
            this.vertical = vertical;
            this.galaxy = galaxy;
            this.opacity = opacity;
            this.pixels = pixels;
            this.image = image;
            this.imageSource = imageSource;
            this.backgroundOpacity = backgroundOpacity;
        }

        private static ChatFormatting[] ㅤ࣮ࣽࣨ() {
            ChatFormatting[] var0 = new ChatFormatting[128];
            ChatFormatting[] var1;
            int var2 = (var1 = ChatFormatting.values()).length;

            for (int var3 = 0; var3 < var2; var3++) {
                ChatFormatting var4 = var1[var3];
                var0[Character.toLowerCase(var4.getChar())] = var4;
                var0[Character.toUpperCase(var4.getChar())] = var4;
            }

            return var0;
        }

        @Nullable
        public static ChatFormatting ㅤࣦࣵࣥ(char var0) {
            return var0 < ㅤ࣫ࣼࣴ.length ? ㅤ࣫ࣼࣴ[var0] : null;
        }

        public static boolean ㅤࣦࣵࣥ(String var0) {
            int var1 = 0;

            for (int var2 = var0.length() - 1; var1 < var2; var1++) {
                if (var0.charAt(var1) == '&' && ㅤࣦࣵࣥ(var0.charAt(var1 + 1)) != null) {
                    return true;
                }
            }

            return false;
        }

        public static String ㅤࣺ࣬ࣾ(String var0) {
            while (ㅤࣦࣵࣥ(var0)) {
                StringBuilder var1 = new StringBuilder(var0.length());
                int var2 = 0;

                for (int var3 = var0.length(); var2 < var3; var2++) {
                    char var4;
                    if ((var4 = var0.charAt(var2)) == '&' && var2 + 1 < var3 && ㅤࣦࣵࣥ(var0.charAt(var2 + 1)) != null) {
                        var2++;
                    } else {
                        var1.append(var4);
                    }
                }

                var0 = var1.toString();
            }

            return var0;
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ() {
            String var1 = this.text.length() > 256 ? this.text.substring(0, 256) : this.text;
            String var2 = this.galaxy.length() > 64 ? "" : this.galaxy;
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                Math.floorMod(this.window, 3),
                this.fontSize <= 20 ? 16 : (this.fontSize <= 28 ? 24 : 32),
                Math.floorMod(this.hAlign, 3),
                Math.floorMod(this.vAlign, 3),
                var1,
                this.vertical,
                var2,
                Math.clamp(this.opacity, 0, 255),
                ㅤࣲࣣ࣫.ㅤ࣮࣭ࣺ(this.pixels) ? this.pixels : "",
                ㅤࣲ࣮࣫.ㅤࣦࣵࣥ(this.image) ? this.image : "",
                this.imageSource.length() > 512 ? this.imageSource.substring(0, 512) : this.imageSource,
                Math.clamp(this.backgroundOpacity, 0, 100)
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(@Nullable ㅤࣰࣻ࣪ var1) {
            ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var2 = this.ㅤࣦࣵࣥ();
            if (var1 != ㅤࣰࣻ࣪.ㅤࣲࣦࣻ) {
                var2 = var2.ㅤࣦࣵࣥ("", var2.fontSize(), var2.hAlign(), var2.vAlign());
            }

            if (var1 != ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ) {
                var2 = var2.ㅤࣦࣨࣻ("");
            }

            if (var1 != ㅤࣰࣻ࣪.ㅤࣰࣥࣳ) {
                var2 = var2.ㅤࣦࣵࣥ("", "");
            }

            return var2;
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(@Nullable AEKey var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                var1,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(int var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                var1,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(String var1, int var2, int var3, int var4) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                var2,
                var3,
                var4,
                var1,
                this.vertical,
                this.galaxy,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(boolean var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                var1,
                this.galaxy,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤ࣮࣭ࣺ(String var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                var1,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ(int var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                var1,
                this.pixels,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣨࣻ(String var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                this.opacity,
                var1,
                this.image,
                this.imageSource,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(String var1, String var2) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                this.opacity,
                this.pixels,
                var1,
                var2,
                this.backgroundOpacity
            );
        }

        public ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ ㅤ࣮࣭ࣺ(int var1) {
            return new ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ(
                this.key,
                this.window,
                this.fontSize,
                this.hAlign,
                this.vAlign,
                this.text,
                this.vertical,
                this.galaxy,
                this.opacity,
                this.pixels,
                this.image,
                this.imageSource,
                var1
            );
        }

        public int ㅤࣺ࣬ࣾ() {
            return this.backgroundOpacity * 255 / 100;
        }

        public int ㅤ࣮࣭ࣺ() {
            return this.opacity <= 0 ? 255 : Math.min(255, this.opacity);
        }
    }

    public record ㅤࣩࣸࣻ(int id, ResourceLocation kind, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ params) {
        public static final Codec<ㅤࣺࣣࣻ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    Codec.INT.fieldOf("id").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::id),
                    ResourceLocation.CODEC.fieldOf("kind").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::kind),
                    ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ.fieldOf("source").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::source),
                    Codec.STRING.optionalFieldOf("channel", "").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::channel),
                    Codec.INT.fieldOf("x").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::x),
                    Codec.INT.fieldOf("y").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::y),
                    Codec.INT.fieldOf("w").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::w),
                    Codec.INT.fieldOf("h").forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::h),
                    ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤ࣯ࣴ࣪.optionalFieldOf("params", ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ).forGetter(ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::params)
                )
                .apply(var0, ㅤࣺࣣࣻ.ㅤࣩࣸࣻ::new)
        );

        public ㅤࣩࣸࣻ(int id, ResourceLocation kind, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, int x, int y, int w, int h, ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ params) {
            this.id = id;
            this.kind = kind;
            this.source = source;
            this.channel = channel;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.params = params;
        }

        public ㅤࣺࣣࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
            return new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(this.id, this.kind, this.source, this.channel, var1, var2, var3, var4, this.params);
        }

        public ㅤࣺࣣࣻ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var1) {
            return new ㅤࣺࣣࣻ.ㅤࣩࣸࣻ(this.id, this.kind, this.source, this.channel, this.x, this.y, this.w, this.h, var1);
        }

        public boolean ㅤࣦࣵࣥ() {
            return ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.id().equals(this.kind);
        }

        public boolean ㅤࣺ࣬ࣾ() {
            return ㅤࣰࣻ࣪.ㅤࣰࣥࣳ.id().equals(this.kind);
        }

        public boolean ㅤࣺ࣬ࣾ(int var1, int var2, int var3, int var4) {
            return this.x < var1 + var3 && var1 < this.x + this.w && this.y < var2 + var4 && var2 < this.y + this.h;
        }

        public boolean ㅤࣦࣵࣥ(int var1, int var2) {
            return this.x >= 0 && this.y >= 0 && this.w > 0 && this.h > 0 && this.x + this.w <= var1 && this.y + this.h <= var2;
        }
    }
}
