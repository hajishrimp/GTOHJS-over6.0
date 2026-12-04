package com.gtolib.api.quest;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.ㅤࣱࣺࣹ;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.ChatFormatting;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class QuestRef implements ㅤࣱࣺࣹ {
    private final QuestRef.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
    @Nullable
    private final ItemLike ㅤࣺ࣬ࣾ;
    @Nullable
    private final TagPrefix ㅤ࣮࣭ࣺ;
    @Nullable
    private final Material ㅤࣦࣨࣻ;
    @Nullable
    private final Fluid ㅤ࣯ࣴ࣪;
    @Nullable
    private final TagKey<?> ㅤࣱࣳࣥ;
    private Item ㅤࣥࣼࣷ = Items.AIR;
    private ItemStack ㅤࣹࣳࣷ = ItemStack.EMPTY;
    private Fluid ㅤࣲ࣯ࣣ = Fluids.EMPTY;

    private QuestRef(
        QuestRef.ㅤࣩࣸࣻ var1, @Nullable ItemLike var2, @Nullable TagPrefix var3, @Nullable Material var4, @Nullable Fluid var5, @Nullable TagKey<?> var6
    ) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣦࣨࣻ = var4;
        this.ㅤ࣯ࣴ࣪ = var5;
        this.ㅤࣱࣳࣥ = var6;
    }

    static QuestRef ㅤࣦࣵࣥ(ItemLike var0) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.ITEM, var0, null, null, null, null);
    }

    static QuestRef ㅤࣦࣵࣥ(TagPrefix var0, Material var1) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.ITEM, null, var0, var1, null, null);
    }

    static QuestRef ㅤࣦࣵࣥ(TagKey<Item> var0) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.ITEM_TAG, null, null, null, null, var0);
    }

    static QuestRef ㅤࣦࣵࣥ(Fluid var0) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.FLUID, null, null, null, var0, null);
    }

    static QuestRef ㅤࣦࣵࣥ(Material var0) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.FLUID, null, null, var0, null, null);
    }

    static QuestRef ㅤࣺ࣬ࣾ(TagKey<Fluid> var0) {
        return new QuestRef(QuestRef.ㅤࣩࣸࣻ.FLUID_TAG, null, null, null, null, var0);
    }

    @Internal
    void ㅤࣦࣵࣥ(String var1, ObjectList<String> var2) {
        switch (this.ㅤࣦࣵࣥ) {
            case ITEM:
                if (this.ㅤࣺ࣬ࣾ != null) {
                    this.ㅤࣥࣼࣷ = this.ㅤࣺ࣬ࣾ.asItem();
                } else if (this.ㅤ࣮࣭ࣺ != null && this.ㅤࣦࣨࣻ != null) {
                    this.ㅤࣥࣼࣷ = ChemicalHelper.getItem(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
                }

                if (this.ㅤࣥࣼࣷ != null && this.ㅤࣥࣼࣷ != Items.AIR) {
                    this.ㅤࣹࣳࣷ = new ItemStack(this.ㅤࣥࣼࣷ);
                    return;
                }

                var2.add(var1 + "\uff1aitem(...) \u5f15\u7528\u7684\u7269\u54c1\u4e0d\u5b58\u5728");
                this.ㅤࣥࣼࣷ = Items.AIR;
                return;
            case FLUID:
                if (this.ㅤ࣯ࣴ࣪ != null) {
                    this.ㅤࣲ࣯ࣣ = this.ㅤ࣯ࣴ࣪;
                } else if (this.ㅤࣦࣨࣻ != null && this.ㅤࣦࣨࣻ.hasProperty(PropertyKey.FLUID)) {
                    this.ㅤࣲ࣯ࣣ = this.ㅤࣦࣨࣻ.getFluid();
                }

                if (this.ㅤࣲ࣯ࣣ != null && this.ㅤࣲ࣯ࣣ != Fluids.EMPTY) {
                    break;
                }

                var2.add(
                    var1
                        + "\uff1afluid(...) \u5f15\u7528\u7684\u6d41\u4f53\u4e0d\u5b58\u5728"
                        + (this.ㅤࣦࣨࣻ != null ? "\uff08\u6750\u6599 " + this.ㅤࣦࣨࣻ.getName() + " \u6ca1\u6709\u6d41\u4f53\u5f62\u6001\uff09" : "")
                );
                this.ㅤࣲ࣯ࣣ = Fluids.EMPTY;
                return;
            default:
                if (this.ㅤࣱࣳࣥ == null) {
                    var2.add(var1 + "\uff1a" + this.ㅤࣦࣵࣥ.factory + " \u7684\u6807\u7b7e\u4e3a\u7a7a");
                }
        }
    }

    public QuestRef.ㅤࣩࣸࣻ kind() {
        return this.ㅤࣦࣵࣥ;
    }

    public Item ㅤ࣮࣭ࣺ() {
        return this.ㅤࣥࣼࣷ;
    }

    public ItemStack ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣳࣷ;
    }

    public Fluid ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Nullable
    public TagKey<Item> ㅤࣱࣳࣥ() {
        return (TagKey<Item>)(this.ㅤࣦࣵࣥ == QuestRef.ㅤࣩࣸࣻ.ITEM_TAG ? this.ㅤࣱࣳࣥ : null);
    }

    @Nullable
    public TagKey<Fluid> ㅤࣥࣼࣷ() {
        return (TagKey<Fluid>)(this.ㅤࣦࣵࣥ == QuestRef.ㅤࣩࣸࣻ.FLUID_TAG ? this.ㅤࣱࣳࣥ : null);
    }

    @Nullable
    public ResourceLocation ㅤࣹࣳࣷ() {
        return this.ㅤࣱࣳࣥ == null ? null : this.ㅤࣱࣳࣥ.location();
    }

    @Override
    public Style ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ.style;
    }

    public MutableComponent ㅤࣲ࣯ࣣ() {
        switch (this.ㅤࣦࣵࣥ) {
            case ITEM:
                return this.ㅤࣹࣳࣷ.getHoverName().copy();
            case FLUID:
                return this.ㅤࣲ࣯ࣣ.getFluidType().getDescription().copy();
            default:
                return this.ㅤࣰࣥࣳ();
        }
    }

    private MutableComponent ㅤࣰࣥࣳ() {
        if (this.ㅤࣱࣳࣥ == null) {
            return Component.empty();
        }

        Language var1 = Language.getInstance();
        String[] var2;
        int var3 = (var2 = tagTranslationKeys(this.ㅤࣱࣳࣥ)).length;

        for (int var4 = 0; var4 < var3; var4++) {
            String var5 = var2[var4];
            if (var1.has(var5)) {
                return Component.translatable(var5);
            }
        }

        return Component.literal("#" + this.ㅤࣱࣳࣥ.location());
    }

    @Nullable
    public TagKey<?> ㅤࣲࣦࣻ() {
        return this.ㅤࣱࣳࣥ;
    }

    public static String[] tagTranslationKeys(TagKey<?> var0) {
        ResourceLocation var1 = var0.location();
        ResourceLocation var3;
        String var4 = (var3 = var0.registry().location()).getNamespace().equals("minecraft")
            ? var3.getPath().replace('/', '.')
            : var3.getNamespace() + "." + var3.getPath().replace('/', '.');
        String var2 = var1.getPath().replace('/', '.');
        return !var1.getNamespace().equals("forge")
            ? new String[]{"tag." + var4 + "." + var1.getNamespace() + "." + var2, "tag." + var1.getNamespace() + "." + var2}
            : new String[]{"tag." + var4 + ".forge." + var2, "tag.forge." + var2, "tag." + var4 + ".c." + var2, "tag.c." + var2};
    }

    String ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ.factory;
    }

    public enum ㅤࣩࣸࣻ {
        ITEM("[item]", "item(...)", ChatFormatting.GOLD),
        ITEM_TAG("[itemTag]", "itemTag(...)", ChatFormatting.GOLD),
        FLUID("[fluid]", "fluid(...)", ChatFormatting.AQUA),
        FLUID_TAG("[fluidTag]", "fluidTag(...)", ChatFormatting.AQUA);

        static final QuestRef.ㅤࣩࣸࣻ[] VALUES = values();
        final String marker;
        final String factory;
        final Style style;

        ㅤࣩࣸࣻ(String var3, String var4, ChatFormatting var5) {
            this.marker = var3;
            this.factory = var4;
            this.style = Style.EMPTY.applyFormat(var5);
        }

        @Nullable
        static QuestRef.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0, int var1) {
            QuestRef.ㅤࣩࣸࣻ[] var2 = VALUES;
            int var3 = VALUES.length;

            for (int var4 = 0; var4 < var3; var4++) {
                QuestRef.ㅤࣩࣸࣻ var5 = var2[var4];
                if (var0.startsWith(var5.marker, var1)) {
                    return var5;
                }
            }

            return null;
        }
    }
}
