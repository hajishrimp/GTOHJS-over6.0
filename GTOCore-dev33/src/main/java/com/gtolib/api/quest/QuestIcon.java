package com.gtolib.api.quest;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

public final class QuestIcon {
    private static final byte ㅤࣺ࣬ࣾ = 0;
    private static final byte ㅤ࣮࣭ࣺ = 1;
    private static final byte ㅤࣦࣨࣻ = 2;
    private static final byte ㅤ࣯ࣴ࣪ = 3;
    private static final byte ㅤࣱࣳࣥ = 4;
    private static final byte ㅤࣥࣼࣷ = 5;
    private static final byte ㅤࣹࣳࣷ = 6;
    private static final byte ㅤࣲ࣯ࣣ = 7;
    private static final byte ㅤࣲࣦࣻ = 8;
    public static final QuestIcon EMPTY = new QuestIcon((byte)0, null, null);
    private final byte ㅤ࣭ࣤࣳ;
    @Nullable
    private final Object ㅤࣰࣥࣳ;
    @Nullable
    private final Material ㅤ࣭ࣩࣶ;
    private ItemStack ㅤࣹࣦ࣪ = ItemStack.EMPTY;
    @Nullable
    private volatile ObjectList<QuestIcon> ㅤࣲࣶࣥ;

    private QuestIcon(byte var1, @Nullable Object var2, @Nullable Material var3) {
        this.ㅤ࣭ࣤࣳ = var1;
        this.ㅤࣰࣥࣳ = var2;
        this.ㅤ࣭ࣩࣶ = var3;
    }

    private static QuestIcon ㅤࣦࣵࣥ(byte var0, Object var1, @Nullable Material var2) {
        QuestIcon var3 = new QuestIcon(var0, var1, var2);
        if (QuestBook.isReady()) {
            var3.ㅤࣦࣵࣥ();
        } else {
            QuestBook.ㅤࣦࣵࣥ(var3);
        }

        return var3;
    }

    public static QuestIcon ㅤࣦࣵࣥ(ItemLike var0) {
        return ㅤࣦࣵࣥ((byte)1, var0, null);
    }

    public static QuestIcon ㅤࣦࣵࣥ(TagPrefix var0, Material var1) {
        return ㅤࣦࣵࣥ((byte)2, var0, var1);
    }

    public static QuestIcon ㅤࣦࣵࣥ(Supplier<ItemStack> var0) {
        return ㅤࣦࣵࣥ((byte)3, var0, null);
    }

    public static QuestIcon of(ItemStack var0) {
        QuestIcon var1;
        (var1 = new QuestIcon((byte)4, var0, null)).ㅤࣹࣦ࣪ = var0;
        return var1;
    }

    public static QuestIcon ㅤࣦࣵࣥ(QuestTexture var0) {
        return new QuestIcon((byte)5, var0, null);
    }

    public static QuestIcon fluid(Fluid var0) {
        return new QuestIcon((byte)6, var0, null);
    }

    public static QuestIcon tag(TagKey<Item> var0) {
        return new QuestIcon((byte)7, var0, null);
    }

    public static QuestIcon ㅤࣦࣵࣥ(ObjectList<QuestIcon> var0) {
        if (var0.isEmpty()) {
            return EMPTY;
        } else {
            return var0.size() == 1 ? (QuestIcon)var0.get(0) : new QuestIcon((byte)8, var0, null);
        }
    }

    boolean ㅤࣦࣵࣥ() {
        this.ㅤࣹࣦ࣪ = switch (this.ㅤ࣭ࣤࣳ) {
            case 1 -> new ItemStack((ItemLike)this.ㅤࣰࣥࣳ);
            case 2 -> ChemicalHelper.get((TagPrefix)this.ㅤࣰࣥࣳ, this.ㅤ࣭ࣩࣶ);
            case 3 -> {
                Object var1;
                ItemStack var2;
                yield (var1 = ((Supplier)this.ㅤࣰࣥࣳ).get()) instanceof ItemStack ? (var2 = (ItemStack)var1) : ItemStack.EMPTY;
            }
            default -> this.ㅤࣹࣦ࣪;
        };
        return !this.ㅤࣹࣦ࣪.isEmpty();
    }

    boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣭ࣤࣳ == 1 && OptionalItem.ㅤࣦࣵࣥ((ItemLike)this.ㅤࣰࣥࣳ);
    }

    String ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣤࣳ == 2 ? this.ㅤࣰࣥࣳ + " " + this.ㅤ࣭ࣩࣶ : String.valueOf(this.ㅤࣰࣥࣳ);
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤ࣭ࣤࣳ == 0;
    }

    public boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣭ࣤࣳ > 0 && this.ㅤ࣭ࣤࣳ <= 4;
    }

    public boolean ㅤࣱࣳࣥ() {
        return this.ㅤ࣭ࣤࣳ == 5;
    }

    public boolean ㅤࣥࣼࣷ() {
        return this.ㅤ࣭ࣤࣳ == 6;
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤ࣭ࣤࣳ == 7;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣭ࣤࣳ == 8;
    }

    public ItemStack ㅤࣲࣦࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    @Nullable
    public QuestTexture ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣭ࣤࣳ == 5 ? (QuestTexture)this.ㅤࣰࣥࣳ : null;
    }

    @Nullable
    public Fluid ㅤࣰࣥࣳ() {
        return this.ㅤ࣭ࣤࣳ == 6 ? (Fluid)this.ㅤࣰࣥࣳ : null;
    }

    @Nullable
    public TagKey<Item> ㅤ࣭ࣩࣶ() {
        return this.ㅤ࣭ࣤࣳ == 7 ? (TagKey)this.ㅤࣰࣥࣳ : null;
    }

    public ObjectList<QuestIcon> ㅤࣹࣦ࣪() {
        if (this.ㅤ࣭ࣤࣳ == 8) {
            return (ObjectList<QuestIcon>)this.ㅤࣰࣥࣳ;
        } else {
            return this.ㅤ࣭ࣤࣳ == 7 ? this.ㅤࣲࣶࣥ() : ObjectLists.emptyList();
        }
    }

    public QuestIcon ㅤࣦࣵࣥ(long var1) {
        if (this.ㅤ࣭ࣤࣳ != 8 && this.ㅤ࣭ࣤࣳ != 7) {
            return this;
        }

        ObjectList var3;
        return (var3 = this.ㅤࣹࣦ࣪()).isEmpty() ? this : ((QuestIcon)var3.get(Math.floorMod(var1 / 1000L, var3.size()))).ㅤࣦࣵࣥ(var1);
    }

    private ObjectList<QuestIcon> ㅤࣲࣶࣥ() {
        ObjectList var1 = this.ㅤࣲࣶࣥ;
        if (this.ㅤࣲࣶࣥ != null) {
            return var1;
        }

        ObjectArrayList var4 = new ObjectArrayList();

        for (Holder var3 : BuiltInRegistries.ITEM.getTagOrEmpty((TagKey)this.ㅤࣰࣥࣳ)) {
            var4.add(of(new ItemStack((ItemLike)var3.value())));
        }

        if (var4.isEmpty()) {
            return ObjectLists.emptyList();
        }

        this.ㅤࣲࣶࣥ = var4;
        return var4;
    }
}
