package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣺࣼࣸ extends ㅤࣱࣾ࣪ implements ㅤࣲ࣫ࣷ {
    private static final int ㅤ࣭ࣩࣶ = 12;
    private static final int ㅤࣹࣦ࣪ = 18;
    private static final int ㅤࣲࣶࣥ = 9;
    private static final int ㅤࣩࣴࣻ = 14;
    private static final int ㅤ࣮ࣽࣨ = 36;
    private static final byte ㅤࣹ࣪ࣵ = 0;
    private static final byte ㅤ࣫ࣼࣴ = 1;
    private static final byte ㅤࣱࣾࣧ = 2;
    private static final QuestLang[] ㅤࣰࣶࣷ = new QuestLang[]{QuestScreenLang.ㅤࣲ࣫࣪, QuestScreenLang.ㅤࣣࣥࣳ, QuestScreenLang.ㅤࣱ࣮ࣶ};
    private static final ObjectArrayList<Item> ㅤࣩ࣭ࣨ = new ObjectArrayList();
    @Nullable
    private static ObjectArrayList<ItemStack> ㅤ࣬ࣾࣨ;
    @Nullable
    private static String[] ㅤࣲ࣮ࣤ;
    @Nullable
    private static boolean[] ㅤࣶࣵࣤ;
    private static final int ㅤࣲࣦࣵ = -150;
    private final UIElement ㅤࣶࣾࣷ;
    @Nullable
    private final Consumer<Item> ㅤ࣬ࣻࣤ;
    @Nullable
    private final Consumer<List<Item>> ㅤࣶࣻࣧ;
    @Nullable
    private final Consumer<ItemStack> ㅤࣳࣥࣸ;
    @Nullable
    private final Predicate<Item> ㅤࣺ࣪ࣼ;
    private final ObjectArrayList<Item> ㅤࣶࣹࣳ = new ObjectArrayList();
    private final EditBox ㅤ࣯࣫ࣼ;
    private final ObjectArrayList<ItemStack> ㅤࣣࣻ࣬ = new ObjectArrayList();
    private byte ㅤࣩࣨࣴ = 0;
    private String ㅤ࣮࣮ࣷ = "";
    private FormattedCharSequence ㅤࣲࣹ࣬ = FormattedCharSequence.EMPTY;

    ㅤࣺࣼࣸ(ㅤࣰࣲ࣫ var1, UIElement var2, Component var3, Consumer<Item> var4) {
        this(var1, var2, var3, var4, null, null, null);
    }

    static ㅤࣺࣼࣸ ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, UIElement var1, Component var2, Predicate<Item> var3, Consumer<Item> var4) {
        return new ㅤࣺࣼࣸ(var0, var1, var2, var4, null, null, var3);
    }

    static ㅤࣺࣼࣸ ㅤࣦࣵࣥ(ㅤࣰࣲ࣫ var0, UIElement var1, Component var2, Consumer<List<Item>> var3) {
        return new ㅤࣺࣼࣸ(var0, var1, var2, null, var3, null, null);
    }

    static ㅤࣺࣼࣸ ㅤࣺ࣬ࣾ(ㅤࣰࣲ࣫ var0, UIElement var1, Component var2, Consumer<ItemStack> var3) {
        return new ㅤࣺࣼࣸ(var0, var1, var2, null, null, var3, null);
    }

    private ㅤࣺࣼࣸ(
        ㅤࣰࣲ࣫ var1,
        UIElement var2,
        Component var3,
        @Nullable Consumer<Item> var4,
        @Nullable Consumer<List<Item>> var5,
        @Nullable Consumer<ItemStack> var6,
        @Nullable Predicate<Item> var7
    ) {
        super(var1, var3);
        this.ㅤࣶࣾࣷ = var2;
        this.ㅤ࣬ࣻࣤ = var4;
        this.ㅤࣶࣻࣧ = var5;
        this.ㅤࣳࣥࣸ = var6;
        this.ㅤࣺ࣪ࣼ = var7;
        if (var6 != null) {
            this.ㅤࣩࣨࣴ = 2;
        }

        this.ㅤ࣯࣫ࣼ = new EditBox(UIText.font(), 0, 0, 100, 9, Component.empty());
        this.ㅤ࣯࣫ࣼ.setBordered(false);
        this.ㅤ࣯࣫ࣼ.setMaxLength(64);
        this.ㅤ࣯࣫ࣼ.setCanLoseFocus(false);
        this.ㅤ࣯࣫ࣼ.setFocused(true);
        short var8 = 231;
        this.ㅤࣺ࣬ࣾ(0, 0, var8, this.ㅤࣺ࣬ࣾ(162));
        this.ㅤࣦࣨࣻ((var1.ㅤ࣯ࣴ࣪() - this.ㅤࣲ࣯ࣣ) / 2, (var1.ㅤࣱࣳࣥ() - this.ㅤࣲࣦࣻ) / 2);
        this.ㅤࣩࣴࣻ();
    }

    @Nullable
    @Override
    public UIElement ㅤࣦࣵࣥ() {
        return this.ㅤࣶࣾࣷ;
    }

    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        UIElement var1 = this.ㅤࣶࣾࣷ;
        ㅤࣲ࣫ࣷ var2;
        return !(this.ㅤࣶࣾࣷ instanceof ㅤࣲ࣫ࣷ) || (var2 = (ㅤࣲ࣫ࣷ)var1).ㅤࣺ࣬ࣾ();
    }

    private static void ㅤࣲࣶࣥ() {
        if (ㅤ࣬ࣾࣨ == null) {
            ObjectArrayList var0 = new ObjectArrayList();
            ObjectArrayList var1 = new ObjectArrayList();
            Iterator var2 = BuiltInRegistries.ITEM.iterator();

            while (var2.hasNext()) {
                Item var3;
                ItemStack var5;
                if ((var3 = (Item)var2.next()) != Items.AIR && !(var5 = var3.getDefaultInstance()).isEmpty()) {
                    var0.add(var5);
                    var1.add(ㅤࣦࣵࣥ(var5));
                }
            }

            ㅤ࣬ࣾࣨ = var0;
            boolean[] var4 = new boolean[(ㅤࣲ࣮ࣤ = (String[])var1.toArray(new String[0])).length];

            for (int var6 = 0; var6 < var4.length; var6++) {
                var4[var6] = ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(ㅤࣲ࣮ࣤ[var6]);
            }

            ㅤࣶࣵࣤ = var4;
        }
    }

    private static String ㅤࣦࣵࣥ(ItemStack var0) {
        ResourceLocation var1 = BuiltInRegistries.ITEM.getKey(var0.getItem());
        return (var0.getHoverName().getString() + "\u0000" + var1 + "\u0000@" + var1.getNamespace()).toLowerCase(Locale.ROOT);
    }

    private void ㅤࣩࣴࣻ() {
        this.ㅤ࣮࣮ࣷ = this.ㅤ࣯࣫ࣼ.getValue();
        String var1;
        boolean var2 = !ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(var1 = this.ㅤ࣮࣮ࣷ.strip().toLowerCase(Locale.ROOT));
        this.ㅤࣣࣻ࣬.clear();
        if (this.ㅤࣳࣥࣸ != null) {
            LocalPlayer var3;
            if ((var3 = Minecraft.getInstance().player) != null) {
                Inventory var4 = var3.getInventory();

                for (int var5 = 0; var5 < var4.getContainerSize(); var5++) {
                    ItemStack var6;
                    if (!(var6 = var4.getItem(var5)).isEmpty() && var6.hasTag() && (var1.isEmpty() || ㅤࣦࣵࣥ(var6, var1, var2))) {
                        boolean var9 = false;
                        ObjectListIterator var7 = this.ㅤࣣࣻ࣬.iterator();

                        while (var7.hasNext()) {
                            ItemStack var8 = (ItemStack)var7.next();
                            var9 |= ItemStack.isSameItemSameTags(var8, var6);
                        }

                        if (!var9) {
                            this.ㅤࣣࣻ࣬.add(var6.copy());
                        }
                    }
                }
            }
        } else if (this.ㅤࣩࣨࣴ == 2) {
            LocalPlayer var10;
            if ((var10 = Minecraft.getInstance().player) != null) {
                ReferenceOpenHashSet var15 = new ReferenceOpenHashSet();
                Inventory var18 = var10.getInventory();

                for (int var20 = 0; var20 < var18.getContainerSize(); var20++) {
                    ItemStack var11;
                    if (!(var11 = var18.getItem(var20)).isEmpty()
                        && this.ㅤࣺ࣬ࣾ(var11)
                        && var15.add(var11.getItem())
                        && (var1.isEmpty() || ㅤࣦࣵࣥ(var11, var1, var2))) {
                        this.ㅤࣣࣻ࣬.add(var11.copyWithCount(1));
                    }
                }
            }
        } else if (this.ㅤࣩࣨࣴ == 1) {
            for (int var12 = 0; var12 < ㅤࣩ࣭ࣨ.size(); var12++) {
                ItemStack var16 = ((Item)ㅤࣩ࣭ࣨ.get(var12)).getDefaultInstance();
                if (this.ㅤࣺ࣬ࣾ(var16) && (var1.isEmpty() || ㅤࣦࣵࣥ(var16, var1, var2))) {
                    this.ㅤࣣࣻ࣬.add(var16);
                }
            }
        } else {
            ㅤࣲࣶࣥ();
            ObjectArrayList var13 = ㅤ࣬ࣾࣨ;
            String[] var17 = ㅤࣲ࣮ࣤ;
            boolean[] var19 = ㅤࣶࣵࣤ;

            for (int var21 = 0; var21 < var17.length; var21++) {
                if (this.ㅤࣺ࣬ࣾ((ItemStack)var13.get(var21)) && (var1.isEmpty() || ㅤࣦࣵࣥ(var17[var21], var1, var2 && var19[var21]))) {
                    this.ㅤࣣࣻ࣬.add((ItemStack)var13.get(var21));
                }
            }
        }

        int var14 = (this.ㅤࣣࣻ࣬.size() + 12 - 1) / 12;
        this.ㅤࣰࣥࣳ = Math.max(0, var14 * 18 - this.ㅤࣰࣥࣳ());
        this.ㅤ࣭ࣤࣳ = Math.min(this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ);
        this.ㅤ࣮ࣽࣨ();
        this.ㅤࣹࣦ࣪();
    }

    private boolean ㅤࣺ࣬ࣾ(ItemStack var1) {
        return this.ㅤࣺ࣪ࣼ == null || this.ㅤࣺ࣪ࣼ.test(var1.getItem());
    }

    private void ㅤ࣮ࣽࣨ() {
        Object var1 = this.ㅤࣶࣻࣧ != null && !this.ㅤࣶࣹࣳ.isEmpty()
            ? QuestScreenLang.ㅤࣥࣻࣷ.ㅤࣦࣵࣥ(this.ㅤࣶࣹࣳ.size())
            : (
                !this.ㅤࣣࣻ࣬.isEmpty()
                    ? QuestScreenLang.ㅤࣱࣻࣤ.ㅤࣦࣵࣥ(this.ㅤࣣࣻ࣬.size())
                    : (
                        this.ㅤࣳࣥࣸ != null
                            ? QuestScreenLang.ㅤࣰ࣮ࣥ.ㅤ࣮࣭ࣺ()
                            : (this.ㅤࣩࣨࣴ == 1 && this.ㅤ࣮࣮ࣷ.isBlank() ? QuestScreenLang.ㅤ࣭ࣼࣾ.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣲ࣭ࣳ.ㅤ࣮࣭ࣺ())
                    )
            );
        this.ㅤࣲࣹ࣬ = ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((Component)var1, this.ㅤࣲ࣯ࣣ - 12 - this.ㅤࣹ࣪ࣵ() - 4);
    }

    private int ㅤࣹ࣪ࣵ() {
        return this.ㅤࣶࣻࣧ == null ? 0 : UIText.font().width(QuestScreenLang.ㅤࣹࣣࣼ.ㅤ࣮࣭ࣺ()) + 10;
    }

    private void ㅤࣦࣵࣥ(Item var1) {
        ㅤࣩ࣭ࣨ.remove(var1);
        ㅤࣩ࣭ࣨ.add(0, var1);
        if (ㅤࣩ࣭ࣨ.size() > 36) {
            ㅤࣩ࣭ࣨ.size(36);
        }
    }

    private void ㅤ࣫ࣼࣴ() {
        if (this.ㅤࣶࣻࣧ != null && this.ㅤࣶࣹࣳ.size() >= 2) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤࣶࣾࣷ);
            this.ㅤࣶࣻࣧ.accept(new ObjectArrayList(this.ㅤࣶࣹࣳ));
        }
    }

    private static boolean ㅤࣦࣵࣥ(String var0, String var1, boolean var2) {
        if (var1.startsWith("@")) {
            int var3;
            String var4 = (var3 = var1.indexOf(32)) < 0 ? var1 : var1.substring(0, var3);
            return !var0.contains("\u0000" + var4) ? false : var3 < 0 || ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(var0, var1.substring(var3 + 1).strip(), var2);
        } else {
            return ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(var0, var1, var2);
        }
    }

    private static boolean ㅤࣦࣵࣥ(ItemStack var0, String var1, boolean var2) {
        String var3;
        return ㅤࣦࣵࣥ(var3 = ㅤࣦࣵࣥ(var0), var1, var2 && ㅤࣨ࣪ࣾ.ㅤࣦࣵࣥ(var3));
    }

    private boolean ㅤࣱࣾࣧ() {
        return !this.ㅤࣣࣻ࣬.isEmpty() && (this.ㅤࣩࣨࣴ != 0 || !this.ㅤ࣮࣮ࣷ.isBlank());
    }

    private void ㅤ࣮࣭ࣺ(int var1) {
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
        ItemStack var3;
        Item var2 = (var3 = (ItemStack)this.ㅤࣣࣻ࣬.get(var1)).getItem();
        if (this.ㅤࣳࣥࣸ != null) {
            this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤࣶࣾࣷ);
            this.ㅤࣳࣥࣸ.accept(var3);
        } else {
            this.ㅤࣦࣵࣥ(var2);
            if (this.ㅤࣶࣻࣧ != null) {
                if (!this.ㅤࣶࣹࣳ.remove(var2)) {
                    this.ㅤࣶࣹࣳ.add(var2);
                }

                this.ㅤ࣮ࣽࣨ();
            } else {
                this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(this.ㅤࣶࣾࣷ);
                if (this.ㅤ࣬ࣻࣤ != null) {
                    this.ㅤ࣬ࣻࣤ.accept(var2);
                }
            }
        }
    }

    @Override
    protected int ㅤ࣮࣭ࣺ() {
        return 18;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 14;
    }

    @Override
    protected int ㅤ࣯ࣴ࣪() {
        return 18;
    }

    private int ㅤࣰࣶࣷ() {
        if (this.ㅤࣳࣥࣸ != null) {
            return 0;
        }

        int var1 = 0;
        QuestLang[] var2 = ㅤࣰࣶࣷ;
        int var3 = ㅤࣰࣶࣷ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            QuestLang var5 = var2[var4];
            var1 += ㅤࣺ࣬ࣾ(var5.ㅤ࣮࣭ࣺ());
        }

        return var1;
    }

    private int ㅤࣩ࣭ࣨ() {
        return this.ㅤࣲ࣯ࣣ - 2 - 4 - this.ㅤࣹ࣪ࣵ();
    }

    private int ㅤ࣬ࣾࣨ() {
        return this.ㅤࣲࣦࣻ - 6 - 14;
    }

    private int ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲ࣯ࣣ - 12 - this.ㅤࣰࣶࣷ() - 4;
    }

    private static int ㅤࣺ࣬ࣾ(Component var0) {
        return UIText.font().width(var0) + 10;
    }

    @Override
    protected int ㅤࣺ࣬ࣾ(int var1, int var2) {
        if (this.ㅤࣶࣻࣧ != null && ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var2, this.ㅤࣩ࣭ࣨ(), this.ㅤ࣬ࣾࣨ() + 1, this.ㅤࣹ࣪ࣵ(), 13)) {
            return -150;
        }

        int var3 = this.ㅤࣲ࣯ࣣ() + 2;
        if (this.ㅤࣳࣥࣸ == null && var2 >= var3 && var2 < var3 + 14) {
            var2 = 6 + this.ㅤࣲ࣮ࣤ() + 4;

            for (int var6 = 0; var6 < ㅤࣰࣶࣷ.length; var6++) {
                int var4 = ㅤࣺ࣬ࣾ(ㅤࣰࣶࣷ[var6].ㅤ࣮࣭ࣺ());
                if (var1 >= var2 && var1 < var2 + var4) {
                    return -101 - var6;
                }

                var2 += var4;
            }

            return -1;
        } else {
            return -1;
        }
    }

    @Override
    protected void ㅤ࣮࣭ࣺ(int var1, int var2) {
        if (var2 == 0) {
            if (var1 == -150) {
                this.ㅤ࣫ࣼࣴ();
            } else {
                this.ㅤࣦࣵࣥ((byte)(-101 - var1));
            }
        }
    }

    private void ㅤࣦࣵࣥ(byte var1) {
        if (var1 != this.ㅤࣩࣨࣴ && this.ㅤࣳࣥࣸ == null) {
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ();
            this.ㅤࣩࣨࣴ = var1;
            this.ㅤ࣭ࣤࣳ = 0;
            this.ㅤࣩࣴࣻ();
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        Font var14 = UIText.font();
        int var7 = var5 + this.ㅤࣲ࣯ࣣ() + 2;
        int var8 = var4 + 2 + 4;
        int var9 = this.ㅤࣲ࣮ࣤ();
        ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var8 + 1, var7 + 1, var9 - 2, 12, true);
        if (!this.ㅤ࣯࣫ࣼ.getValue().equals(this.ㅤ࣮࣮ࣷ)) {
            this.ㅤࣩࣴࣻ();
        }

        this.ㅤ࣯࣫ࣼ.setX(var8 + 3);
        this.ㅤ࣯࣫ࣼ.setY(UIText.centerY(var7, 14));
        this.ㅤ࣯࣫ࣼ.setWidth(var9 - 6);
        this.ㅤ࣯࣫ࣼ.setTextColor(var3.ㅤࣦࣨࣻ());
        if (this.ㅤ࣯࣫ࣼ.getValue().isEmpty()) {
            var1.drawString(var14, QuestScreenLang.ㅤࣣࣨ࣫.ㅤ࣮࣭ࣺ(), var8 + 3, UIText.centerY(var7, 14), var3.ㅤࣱࣳࣥ(), false);
        }

        this.ㅤ࣯࣫ࣼ.render(var1, 0, 0, 0.0F);
        var9 = var8 + var9 + 4;

        for (int var10 = 0; this.ㅤࣳࣥࣸ == null && var10 < ㅤࣰࣶࣷ.length; var10++) {
            Component var11;
            int var12 = ㅤࣺ࣬ࣾ(var11 = ㅤࣰࣶࣷ[var10].ㅤ࣮࣭ࣺ());
            boolean var13;
            if (var13 = var10 == this.ㅤࣩࣨࣴ) {
                ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var9, var7, var12, 14, true, false);
            } else {
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var9, var7, var12, 14, true, var6 == -101 - var10);
            }

            var1.drawString(var14, var11, var9 + 5, UIText.centerY(var7, 14), var13 ? ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(true) : ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(true), false);
            var9 += var12;
        }

        if (!this.ㅤࣣࣻ࣬.isEmpty() || !this.ㅤࣶࣹࣳ.isEmpty()) {
            int var16 = var5 + this.ㅤ࣬ࣾࣨ();
            ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var8, var4 + this.ㅤࣲ࣯ࣣ - 2 - 4, var16);
            var1.drawString(var14, this.ㅤࣲࣹ࣬, var8, UIText.centerY(var16 + 2, 12), var3.ㅤ࣯ࣴ࣪(), false);
            if (this.ㅤࣶࣻࣧ != null) {
                boolean var17 = this.ㅤࣶࣹࣳ.size() >= 2;
                int var18 = var4 + this.ㅤࣩ࣭ࣨ();
                int var19 = this.ㅤࣹ࣪ࣵ();
                ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var18, var16 + 1, var19, 13, var17, var17 && var6 == -150);
                var1.drawString(var14, QuestScreenLang.ㅤࣹࣣࣼ.ㅤ࣮࣭ࣺ(), var18 + 5, UIText.centerY(var16 + 1, 13), ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var17), false);
            }
        }
    }

    @Override
    protected void ㅤࣺ࣬ࣾ(GuiGraphics var1, QuestBookStyle var2, ㅤࣰ࣭ࣼ var3, int var4, int var5, int var6) {
        int var13 = var4 + 2 + 4;
        if (this.ㅤࣣࣻ࣬.isEmpty()) {
            var1.drawString(UIText.font(), this.ㅤࣲࣹ࣬, var13, var5 + 4, var3.ㅤࣱࣳࣥ(), false);
        } else {
            var4 = this.ㅤ࣭ࣤࣳ / 18;

            for (int var7 = (this.ㅤ࣭ࣤࣳ + this.ㅤࣰࣥࣳ()) / 18 + 1; var4 <= var7; var4++) {
                for (int var8 = 0; var8 < 12; var8++) {
                    int var9;
                    if ((var9 = var4 * 12 + var8) >= this.ㅤࣣࣻ࣬.size()) {
                        return;
                    }

                    int var10 = var13 + var8 * 18;
                    int var11 = var5 + var4 * 18;
                    ㅤࣵࣽࣼ.ㅤࣦࣵࣥ(var1, var3, var10, var11, 18, 18);
                    boolean var12;
                    if ((var12 = this.ㅤࣶࣻࣧ != null && this.ㅤࣶࣹࣳ.contains(((ItemStack)this.ㅤࣣࣻ࣬.get(var9)).getItem()))
                        || this.ㅤࣶࣻࣧ == null && var9 == 0 && this.ㅤࣱࣾࣧ()) {
                        var1.fill(var10, var11, var10 + 18, var11 + 18, var3.ㅤ࣭ࣩࣶ());
                    }

                    var1.renderItem((ItemStack)this.ㅤࣣࣻ࣬.get(var9), var10 + 1, var11 + 1);
                    if (var12) {
                        ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var10, var10 + 18, var11, var3.ㅤࣹࣦ࣪());
                        ㅤࣵࣽࣼ.ㅤࣦࣨࣻ(var1, var10, var10 + 18, var11 + 18 - 1, var3.ㅤࣹࣦ࣪());
                        ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var10, var11, var11 + 18, var3.ㅤࣹࣦ࣪());
                        ㅤࣵࣽࣼ.ㅤ࣯ࣴ࣪(var1, var10 + 18 - 1, var11, var11 + 18, var3.ㅤࣹࣦ࣪());
                    }

                    if (var9 == var6) {
                        ㅤࣵࣽࣼ.ㅤࣺ࣬ࣾ(var1, var3, var10 + 1, var11 + 1, 16, 16);
                    }
                }
            }
        }
    }

    @Override
    protected int ㅤࣦࣵࣥ(int var1, int var2) {
        int var3 = (var1 - 2 - 4) / 18;
        var2 /= 18;
        if (var1 >= 6 && var3 < 12) {
            return (var1 = var2 * 12 + var3) < this.ㅤࣣࣻ࣬.size() ? var1 : -1;
        } else {
            return -1;
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        if (var2 == 0) {
            this.ㅤ࣮࣭ࣺ(var1);
        }
    }

    @Override
    protected ItemStack ㅤࣦࣵࣥ(int var1, List<Component> var2) {
        if (var1 >= 0 && var1 < this.ㅤࣣࣻ࣬.size()) {
            ItemStack var3 = (ItemStack)this.ㅤࣣࣻ࣬.get(var1);
            var2.add(var3.getHoverName());
            var2.add(Component.literal(BuiltInRegistries.ITEM.getKey(var3.getItem()).toString()).withStyle(ChatFormatting.DARK_GRAY));
            return var3;
        } else {
            return ItemStack.EMPTY;
        }
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (var1 == 256) {
            return false;
        }

        if (var1 != 257 && var1 != 335) {
            if (var1 == 258) {
                this.ㅤࣦࣵࣥ((byte)((this.ㅤࣩࣨࣴ + 1) % ㅤࣰࣶࣷ.length));
                return true;
            } else {
                this.ㅤ࣯࣫ࣼ.keyPressed(var1, var2, var3);
                return true;
            }
        } else {
            if (this.ㅤࣶࣻࣧ != null && this.ㅤ࣮࣮ࣷ.isBlank()) {
                this.ㅤ࣫ࣼࣴ();
            } else if (this.ㅤࣱࣾࣧ()) {
                this.ㅤ࣮࣭ࣺ(0);
                if (this.ㅤࣶࣻࣧ != null) {
                    this.ㅤ࣯࣫ࣼ.setValue("");
                }
            }

            return true;
        }
    }

    public boolean charTyped(char var1, int var2) {
        this.ㅤ࣯࣫ࣼ.charTyped(var1, var2);
        return true;
    }
}
