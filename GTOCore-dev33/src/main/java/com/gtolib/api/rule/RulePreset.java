package com.gtolib.api.rule;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public enum RulePreset {
    EASY("easy", "Easy", "gtocore.rule.preset.easy", "selectWorld.gto_difficulty.tooltip.easy", ChatFormatting.GREEN, ChatFormatting.DARK_AQUA),
    NORMAL("normal", "Normal", "gtocore.rule.preset.normal", "selectWorld.gto_difficulty.tooltip.normal", ChatFormatting.YELLOW, ChatFormatting.GREEN),
    EXPERT("expert", "Expert", "gtocore.rule.preset.expert", "selectWorld.gto_difficulty.tooltip.expert", ChatFormatting.LIGHT_PURPLE, ChatFormatting.RED),
    CUSTOM("custom", "Custom", "gtocore.rule.custom", "selectWorld.gto_difficulty.tooltip.custom", ChatFormatting.GOLD, ChatFormatting.GOLD);

    public static final RulePreset[] TIERS = new RulePreset[]{EASY, NORMAL, EXPERT};
    public static final StreamCodec<FriendlyByteBuf, RulePreset> CODEC = new StreamCodec<FriendlyByteBuf, RulePreset>() {
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, RulePreset var2) {
            var1.writeByte(var2.ordinal());
        }

        public RulePreset ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            byte var2;
            if ((var2 = var1.readByte()) >= 0 && var2 < RulePreset.VALUES.length) {
                return RulePreset.VALUES[var2];
            } else {
                throw new IllegalArgumentException("Unknown rule preset " + var2);
            }
        }
    };
    public static final RulePreset[] VALUES = values();
    public final String id;
    public final String englishName;
    public final String nameKey;
    public final String descriptionKey;
    public final ChatFormatting color;
    public final ChatFormatting tooltipColor;

    RulePreset(String var3, String var4, String var5, String var6, ChatFormatting var7, ChatFormatting var8) {
        this.id = var3;
        this.englishName = var4;
        this.nameKey = var5;
        this.descriptionKey = var6;
        this.color = var7;
        this.tooltipColor = var8;
    }

    public boolean ㅤࣦࣵࣥ() {
        return this == CUSTOM;
    }

    public RulePreset ㅤࣺ࣬ࣾ() {
        return this == CUSTOM ? NORMAL : this;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ().ordinal() + 1;
    }

    public RulePreset ㅤࣦࣨࣻ() {
        return VALUES[(this.ordinal() + 1) % VALUES.length];
    }

    public MutableComponent ㅤ࣯ࣴ࣪() {
        return Component.translatable(this.nameKey);
    }

    public MutableComponent ㅤࣱࣳࣥ() {
        return Component.translatable("gtocore.rule.tag", new Object[]{this.ㅤ࣯ࣴ࣪()}).withStyle(this.color);
    }

    public static MutableComponent ㅤࣥࣼࣷ() {
        return Component.translatable("gtocore.rule.tag", new Object[]{Component.translatable("gtocore.rule.preset.common")});
    }

    public static MutableComponent tagOfLevel(int var0) {
        RulePreset var1;
        return (var1 = ㅤࣺ࣬ࣾ(var0)) == null ? ㅤࣥࣼࣷ() : var1.ㅤࣱࣳࣥ();
    }

    @Nullable
    public static RulePreset ㅤࣺ࣬ࣾ(int var0) {
        return var0 > 0 && var0 <= TIERS.length ? TIERS[var0 - 1] : null;
    }

    @Nullable
    public static RulePreset byId(String var0) {
        RulePreset[] var1 = VALUES;
        int var2 = VALUES.length;

        for (int var3 = 0; var3 < var2; var3++) {
            RulePreset var4;
            if ((var4 = var1[var3]).id.equalsIgnoreCase(var0) || var4.englishName.equalsIgnoreCase(var0)) {
                return var4;
            }
        }

        return null;
    }
}
