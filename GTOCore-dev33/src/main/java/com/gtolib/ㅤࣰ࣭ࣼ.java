package com.gtolib;

import com.google.gson.JsonObject;
import com.gtolib.quest.client.book.QuestBookStyle;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣰ࣭ࣼ {
    private static final double ㅤࣦࣵࣥ = 0.15;
    private final boolean ㅤࣺ࣬ࣾ;
    private final int ㅤ࣮࣭ࣺ;
    private final int ㅤࣦࣨࣻ;
    private final int ㅤ࣯ࣴ࣪;
    private final int ㅤࣱࣳࣥ;
    private final int ㅤࣥࣼࣷ;
    private final int ㅤࣹࣳࣷ;
    private final int ㅤࣲ࣯ࣣ;
    private final int ㅤࣲࣦࣻ;
    private final int ㅤ࣭ࣤࣳ;
    private final int ㅤࣰࣥࣳ;
    private final int ㅤ࣭ࣩࣶ;
    private final int ㅤࣹࣦ࣪;
    private final int ㅤࣲࣶࣥ;
    private final int ㅤࣩࣴࣻ;
    private final int ㅤ࣮ࣽࣨ;
    private final Int2IntOpenHashMap ㅤࣹ࣪ࣵ = new Int2IntOpenHashMap();
    private final int ㅤ࣫ࣼࣴ;
    private final int ㅤࣱࣾࣧ;
    private final int ㅤࣰࣶࣷ;
    private final int ㅤࣩ࣭ࣨ;
    private final int ㅤ࣬ࣾࣨ;
    private final int ㅤࣲ࣮ࣤ;
    private final int ㅤࣶࣵࣤ;
    private final int ㅤࣲࣦࣵ;
    private final int ㅤࣶࣾࣷ;
    private final int ㅤ࣬ࣻࣤ;
    private final int ㅤࣶࣻࣧ;
    private final int ㅤࣳࣥࣸ;
    private final int ㅤࣺ࣪ࣼ;
    private final int ㅤࣶࣹࣳ;
    private final int ㅤ࣯࣫ࣼ;
    private final int ㅤࣣࣻ࣬;
    private final int ㅤࣩࣨࣴ;
    private final int ㅤ࣮࣮ࣷ;
    private final int ㅤࣲࣹ࣬;
    private final int ㅤࣾࣼࣼ;
    private final int ㅤ࣮ࣩࣳ;
    private final int ㅤࣥࣨࣻ;
    private final int ㅤ࣯ࣸࣨ;
    private final int ㅤࣼࣨࣽ;
    private final int ㅤࣣࣸࣴ;
    private final int ㅤࣦࣻࣧ;
    private final int ㅤࣲ࣮࣭;
    private final int ㅤࣧࣼࣤ;
    private final int ㅤࣰࣹࣳ;
    private final int ㅤࣲࣺ࣬;
    private final int ㅤࣰࣱࣽ;
    private final int ㅤ࣪ࣴ࣪;
    private final int ㅤࣲࣵࣴ;
    private final int ㅤࣰࣦࣸ;
    private final int ㅤࣣࣾࣤ;
    private final int ㅤࣶࣶ࣫;
    private final int ㅤࣴ࣫ࣧ;
    private final int ㅤ࣭ࣺࣧ;

    public ㅤࣰ࣭ࣼ(JsonObject var1, boolean var2) {
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(var1, var2, "detail_outline", -16052977, -16777216);
        this.ㅤࣱࣾࣧ = ㅤࣦࣵࣥ(var1, var2, "detail_bevel_light", -11906468, -1);
        this.ㅤࣰࣶࣷ = ㅤࣦࣵࣥ(var1, var2, "detail_bevel_dark", -15394789, -11184811);
        this.ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ(var1, var2, "detail_fill", -14473428, -3750202);
        this.ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ(var1, var2, "detail_title_fill", -13881033, -4934476);
        this.ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ(var1, var2, "detail_title_line", -12959672, -7631989);
        this.ㅤࣶࣵࣤ = ㅤࣦࣵࣥ(var1, var2, "detail_groove_dark", -15855597, -7631989);
        this.ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(var1, var2, "detail_groove_light", -13354430, -1);
        this.ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(var1, var2, "detail_shadow", -2147483648, 1342177280);
        this.ㅤ࣬ࣻࣤ = ㅤࣦࣵࣥ(var1, var2, "popup_dim", -1072688361, 1610612736);
        this.ㅤࣶࣻࣧ = ㅤࣦࣵࣥ(var1, var2, "detail_tasks_header", -9451265, -14721112);
        this.ㅤࣳࣥࣸ = ㅤࣦࣵࣥ(var1, var2, "detail_empty_text", -6250336, -9539986);
        this.ㅤࣺ࣪ࣼ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "detail_count_text", -1);
        this.ㅤࣶࣹࣳ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "detail_count_done", -11141291);
        this.ㅤ࣯࣫ࣼ = ㅤࣦࣵࣥ(var1, var2, "detail_claimable_text", -43691, -5234656);
        this.ㅤࣣࣻ࣬ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "claim_fill", -7710190);
        this.ㅤࣩࣨࣴ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "claim_light", -3564998);
        this.ㅤ࣮࣮ࣷ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "claim_dark", -11915768);
        this.ㅤࣲࣹ࣬ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "claim_hover", -6264296);
        this.ㅤࣾࣼࣼ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "claim_text", -1);
        this.ㅤ࣮ࣩࣳ = ㅤࣦࣵࣥ(var1, var2, "claim_off_fill", -12959931, -5723992);
        this.ㅤࣥࣨࣻ = ㅤࣦࣵࣥ(var1, var2, "claim_off_light", -11512227, -2434342);
        this.ㅤ࣯ࣸࣨ = ㅤࣦࣵࣥ(var1, var2, "claim_off_dark", -14407893, -9539986);
        this.ㅤࣼࣨࣽ = ㅤࣦࣵࣥ(var1, var2, "claim_off_text", -7696234, -10855846);
        this.ㅤࣣࣸࣴ = ㅤࣦࣵࣥ(var1, var2, "button_disabled", -10854554, -6645094);
        this.ㅤࣦࣻࣧ = ㅤࣦࣵࣥ(var1, var2, "nav_glyph", -2039584, -12566464);
        this.ㅤࣲ࣮࣭ = ㅤࣦࣵࣥ(var1, var2, "nav_glyph_hover", -1, -16777216);
        this.ㅤࣧࣼࣤ = ㅤࣦࣵࣥ(var1, var2, "task_checkbox", -7631989, -11184811);
        this.ㅤࣰࣹࣳ = ㅤࣦࣵࣥ(var1, var2, "needs_name", -2039584, -14671840);
        this.ㅤࣲࣺ࣬ = ㅤࣦࣵࣥ(var1, var2, "scroll_track", -15855597, -5723992);
        this.ㅤࣰࣱࣽ = ㅤࣦࣵࣥ(var1, var2, "scroll_thumb", -7695200, -9539986);
        this.ㅤ࣪ࣴ࣪ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "tooltip_subtitle", -6250336);
        this.ㅤࣲࣵࣴ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "tooltip_hint", -8355712);
        this.ㅤࣰࣦࣸ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "hud_fill", -1072688104);
        this.ㅤࣣࣾࣤ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "hud_border", -12959158);
        this.ㅤࣶࣶ࣫ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "hud_text", -1);
        this.ㅤࣴ࣫ࣧ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "hud_text_secondary", -5592406);
        this.ㅤ࣭ࣺࣧ = QuestBookStyle.ㅤࣦࣵࣥ(var1, "hud_done", -11141291);
        this.ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ(var1, var2, "text", -1644826, -14671840);
        this.ㅤࣦࣨࣻ = ㅤࣦࣵࣥ(var1, var2, "text_secondary", -6642773, -12566464);
        this.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(var1, var2, "text_disabled", -10722197, -8750470);
        this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(var1, var2, "link", -8402689, -14787928);
        this.ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(var1, var2, "hover_fill", 687865855, 469762048);
        this.ㅤࣹࣳࣷ = ㅤࣦࣵࣥ(var1, var2, "slot_fill", -15460324, -7631989);
        this.ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(var1, var2, "slot_shadow", -16052976, -13158601);
        this.ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(var1, var2, "slot_highlight", -12959158, -1);
        this.ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(var1, var2, "rewards_header", -22016, -6268416);
        this.ㅤࣰࣥࣳ = ㅤࣦࣵࣥ(var1, var2, "chapter_selected_fill", -13353914, -5723992);
        this.ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ(var1, var2, "chapter_selected_bar", -2052032, -5211632);
        this.ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ(var1, var2, "line_requires", -865972, -26081);
        this.ㅤࣲࣶࣥ = ㅤࣦࣵࣥ(var1, var2, "search_match", 788529151, 1358946406);
        this.ㅤࣩࣴࣻ = ㅤࣦࣵࣥ(var1, var2, "search_chapter", -7696231, -10855846);
        this.ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(var1, var2, "search_match_underline", -16384, -5211632);
    }

    private static int ㅤࣦࣵࣥ(JsonObject var0, boolean var1, String var2, int var3, int var4) {
        return var1 ? QuestBookStyle.ㅤࣦࣵࣥ(var0, var2, var3) : QuestBookStyle.ㅤࣦࣵࣥ(var0, var2 + "_light", var4);
    }

    public static ㅤࣰ࣭ࣼ ㅤࣦࣵࣥ() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣺ࣬ࣾ();
    }

    public static ㅤࣰ࣭ࣼ ㅤࣺ࣬ࣾ() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣦࣵࣥ(true);
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public int ㅤࣦࣵࣥ(int var1) {
        if (this.ㅤࣺ࣬ࣾ) {
            return var1;
        }

        int var2 = var1 & 16777215;
        int var3;
        if ((var3 = this.ㅤࣹ࣪ࣵ.getOrDefault(var2, -1)) == -1) {
            var3 = this.ㅤࣺ࣬ࣾ(var2);
            this.ㅤࣹ࣪ࣵ.put(var2, var3);
        }

        return var1 & 0xFF000000 | var3;
    }

    private int ㅤࣺ࣬ࣾ(int var1) {
        int var2 = var1 >> 16 & 0xFF;
        int var3 = var1 >> 8 & 0xFF;
        int var4 = var1 & 0xFF;
        double var5;
        if ((var5 = ㅤࣦࣵࣥ(var2, var3, var4)) <= 0.15) {
            return var1;
        }

        if (Math.max(var2, Math.max(var3, var4)) - Math.min(var2, Math.min(var3, var4)) < 24) {
            return this.ㅤ࣮࣭ࣺ & 16777215;
        }

        double var7 = Math.pow(0.15 / var5, 0.45454545454545453);
        return (int)(var2 * var7) << 16 | (int)(var3 * var7) << 8 | (int)(var4 * var7);
    }

    private static double ㅤࣦࣵࣥ(int var0, int var1, int var2) {
        return 0.2126 * ㅤ࣮࣭ࣺ(var0) + 0.7152 * ㅤ࣮࣭ࣺ(var1) + 0.0722 * ㅤ࣮࣭ࣺ(var2);
    }

    private static double ㅤ࣮࣭ࣺ(int var0) {
        double var1;
        return (var1 = var0 / 255.0) <= 0.04045 ? var1 / 12.92 : Math.pow((var1 + 0.055) / 1.055, 2.4);
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ;
    }

    public int ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public int ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ;
    }

    public int ㅤࣹࣳࣷ() {
        return this.ㅤࣥࣼࣷ;
    }

    public int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣹࣳࣷ;
    }

    public int ㅤࣲࣦࣻ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣲࣦࣻ;
    }

    public int ㅤࣰࣥࣳ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public int ㅤ࣭ࣩࣶ() {
        return this.ㅤࣰࣥࣳ;
    }

    public int ㅤࣹࣦ࣪() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public int ㅤࣲࣶࣥ() {
        return this.ㅤࣹࣦ࣪;
    }

    public int ㅤࣩࣴࣻ() {
        return this.ㅤࣲࣶࣥ;
    }

    public int ㅤ࣮ࣽࣨ() {
        return this.ㅤࣩࣴࣻ;
    }

    public int ㅤࣹ࣪ࣵ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public int ㅤ࣫ࣼࣴ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    public int ㅤࣱࣾࣧ() {
        return this.ㅤࣱࣾࣧ;
    }

    public int ㅤࣰࣶࣷ() {
        return this.ㅤࣰࣶࣷ;
    }

    public int ㅤࣩ࣭ࣨ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    public int ㅤ࣬ࣾࣨ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    public int ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    public int ㅤࣶࣵࣤ() {
        return this.ㅤࣶࣵࣤ;
    }

    public int ㅤࣲࣦࣵ() {
        return this.ㅤࣲࣦࣵ;
    }

    public int ㅤࣶࣾࣷ() {
        return this.ㅤࣶࣾࣷ;
    }

    public int ㅤ࣬ࣻࣤ() {
        return this.ㅤ࣬ࣻࣤ;
    }

    public int ㅤࣶࣻࣧ() {
        return this.ㅤࣶࣻࣧ;
    }

    public int ㅤࣳࣥࣸ() {
        return this.ㅤࣳࣥࣸ;
    }

    public int ㅤࣺ࣪ࣼ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    public int ㅤࣶࣹࣳ() {
        return this.ㅤࣶࣹࣳ;
    }

    public int ㅤ࣯࣫ࣼ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    public int ㅤࣣࣻ࣬() {
        return this.ㅤࣣࣻ࣬;
    }

    public int ㅤࣩࣨࣴ() {
        return this.ㅤࣩࣨࣴ;
    }

    public int ㅤ࣮࣮ࣷ() {
        return this.ㅤ࣮࣮ࣷ;
    }

    public int ㅤࣲࣹ࣬() {
        return this.ㅤࣲࣹ࣬;
    }

    public int ㅤࣾࣼࣼ() {
        return this.ㅤࣾࣼࣼ;
    }

    public int ㅤ࣮ࣩࣳ() {
        return this.ㅤ࣮ࣩࣳ;
    }

    public int ㅤࣥࣨࣻ() {
        return this.ㅤࣥࣨࣻ;
    }

    public int ㅤ࣯ࣸࣨ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    public int ㅤࣼࣨࣽ() {
        return this.ㅤࣼࣨࣽ;
    }

    public int ㅤࣣࣸࣴ() {
        return this.ㅤࣣࣸࣴ;
    }

    public int ㅤࣦࣻࣧ() {
        return this.ㅤࣦࣻࣧ;
    }

    public int ㅤࣲ࣮࣭() {
        return this.ㅤࣲ࣮࣭;
    }

    public int ㅤࣧࣼࣤ() {
        return this.ㅤࣧࣼࣤ;
    }

    public int ㅤࣰࣹࣳ() {
        return this.ㅤࣰࣹࣳ;
    }

    public int ㅤࣲࣺ࣬() {
        return this.ㅤࣲࣺ࣬;
    }

    public int ㅤࣰࣱࣽ() {
        return this.ㅤࣰࣱࣽ;
    }

    public int ㅤ࣪ࣴ࣪() {
        return this.ㅤ࣪ࣴ࣪;
    }

    public int ㅤࣲࣵࣴ() {
        return this.ㅤࣲࣵࣴ;
    }

    public int ㅤࣰࣦࣸ() {
        return this.ㅤࣰࣦࣸ;
    }

    public int ㅤࣣࣾࣤ() {
        return this.ㅤࣣࣾࣤ;
    }

    public int ㅤࣶࣶ࣫() {
        return this.ㅤࣶࣶ࣫;
    }

    public int ㅤࣴ࣫ࣧ() {
        return this.ㅤࣴ࣫ࣧ;
    }

    public int ㅤ࣭ࣺࣧ() {
        return this.ㅤ࣭ࣺࣧ;
    }
}
