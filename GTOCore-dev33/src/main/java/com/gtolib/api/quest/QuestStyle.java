package com.gtolib.api.quest;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.ㅤࣱࣺࣹ;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

public final class QuestStyle implements ㅤࣱࣺࣹ {
    public static final QuestStyle ㅤࣦࣵࣥ = ㅤࣦࣵࣥ(ChatFormatting.BLACK);
    public static final QuestStyle ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ(ChatFormatting.DARK_BLUE);
    public static final QuestStyle ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ(ChatFormatting.DARK_GREEN);
    public static final QuestStyle ㅤࣦࣨࣻ = ㅤࣦࣵࣥ(ChatFormatting.DARK_AQUA);
    public static final QuestStyle ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(ChatFormatting.DARK_RED);
    public static final QuestStyle DARK_PURPLE = ㅤࣦࣵࣥ(ChatFormatting.DARK_PURPLE);
    public static final QuestStyle ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(ChatFormatting.GOLD);
    public static final QuestStyle ㅤࣹࣳࣷ = ㅤࣦࣵࣥ(ChatFormatting.GRAY);
    public static final QuestStyle ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(ChatFormatting.DARK_GRAY);
    public static final QuestStyle ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(ChatFormatting.BLUE);
    public static final QuestStyle GREEN = ㅤࣦࣵࣥ(ChatFormatting.GREEN);
    public static final QuestStyle ㅤࣰࣥࣳ = ㅤࣦࣵࣥ(ChatFormatting.AQUA);
    public static final QuestStyle ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ(ChatFormatting.RED);
    public static final QuestStyle ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ(ChatFormatting.LIGHT_PURPLE);
    public static final QuestStyle YELLOW = ㅤࣦࣵࣥ(ChatFormatting.YELLOW);
    public static final QuestStyle ㅤࣩࣴࣻ = ㅤࣦࣵࣥ(ChatFormatting.WHITE);
    public static final QuestStyle ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(ChatFormatting.BOLD);
    public static final QuestStyle ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ(ChatFormatting.ITALIC);
    public static final QuestStyle ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(ChatFormatting.UNDERLINE);
    public static final QuestStyle ㅤࣱࣾࣧ = ㅤࣦࣵࣥ(ChatFormatting.STRIKETHROUGH);
    public static final QuestStyle ㅤࣰࣶࣷ = ㅤࣦࣵࣥ(ChatFormatting.OBFUSCATED);
    public static final QuestStyle ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ(0);
    public static final QuestStyle ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ(1);
    public static final QuestStyle ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ(2);
    public static final QuestStyle ㅤࣶࣵࣤ = ㅤࣦࣵࣥ(3);
    public static final QuestStyle ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(4);
    public static final QuestStyle ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(5);
    public static final QuestStyle ㅤ࣬ࣻࣤ = ㅤࣦࣵࣥ(6);
    public static final QuestStyle ㅤࣶࣻࣧ = ㅤࣦࣵࣥ(7);
    public static final QuestStyle ㅤࣳࣥࣸ = ㅤࣦࣵࣥ(8);
    public static final QuestStyle ㅤࣺ࣪ࣼ = ㅤࣦࣵࣥ(9);
    public static final QuestStyle ㅤࣶࣹࣳ = ㅤࣦࣵࣥ(10);
    public static final QuestStyle ㅤ࣯࣫ࣼ = ㅤࣦࣵࣥ(11);
    public static final QuestStyle ㅤࣣࣻ࣬ = ㅤࣦࣵࣥ(12);
    public static final QuestStyle ㅤࣩࣨࣴ = ㅤࣦࣵࣥ(13);
    public static final QuestStyle ㅤ࣮࣮ࣷ = ㅤࣦࣵࣥ(14);
    private final Style ㅤࣲࣹ࣬;
    @Nullable
    private final Quest ㅤࣾࣼࣼ;
    @Nullable
    private final String ㅤ࣮ࣩࣳ;

    private QuestStyle(Style var1, @Nullable Quest var2, @Nullable String var3) {
        this.ㅤࣲࣹ࣬ = var1;
        this.ㅤࣾࣼࣼ = var2;
        this.ㅤ࣮ࣩࣳ = var3;
    }

    private static QuestStyle ㅤࣦࣵࣥ(ChatFormatting var0) {
        return new QuestStyle(Style.EMPTY.applyFormat(var0), null, null);
    }

    public static QuestStyle ㅤࣦࣵࣥ(int var0) {
        String var4 = GTValues.VNF[var0];
        Style var1 = Style.EMPTY;

        for (byte var2 = 0; var2 + 1 < var4.length() && var4.charAt(var2) == 167; var2 += 2) {
            ChatFormatting var3;
            if ((var3 = ChatFormatting.getByCode(var4.charAt(var2 + 1))) != null) {
                var1 = var1.applyFormat(var3);
            }
        }

        return new QuestStyle(var1, null, null);
    }

    public static QuestStyle ㅤࣺ࣬ࣾ(int var0) {
        return new QuestStyle(Style.EMPTY.withColor(TextColor.fromRgb(var0)), null, null);
    }

    public static QuestStyle ㅤࣦࣵࣥ(Quest var0) {
        return new QuestStyle(Style.EMPTY, var0, null);
    }

    public static QuestStyle ㅤࣦࣵࣥ(String var0) {
        return new QuestStyle(Style.EMPTY, null, var0);
    }

    public static QuestRef ㅤࣦࣵࣥ(ItemLike var0) {
        return QuestRef.ㅤࣦࣵࣥ(var0);
    }

    public static QuestRef ㅤࣦࣵࣥ(TagPrefix var0, Material var1) {
        return QuestRef.ㅤࣦࣵࣥ(var0, var1);
    }

    public static QuestRef ㅤࣦࣵࣥ(TagKey<Item> var0) {
        return QuestRef.ㅤࣦࣵࣥ(var0);
    }

    public static QuestRef ㅤࣦࣵࣥ(Fluid var0) {
        return QuestRef.ㅤࣦࣵࣥ(var0);
    }

    public static QuestRef ㅤࣦࣵࣥ(Material var0) {
        return QuestRef.ㅤࣦࣵࣥ(var0);
    }

    public static QuestRef ㅤࣺ࣬ࣾ(TagKey<Fluid> var0) {
        return QuestRef.ㅤࣺ࣬ࣾ(var0);
    }

    public QuestStyle ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ(ChatFormatting.BOLD);
    }

    public QuestStyle ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ(ChatFormatting.ITALIC);
    }

    public QuestStyle ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ(ChatFormatting.UNDERLINE);
    }

    public QuestStyle ㅤ࣯ࣴ࣪() {
        return this.ㅤࣺ࣬ࣾ(ChatFormatting.STRIKETHROUGH);
    }

    public QuestStyle ㅤࣱࣳࣥ() {
        return this.ㅤࣺ࣬ࣾ(ChatFormatting.OBFUSCATED);
    }

    private QuestStyle ㅤࣺ࣬ࣾ(ChatFormatting var1) {
        return new QuestStyle(this.ㅤࣲࣹ࣬.applyFormat(var1), this.ㅤࣾࣼࣼ, this.ㅤ࣮ࣩࣳ);
    }

    @Override
    public Style ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣹ࣬;
    }

    @Nullable
    public Quest ㅤࣥࣼࣷ() {
        return this.ㅤࣾࣼࣼ;
    }

    @Nullable
    public String ㅤࣹࣳࣷ() {
        return this.ㅤ࣮ࣩࣳ;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣾࣼࣼ != null || this.ㅤ࣮ࣩࣳ != null;
    }
}
