package com.gtolib.api.client;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.gtolib.GTOCore;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraftforge.client.model.generators.CustomLoaderBuilder;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

public class YLayeredModelBuilder<T extends ModelBuilder<T>> extends CustomLoaderBuilder<T> {
    private final List<YLayeredModelBuilder.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = new ArrayList<>();

    public static <T extends ModelBuilder<T>> YLayeredModelBuilder<T> begin(T var0, ExistingFileHelper var1) {
        return new YLayeredModelBuilder<>((T)var0, var1);
    }

    protected YLayeredModelBuilder(T var1, ExistingFileHelper var2) {
        super(GTOCore.id("y_layered"), var1, var2);
    }

    public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
        return this.ㅤࣦࣵࣥ(var1, ㅤ࣮࣭ࣺ(var1));
    }

    public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1) {
        return this.ㅤࣦࣵࣥ(var1.toString());
    }

    public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, ResourceLocation var2) {
        return this.ㅤࣦࣵࣥ(var1, var2.toString());
    }

    public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1, ResourceLocation var2) {
        return this.ㅤࣦࣵࣥ(var1.toString(), var2.toString());
    }

    public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, String var2) {
        this.ㅤࣺ࣬ࣾ(var1, "source");
        this.ㅤࣺ࣬ࣾ(var2, "texture");
        YLayeredModelBuilder.ㅤ࣯ࣩࣥ var3 = new YLayeredModelBuilder.ㅤ࣯ࣩࣥ(var1, var2);
        this.ㅤࣦࣵࣥ.add(var3);
        return new YLayeredModelBuilder.ㅤࣩࣸࣻ(var3);
    }

    public JsonObject toJson(JsonObject var1) {
        var1 = super.toJson(var1);
        Preconditions.checkState(!this.ㅤࣦࣵࣥ.isEmpty(), "gtocore:y_layered requires at least one layer");
        JsonArray var2 = new JsonArray();

        for (YLayeredModelBuilder.ㅤ࣯ࣩࣥ var4 : this.ㅤࣦࣵࣥ) {
            JsonObject var5;
            (var5 = new JsonObject()).addProperty("source", var4.ㅤࣦࣵࣥ);
            var5.addProperty("texture", var4.ㅤࣺ࣬ࣾ);
            if (var4.ㅤ࣮࣭ࣺ != null) {
                var5.addProperty("tint_index", var4.ㅤ࣮࣭ࣺ);
            }

            if (var4.ㅤࣦࣨࣻ != 1) {
                var5.addProperty("columns", var4.ㅤࣦࣨࣻ);
            }

            if (var4.ㅤ࣯ࣴ࣪ != 1) {
                var5.addProperty("rows", var4.ㅤ࣯ࣴ࣪);
            }

            if (!var4.ㅤࣱࣳࣥ) {
                var5.addProperty("wrap", Boolean.FALSE);
            }

            if (!var4.ㅤࣥࣼࣷ) {
                var5.addProperty("replace", Boolean.FALSE);
            }

            if (var4.ㅤࣹࣳࣷ != null) {
                var5.addProperty("depth_offset", var4.ㅤࣹࣳࣷ);
            }

            var2.add(var5);
        }

        JsonObject var7;
        (var7 = new JsonObject()).add("layers", var2);
        var1.add("y_layered", var7);
        return var1;
    }

    void ㅤࣺ࣬ࣾ(String var1, String var2) {
        Preconditions.checkNotNull(var1, "%s must not be null", var2);
        Preconditions.checkArgument(!var1.isBlank(), "%s must not be blank", var2);
        if (!ㅤࣺ࣬ࣾ(var1)) {
            ResourceLocation var3;
            Preconditions.checkArgument((var3 = ResourceLocation.tryParse(var1)) != null, "Invalid %s texture reference: %s", var2, var1);
            Preconditions.checkArgument(
                this.existingFileHelper.exists(var3, PackType.CLIENT_RESOURCES, ".png", "textures"),
                "Texture %s does not exist in any known resource pack",
                var3
            );
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(String var0) {
        return var0.startsWith("#") || !var0.contains(":") && !var0.contains("/");
    }

    private static String ㅤ࣮࣭ࣺ(String var0) {
        return !var0.startsWith("#") && !var0.contains(":") && !var0.contains("/") ? "#" + var0 : var0;
    }

    static final class ㅤ࣯ࣩࣥ {
        String ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        Integer ㅤ࣮࣭ࣺ;
        int ㅤࣦࣨࣻ = 1;
        int ㅤ࣯ࣴ࣪ = 1;
        boolean ㅤࣱࣳࣥ = true;
        boolean ㅤࣥࣼࣷ = true;
        Float ㅤࣹࣳࣷ;

        ㅤ࣯ࣩࣥ(String var1, String var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
        }
    }

    public final class ㅤࣩࣸࣻ {
        private final YLayeredModelBuilder.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ;

        ㅤࣩࣸࣻ(YLayeredModelBuilder.ㅤ࣯ࣩࣥ var2) {
            this.ㅤࣺ࣬ࣾ = var2;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
            YLayeredModelBuilder.this.ㅤࣺ࣬ࣾ(var1, "source");
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ResourceLocation var1) {
            return this.ㅤࣦࣵࣥ(var1.toString());
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1) {
            YLayeredModelBuilder.this.ㅤࣺ࣬ࣾ(var1, "texture");
            this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(ResourceLocation var1) {
            return this.ㅤࣺ࣬ࣾ(var1.toString());
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ = null;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var1) {
            Preconditions.checkArgument(var1 > 0, "columns must be at least 1");
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(int var1) {
            Preconditions.checkArgument(var1 > 0, "rows must be at least 1");
            this.ㅤࣺ࣬ࣾ.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1, int var2) {
            return this.ㅤࣺ࣬ࣾ(var1).ㅤ࣮࣭ࣺ(var2);
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(boolean var1) {
            this.ㅤࣺ࣬ࣾ.ㅤࣱࣳࣥ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(boolean var1) {
            this.ㅤࣺ࣬ࣾ.ㅤࣥࣼࣷ = var1;
            return this;
        }

        public YLayeredModelBuilder<T>.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(float var1) {
            this.ㅤࣺ࣬ࣾ.ㅤࣹࣳࣷ = var1;
            return this;
        }

        public YLayeredModelBuilder<T> ㅤࣺ࣬ࣾ() {
            return YLayeredModelBuilder.this;
        }
    }
}
