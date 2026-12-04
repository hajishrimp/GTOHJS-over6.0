package com.gtolib.api.quest.task;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.ㅤ࣭ࣣࣷ;
import com.gtolib.ㅤࣱࣺࣹ;
import com.gtolib.api.quest.OptionalItem;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class ItemTask extends Task {
    private static final byte ㅤࣦࣵࣥ = 0;
    private static final byte ㅤࣺ࣬ࣾ = 1;
    private static final byte ㅤ࣮࣭ࣺ = 2;
    private static final byte ㅤࣦࣨࣻ = 3;
    private final byte ㅤ࣯ࣴ࣪;
    @Nullable
    private final ItemLike ㅤࣱࣳࣥ;
    @Nullable
    private final TagPrefix ㅤࣹࣦ࣪;
    @Nullable
    private final Material ㅤࣲࣶࣥ;
    @Nullable
    private final TagKey<Item> ㅤࣩࣴࣻ;
    @Nullable
    private final ItemLike[] ㅤ࣮ࣽࣨ;
    private long ㅤࣹ࣪ࣵ;
    @Nullable
    private Boolean ㅤ࣫ࣼࣴ;
    @Nullable
    private String ㅤࣱࣾࣧ;
    @Nullable
    private Boolean ㅤࣰࣶࣷ;
    private boolean ㅤࣩ࣭ࣨ;
    private Item ㅤ࣬ࣾࣨ = Items.AIR;
    private ObjectList<Item> ㅤࣲ࣮ࣤ = ObjectLists.emptyList();
    @Nullable
    private ReferenceOpenHashSet<Item> ㅤࣶࣵࣤ;
    @Nullable
    private CompoundTag ㅤࣲࣦࣵ;
    private boolean ㅤࣶࣾࣷ;
    private boolean ㅤ࣬ࣻࣤ;

    private ItemTask(
        byte var1,
        @Nullable ItemLike var2,
        @Nullable TagPrefix var3,
        @Nullable Material var4,
        @Nullable TagKey<Item> var5,
        @Nullable ItemLike[] var6,
        long var7
    ) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
        this.ㅤࣹࣦ࣪ = var3;
        this.ㅤࣲࣶࣥ = var4;
        this.ㅤࣩࣴࣻ = var5;
        this.ㅤ࣮ࣽࣨ = var6;
        this.ㅤࣹ࣪ࣵ = var7;
    }

    ItemTask(ItemLike var1, long var2) {
        this((byte)0, var1, null, null, null, null, var2);
    }

    ItemTask(TagPrefix var1, Material var2, long var3) {
        this((byte)1, null, var1, var2, null, null, var3);
    }

    ItemTask(TagKey<Item> var1, long var2) {
        this((byte)2, null, null, null, var1, null, var2);
    }

    ItemTask(ItemLike[] var1, long var2) {
        this((byte)3, null, null, null, null, var1, var2);
    }

    public ItemTask ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(String var1, ㅤࣱࣺࣹ... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ItemTask ㅤ࣭ࣤࣳ() {
        this.ㅤ࣫ࣼࣴ = Boolean.TRUE;
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤ࣫ࣼࣴ = var1;
        return this;
    }

    public ItemTask ㅤࣦࣵࣥ(String var1) {
        this.ㅤࣱࣾࣧ = var1;
        return this;
    }

    public ItemTask ㅤࣺ࣬ࣾ(boolean var1) {
        this.ㅤࣰࣶࣷ = var1;
        return this;
    }

    public ItemTask ㅤࣰࣥࣳ() {
        this.ㅤࣩ࣭ࣨ = true;
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        ObjectArrayList var2 = new ObjectArrayList(0);
        switch (this.ㅤ࣯ࣴ࣪) {
            case 0:
                this.ㅤ࣬ࣾࣨ = this.ㅤࣱࣳࣥ == null ? Items.AIR : this.ㅤࣱࣳࣥ.asItem();
                if (this.ㅤ࣬ࣾࣨ == Items.AIR && !OptionalItem.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ)) {
                    var2.add(String.valueOf(this.ㅤࣱࣳࣥ));
                }

                this.ㅤࣲ࣮ࣤ = ObjectLists.singleton(this.ㅤ࣬ࣾࣨ);
                break;
            case 1:
                this.ㅤ࣬ࣾࣨ = this.ㅤࣹࣦ࣪ != null && this.ㅤࣲࣶࣥ != null ? ChemicalHelper.getItem(this.ㅤࣹࣦ࣪, this.ㅤࣲࣶࣥ) : Items.AIR;
                if (this.ㅤ࣬ࣾࣨ == Items.AIR) {
                    var2.add(this.ㅤࣹࣦ࣪ + " " + this.ㅤࣲࣶࣥ);
                }

                this.ㅤࣲ࣮ࣤ = ObjectLists.singleton(this.ㅤ࣬ࣾࣨ);
                break;
            case 2:
            default:
                this.ㅤࣲ࣮ࣤ = ObjectLists.emptyList();
                break;
            case 3:
                ObjectArrayList var3 = new ObjectArrayList(this.ㅤ࣮ࣽࣨ.length);
                this.ㅤࣶࣵࣤ = new ReferenceOpenHashSet(this.ㅤ࣮ࣽࣨ.length);
                ItemLike[] var4 = this.ㅤ࣮ࣽࣨ;
                int var5 = this.ㅤ࣮ࣽࣨ.length;

                for (int var6 = 0; var6 < var5; var6++) {
                    ItemLike var7;
                    Item var8;
                    if ((var8 = (var7 = var4[var6]) == null ? Items.AIR : var7.asItem()) == Items.AIR) {
                        if (!OptionalItem.ㅤࣦࣵࣥ(var7)) {
                            var2.add(String.valueOf(var7));
                        }
                    } else if (this.ㅤࣶࣵࣤ.add(var8)) {
                        var3.add(var8);
                    }
                }

                this.ㅤ࣬ࣾࣨ = var3.isEmpty() ? Items.AIR : (Item)var3.get(0);
                this.ㅤࣲ࣮ࣤ = ObjectLists.unmodifiable(var3);
        }

        if (this.ㅤࣱࣾࣧ != null) {
            try {
                this.ㅤࣲࣦࣵ = TagParser.parseTag(this.ㅤࣱࣾࣧ);
            } catch (CommandSyntaxException var9) {
                var1.add("\u7269\u54c1\u5b50\u4efb\u52a1 NBT \u89e3\u6790\u5931\u8d25\uff1a" + this.ㅤࣱࣾࣧ + "\uff08" + var9.getMessage() + "\uff09");
            }
        }

        this.ㅤࣶࣾࣷ = this.ㅤࣰࣶࣷ != null ? this.ㅤࣰࣶࣷ : this.ㅤࣩ࣭ࣨ;
        this.ㅤ࣬ࣻࣤ = this.ㅤ࣫ࣼࣴ != null ? this.ㅤ࣫ࣼࣴ : this.ㅤ࣬ࣻࣤ().chapter().ㅤࣳࣥࣸ();
        super.ㅤࣦࣵࣥ(var1);

        for (int var10 = 0; var10 < var2.size(); var10++) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u7269\u54c1\u89e3\u6790\u4e3a\u7a7a\u6c14\uff1a" + (String)var2.get(var10));
        }

        if (this.ㅤ࣯ࣴ࣪ == 2 && this.ㅤࣩࣴࣻ == null) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u6807\u7b7e\u4e3a\u7a7a");
        }

        if (this.ㅤ࣯ࣴ࣪ == 3 && this.ㅤ࣮ࣽࣨ.length == 0) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u4efb\u9009\u5176\u4e00\u6ca1\u6709\u7ed9\u7269\u54c1");
        }

        if (this.ㅤࣹ࣪ࣵ < 1L) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u6570\u91cf\u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }
    }

    public boolean ㅤࣦࣵࣥ(ItemStack var1) {
        if (var1.isEmpty()) {
            return false;
        }

        if (!(switch (this.ㅤ࣯ࣴ࣪) {
            case 0, 1 -> var1.getItem() == this.ㅤ࣬ࣾࣨ;
            case 2 -> var1.is(this.ㅤࣩࣴࣻ);
            default -> this.ㅤࣶࣵࣤ.contains(var1.getItem());
        })) {
            return false;
        } else if (!this.ㅤࣶࣾࣷ) {
            return true;
        } else {
            CompoundTag var3 = var1.getTag();
            if (!this.ㅤࣩ࣭ࣨ) {
                return this.ㅤࣲࣦࣵ == null ? var3 == null || var3.isEmpty() : this.ㅤࣲࣦࣵ.equals(var3);
            } else {
                return this.ㅤࣲࣦࣵ == null || var3 != null && NbtUtils.compareNbt(this.ㅤࣲࣦࣵ, var3, true);
            }
        }
    }

    public long ㅤࣦࣵࣥ(Inventory var1) {
        long var2 = 0L;
        NonNullList var6 = var1.items;

        for (int var4 = 0; var4 < var6.size(); var4++) {
            ItemStack var5 = (ItemStack)var6.get(var4);
            if (this.ㅤࣦࣵࣥ(var5) && (var2 += var5.getCount()) >= this.ㅤࣹ࣪ࣵ) {
                return this.ㅤࣹ࣪ࣵ;
            }
        }

        return var2;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        if (!this.ㅤ࣬ࣻࣤ && var1.ㅤࣦࣵࣥ(this)) {
            long var2;
            if ((var2 = this.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ().getInventory())) > var1.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(this)) {
                var1.ㅤࣦࣵࣥ(this, var2);
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣭ࣣࣷ var1) {
        if (!this.ㅤ࣬ࣻࣤ) {
            this.ㅤࣺ࣬ࣾ(var1);
        } else if (var1.ㅤࣦࣵࣥ(this)) {
            long var2;
            if ((var2 = this.ㅤࣹ࣪ࣵ - var1.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(this)) > 0L) {
                Inventory var4;
                NonNullList var5 = (var4 = var1.ㅤࣦࣵࣥ().getInventory()).items;
                long var6 = 0L;

                for (int var8 = 0; var8 < var5.size() && var6 < var2; var8++) {
                    ItemStack var9 = (ItemStack)var5.get(var8);
                    if (this.ㅤࣦࣵࣥ(var9)) {
                        int var10 = (int)Math.min(var2 - var6, var9.getCount());
                        var9.shrink(var10);
                        var6 += var10;
                    }
                }

                if (var6 > 0L) {
                    var4.setChanged();
                    var1.ㅤࣺ࣬ࣾ(this, var6);
                }
            }
        }
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    @Override
    public boolean ㅤࣦࣨࣻ() {
        return !this.ㅤ࣬ࣻࣤ;
    }

    @Override
    public boolean ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣬ࣻࣤ;
    }

    public boolean ㅤࣹࣦ࣪() {
        return this.ㅤ࣬ࣻࣤ;
    }

    @Internal
    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤࣹ࣪ࣵ = var1;
    }

    public long count() {
        return this.ㅤࣹ࣪ࣵ;
    }

    public Item ㅤࣹ࣪ࣵ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    public ObjectList<Item> ㅤ࣫ࣼࣴ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    @Nullable
    public TagKey<Item> ㅤࣱࣾࣧ() {
        return this.ㅤࣩࣴࣻ;
    }

    public boolean ㅤࣰࣶࣷ() {
        return this.ㅤ࣯ࣴ࣪ == 2;
    }

    public boolean ㅤࣩ࣭ࣨ() {
        return this.ㅤ࣯ࣴ࣪ == 3;
    }

    public boolean ㅤ࣬ࣾࣨ() {
        return this.ㅤࣶࣾࣷ;
    }

    public boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    @Nullable
    public CompoundTag ㅤࣶࣵࣤ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        Object var1 = switch (this.ㅤ࣯ࣴ࣪) {
            case 2 -> QuestLang.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ(Component.literal(this.ㅤࣩࣴࣻ == null ? "#?" : "#" + this.ㅤࣩࣴࣻ.location()));
            case 3 -> QuestLang.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(new ItemStack(this.ㅤ࣬ࣾࣨ).getHoverName());
            default -> new ItemStack(this.ㅤ࣬ࣾࣨ).getHoverName();
        };
        return (Component)(this.ㅤࣹ࣪ࣵ > 1L ? QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1, this.ㅤࣹ࣪ࣵ) : var1);
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        switch (this.ㅤ࣯ࣴ࣪) {
            case 2:
                return QuestIcon.tag(this.ㅤࣩࣴࣻ);
            case 3:
                ObjectArrayList var1 = new ObjectArrayList(this.ㅤࣲ࣮ࣤ.size());

                for (int var2 = 0; var2 < this.ㅤࣲ࣮ࣤ.size(); var2++) {
                    var1.add(QuestIcon.of(new ItemStack((ItemLike)this.ㅤࣲ࣮ࣤ.get(var2))));
                }

                return QuestIcon.ㅤࣦࣵࣥ(var1);
            default:
                return QuestIcon.of(new ItemStack(this.ㅤ࣬ࣾࣨ));
        }
    }
}
