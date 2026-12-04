package com.gtolib.api.player;

import com.gtocore.common.item.misc.OrganType;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class OrganScope {
    @RegisterLanguage(cn = "\u5355\u4ef6\u6548\u679c", en = "Organ Effect")
    public static final String ㅤࣦࣵࣥ = "gtocore.organ.section.piece";
    @RegisterLanguage(cn = "\u5957\u88c5\u6548\u679c", en = "Set Effects")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.organ.section.set";
    @RegisterLanguage(cn = "\u5355\u4ef6\u88ab\u52a8", en = "Passive")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.organ.state.piece";
    @RegisterLanguage(cn = "\u9700\u8981 %s \u7ea7", en = "Needs tier %s")
    public static final String ㅤࣦࣨࣻ = "gtocore.organ.state.need_tier";
    @RegisterLanguage(cn = "\u53cc\u817f\u88ab\u52a8", en = "Both legs")
    public static final String ㅤ࣯ࣴ࣪ = "gtocore.organ.state.legs";
    @RegisterLanguage(cn = "\u9700\u8981\u53cc\u817f\u540c\u7ea7", en = "Needs both legs")
    public static final String ㅤࣱࣳࣥ = "gtocore.organ.state.need_legs";
    @RegisterLanguage(cn = "\u5168\u5957\u88ab\u52a8", en = "Set passive")
    public static final String ㅤࣥࣼࣷ = "gtocore.organ.state.set";
    @RegisterLanguage(cn = "\u9700\u8981\u6574\u5957%s", en = "Needs a full %s set")
    public static final String ㅤࣹࣳࣷ = "gtocore.organ.state.need_set";
    @RegisterLanguage(
        cn = "\u6574\u5957\u6307\u4e5d\u79cd\u8eab\u4f53\u5668\u5b98\u90fd\u5df2\u88c5\u4e0a\uff0c\u4e14\u90fd\u4e0d\u4f4e\u4e8e\u8be5\u7b49\u7ea7",
        en = "A full set means all nine body organs are installed at this tier or higher"
    )
    public static final String ㅤࣲ࣯ࣣ = "gtocore.organ.detail.set";
    static final ObjectArrayList<OrganScope> ㅤࣩࣴࣻ;
    private static final ObjectList<OrganScope> ㅤ࣮ࣽࣨ = ObjectLists.unmodifiable(ㅤࣩࣴࣻ = new ObjectArrayList());
    public static final OrganScope ㅤࣲࣦࣻ = ㅤࣺ࣬ࣾ(OrganType.RIGHT_ARM);
    public static final OrganScope ㅤ࣭ࣤࣳ = ㅤࣺ࣬ࣾ(OrganType.LIVER);
    public static final OrganScope ㅤࣰࣥࣳ = ㅤࣺ࣬ࣾ(OrganType.LUNG);
    public static final OrganScope ㅤ࣭ࣩࣶ = ㅤࣺ࣬ࣾ(OrganType.SPINE);
    public static final OrganScope ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ(OrganType.LEFT_LEG, OrganType.RIGHT_LEG)
        .ㅤࣦࣵࣥ("gtocore.organ.section.piece")
        .ㅤ࣮࣭ࣺ("gtocore.organ.state.legs")
        .ㅤࣦࣵࣥ((var0, var1) -> Component.translatable("gtocore.organ.state.need_legs"))
        .ㅤࣺ࣬ࣾ();
    public static final OrganScope ㅤࣲࣶࣥ = ㅤࣦࣵࣥ(OrganType.BODY)
        .ㅤࣦࣵࣥ("gtocore.organ.section.set")
        .ㅤࣺ࣬ࣾ("gtocore.organ.detail.set")
        .ㅤ࣮࣭ࣺ("gtocore.organ.state.set")
        .ㅤࣦࣵࣥ((var0, var1) -> Component.translatable("gtocore.organ.state.need_set", new Object[]{Component.translatable(var1.getTranslationKey())}))
        .ㅤࣺ࣬ࣾ();
    private final int ㅤࣹ࣪ࣵ;
    private final OrganType[] ㅤ࣫ࣼࣴ;
    private final String ㅤࣱࣾࣧ;
    @Nullable
    private final String ㅤࣰࣶࣷ;
    private final boolean ㅤࣩ࣭ࣨ;
    private final String ㅤ࣬ࣾࣨ;
    private final OrganScope.ㅤ࣯ࣩࣥ ㅤࣲ࣮ࣤ;

    OrganScope(OrganScope.ㅤࣩࣸࣻ var1) {
        this.ㅤࣹ࣪ࣵ = ㅤࣩࣴࣻ.size();
        this.ㅤ࣫ࣼࣴ = var1.ㅤࣦࣵࣥ;
        this.ㅤࣱࣾࣧ = Objects.requireNonNull(var1.ㅤࣺ࣬ࣾ, "section");
        this.ㅤࣰࣶࣷ = var1.ㅤ࣮࣭ࣺ;
        this.ㅤࣩ࣭ࣨ = var1.ㅤࣦࣨࣻ;
        this.ㅤ࣬ࣾࣨ = Objects.requireNonNull(var1.ㅤ࣯ࣴ࣪, "active");
        this.ㅤࣲ࣮ࣤ = Objects.requireNonNull(var1.ㅤࣱࣳࣥ, "inactive");
    }

    private static OrganScope ㅤࣺ࣬ࣾ(OrganType var0) {
        return ㅤࣦࣵࣥ(new OrganType[]{var0})
            .ㅤࣦࣵࣥ("gtocore.organ.section.piece")
            .ㅤࣦࣵࣥ()
            .ㅤ࣮࣭ࣺ("gtocore.organ.state.piece")
            .ㅤࣦࣵࣥ((var0x, var1) -> Component.translatable("gtocore.organ.state.need_tier", new Object[]{var0x.ㅤࣦࣨࣻ()}))
            .ㅤࣺ࣬ࣾ();
    }

    public static OrganScope.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganType... var0) {
        return new OrganScope.ㅤࣩࣸࣻ(var0);
    }

    public static ObjectList<OrganScope> ㅤࣦࣵࣥ() {
        return ㅤ࣮ࣽࣨ;
    }

    public boolean ㅤࣦࣵࣥ(OrganType var1) {
        OrganType[] var2 = this.ㅤ࣫ࣼࣴ;
        int var3 = this.ㅤ࣫ࣼࣴ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            OrganType var5;
            if ((var5 = var2[var4]) == var1) {
                return true;
            }
        }

        return false;
    }

    @Nullable
    OrganTier ㅤࣦࣵࣥ(OrganTier[] var1) {
        OrganTier var2 = null;
        OrganType[] var3 = this.ㅤ࣫ࣼࣴ;
        int var4 = this.ㅤ࣫ࣼࣴ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            OrganType var6 = var3[var5];
            OrganTier var7;
            if ((var7 = var1[var6.ordinal()]) == null) {
                return null;
            }

            if (var2 == null || !var7.atLeast(var2)) {
                var2 = var7;
            }
        }

        return var2;
    }

    public boolean ㅤࣦࣵࣥ(OrganTier var1, OrganTier var2) {
        return this.ㅤࣩ࣭ࣨ || var1.atLeast(var2);
    }

    public Component ㅤࣦࣵࣥ(OrganTier var1, OrganTier var2, @Nullable OrganInventory var3) {
        return (this.ㅤࣩ࣭ࣨ ? var1.atLeast(var2) : var3 != null && OrganTier.ㅤࣦࣵࣥ(var3.ㅤࣦࣵࣥ(this), var1))
            ? Component.translatable(this.ㅤ࣬ࣾࣨ).withStyle(ChatFormatting.GREEN)
            : this.ㅤࣲ࣮ࣤ.create(var2, var1).withStyle(ChatFormatting.YELLOW);
    }

    @Generated
    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    @Generated
    public OrganType[] ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    @Generated
    public String getSection() {
        return this.ㅤࣱࣾࣧ;
    }

    @Nullable
    @Generated
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣰࣶࣷ;
    }

    @FunctionalInterface
    public interface ㅤ࣯ࣩࣥ {
        MutableComponent create(OrganTier var1, OrganTier var2);
    }

    public static final class ㅤࣩࣸࣻ {
        final OrganType[] ㅤࣦࣵࣥ;
        String ㅤࣺ࣬ࣾ;
        String ㅤ࣮࣭ࣺ;
        boolean ㅤࣦࣨࣻ;
        String ㅤ࣯ࣴ࣪;
        OrganScope.ㅤ࣯ࣩࣥ ㅤࣱࣳࣥ;

        ㅤࣩࣸࣻ(OrganType[] var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public OrganScope.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1) {
            this.ㅤࣺ࣬ࣾ = var1;
            return this;
        }

        public OrganScope.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1) {
            this.ㅤ࣮࣭ࣺ = var1;
            return this;
        }

        public OrganScope.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣦࣨࣻ = true;
            return this;
        }

        public OrganScope.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(String var1) {
            this.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        public OrganScope.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(OrganScope.ㅤ࣯ࣩࣥ var1) {
            this.ㅤࣱࣳࣥ = var1;
            return this;
        }

        public OrganScope ㅤࣺ࣬ࣾ() {
            if (this.ㅤࣦࣵࣥ.length == 0) {
                throw new IllegalStateException("Organ scope needs at least one part");
            }

            OrganScope var1 = new OrganScope(this);
            OrganScope.ㅤࣩࣴࣻ.add(var1);
            return var1;
        }
    }
}
