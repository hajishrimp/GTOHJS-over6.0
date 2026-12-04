package com.gtolib.quest.client.book;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣴࣻࣵ;
import com.gtolib.ㅤ࣭ࣻࣤ;
import com.gtolib.ㅤࣰ࣭ࣼ;
import com.gtolib.ㅤࣶࣾࣾ;
import java.io.BufferedReader;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class QuestBookStyle {
    public static final ResourceLocation ㅤࣦࣵࣥ = GTOCore.id("ui/questbook.json");
    private static final Gson ㅤ࣮࣭ࣺ = new Gson();
    private static volatile QuestBookStyle ㅤࣦࣨࣻ = ㅤࣰ࣯ࣤ();
    public static final SimplePreparableReloadListener<Void> RELOAD_LISTENER = new SimplePreparableReloadListener<Void>() {
        protected Void ㅤࣦࣵࣥ(ResourceManager var1, ProfilerFiller var2) {
            return null;
        }

        protected void ㅤࣦࣵࣥ(Void var1, ResourceManager var2, ProfilerFiller var3) {
            QuestBookStyle.ㅤࣦࣵࣥ(var2);
            ㅤࣴࣻࣵ.ㅤࣦࣨࣻ();
            ㅤ࣭ࣻࣤ.ㅤࣦࣵࣥ();
            ㅤࣶࣾࣾ.ㅤࣦࣵࣥ();
            QuestIconRenderer.clearCaches();
        }
    };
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
    private final int ㅤࣹ࣪ࣵ;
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
    private final int ㅤࣱࣲࣼ;
    private final int ㅤࣲ࣭࣫;
    private final int ㅤࣹࣴࣼ;
    private final int ㅤࣦ࣯࣫;
    private final int ㅤ࣭ࣵࣥ;
    private final int ㅤࣴࣽࣽ;
    private final int ㅤࣹࣸࣾ;
    private final int ㅤ࣭࣫࣫;
    private final int ㅤࣹࣷ࣪;
    private final int ㅤࣲࣦࣨ;
    private final int ㅤࣺࣦࣦ;
    private final int ㅤ࣬ࣨࣥ;
    private final int ㅤ࣮ࣸࣥ;
    private final int ㅤ࣮ࣦࣦ;
    private final int ㅤࣽࣾࣴ;
    private final double ㅤ࣯ࣻࣽ;
    private final double ㅤࣩࣹࣴ;
    private final double ㅤࣰ࣮ࣷ;
    private final double ㅤ࣮ࣶࣹ;
    private final double ㅤࣰ࣪࣫;
    private final double ㅤࣩࣩࣦ;
    private final double ㅤࣲ࣯ࣻ;
    private final double ㅤࣰࣨ࣪;
    private final double ㅤࣲࣴࣷ;
    private final double ㅤ࣫ࣻࣥ;
    private final int ㅤࣹࣸࣸ;
    private final int ㅤࣩࣷࣤ;
    private final double ㅤࣺ࣯ࣤ;
    private final double ㅤࣱ࣭ࣻ;
    private final double ㅤࣱࣶࣳ;
    private final double ㅤࣺࣴࣽ;
    private final double ㅤ࣫ࣸࣽ;
    private final double ㅤࣵࣽࣴ;
    private final double ㅤࣰࣹࣤ;
    private final double ㅤࣲ࣮ࣥ;
    private final double ㅤࣶ࣬ࣽ;
    private final double ㅤࣲࣩࣶ;
    private final double ㅤࣹࣼࣵ;
    private final double ㅤࣻࣵࣷ;
    private final double ㅤࣧࣥࣷ;
    private final double ㅤࣦ࣭ࣸ;
    private final double ㅤࣩࣾࣸ;
    private final double ㅤࣴࣳࣧ;
    private final double ㅤࣺࣹࣵ;
    private final double ㅤࣦࣥ࣬;
    private final int ㅤࣣࣵࣤ;
    private final double ㅤࣶ࣮࣫;
    private final double ㅤࣻࣳࣨ;
    private final double ㅤࣦ࣮ࣸ;
    private final double ㅤࣺࣾ࣬;
    private final double ㅤ࣮ࣣࣾ;
    private final double ㅤ࣭ࣼ࣫;
    private final double ㅤ࣭ࣴࣻ;
    private final double ㅤࣣࣷ࣬;
    private final double ㅤࣣ࣮ࣾ;
    private final double ㅤ࣮ࣦࣸ;
    private final double ㅤ࣯ࣳࣵ;
    private final double ㅤࣦࣩࣷ;
    private final double ㅤࣩ࣫ࣳ;
    private final double ㅤࣩࣧࣨ;
    private final int ㅤࣣࣥࣷ;
    private final double ㅤࣣࣩࣸ;
    private final int ㅤࣰࣦ࣪;
    private final int ㅤ࣯࣮ࣼ;
    private final int ㅤࣥࣽࣧ;
    private final double ㅤࣹࣹ࣬;
    private final double ㅤࣹࣴࣽ;
    private final int ㅤࣶࣽࣽ;
    private final int ㅤࣩࣦࣧ;
    private final int ㅤ࣭ࣻࣻ;
    private final int ㅤࣶࣶࣧ;
    private final int ㅤ࣭࣫ࣸ;
    private final int ㅤࣣࣸࣳ;
    private final int ㅤࣹࣼࣻ;
    private final int ㅤ࣯ࣥ࣪;
    private final int ㅤࣩࣶࣷ;
    private final int ㅤࣺࣸࣥ;
    private final int ㅤ࣮ࣹࣴ;
    private final double ㅤ࣭ࣥࣽ;
    private final double ㅤࣹࣺ࣬;
    private final double ㅤࣩࣺ࣮;
    private final int ㅤࣣࣸࣥ;
    private final int ㅤࣵ࣫ࣷ;
    private final int ㅤࣩࣣࣽ;
    private final int ㅤࣤࣽࣤ;
    private final double ㅤ࣯ࣶ࣮;
    private final int ㅤࣣࣹ࣬;
    private final double ㅤࣲ࣭࣮;
    private final double ㅤࣰࣹࣽ;
    private final int ㅤࣧ࣬࣬;
    private final int ㅤࣽࣴ࣫;
    private final double ㅤࣲ࣬ࣳ;
    private final double ㅤࣦ࣮࣪;
    private final double ㅤࣩࣸࣸ;
    private final int ㅤࣧ࣪ࣴ;
    private final int ㅤ࣯ࣳࣳ;
    private final int ㅤࣦࣵࣸ;
    private final int ㅤࣰࣲࣲ;
    private final int ㅤࣦࣾࣽ;
    private final int ㅤࣦࣩࣽ;
    private final int ㅤࣷࣳࣵ;
    private final int ㅤࣣࣵࣥ;
    private final int ㅤࣵ࣬ࣳ;
    private final int ㅤ࣪ࣵࣻ;
    private final int ㅤ࣯ࣶࣴ;
    private final int ㅤࣺࣶࣻ;
    private final int ㅤࣱ࣭ࣣ;
    private final int ㅤࣻࣧࣧ;
    private final int ㅤ࣭ࣾࣷ;
    private final int ㅤࣦࣻࣾ;
    private final int ㅤࣲ࣮ࣺ;
    private final int ㅤࣧࣴࣧ;
    private final int ㅤࣰ࣯ࣤ;
    private final int ㅤࣰࣲࣸ;
    private final int ㅤࣲࣶࣷ;
    private final int ㅤࣸࣧࣨ;
    private final int ㅤࣰࣺࣼ;
    private final int ㅤࣹࣴࣥ;
    private final ResourceLocation ㅤࣲ࣫ࣧ;
    private final ResourceLocation ㅤࣦࣼࣼ;
    private final ㅤࣰ࣭ࣼ ㅤ࣮ࣦ࣫;
    private final ㅤࣰ࣭ࣼ ㅤࣩࣧࣧ;
    private final QuestBookStyle.ㅤࣩࣸࣻ ㅤࣸ࣫ࣼ;
    private final QuestBookStyle.ㅤࣩࣸࣻ ㅤࣦࣩࣧ;

    private QuestBookStyle(JsonObject var1) {
        this.ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(var1, "canvas_fill", -15460581);
        this.ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(var1, "grid_line", -14934237);
        this.ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(var1, "grid_accent", -14407893);
        this.ㅤࣹࣳࣷ = ㅤࣦࣵࣥ(var1, "panel_fill", -14999772);
        this.ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(var1, "panel_outline", -12959158);
        this.ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(var1, "panel_bevel_light", -13880776);
        this.ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(var1, "panel_bevel_dark", -15723753);
        this.ㅤࣰࣥࣳ = ㅤࣦࣵࣥ(var1, "text", -1644826);
        this.ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ(var1, "text_secondary", -6642773);
        this.ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ(var1, "text_disabled", -10722197);
        this.ㅤࣲࣶࣥ = ㅤࣦࣵࣥ(var1, "link", -8402689);
        this.ㅤࣩࣴࣻ = ㅤࣦࣵࣥ(var1, "selection_outline", -1);
        this.ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ(var1, "hover_fill", 687865855);
        this.ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ(var1, "dim_overlay", -1608507360);
        this.ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ(var1, "separator", -12959672);
        this.ㅤࣱࣾࣧ = ㅤࣦࣵࣥ(var1, "slot_fill", -15460324);
        this.ㅤࣰࣶࣷ = ㅤࣦࣵࣥ(var1, "slot_shadow", -16052976);
        this.ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ(var1, "slot_highlight", -12959158);
        this.ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ(var1, "rewards_header", -22016);
        this.ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ(var1, "badge_alert", -2081732);
        this.ㅤࣶࣵࣤ = ㅤࣦࣵࣥ(var1, "badge_check", -9906576);
        this.ㅤࣲࣦࣵ = ㅤࣦࣵࣥ(var1, "badge_check_dim", -7696234);
        this.ㅤࣶࣾࣷ = ㅤࣦࣵࣥ(var1, "badge_pin", -22016);
        this.ㅤ࣬ࣻࣤ = ㅤࣦࣵࣥ(var1, "badge_lock", -6642773);
        this.ㅤࣶࣻࣧ = ㅤࣦࣵࣥ(var1, "badge_text", -1);
        this.ㅤࣳࣥࣸ = ㅤࣦࣵࣥ(var1, "badge_check_plate", -652600031);
        this.ㅤࣺ࣪ࣼ = ㅤࣦࣵࣥ(var1, "glyph_outline", -14802394);
        this.ㅤࣺࣦࣦ = ㅤࣦࣵࣥ(var1, "badge_outline", -15855597);
        this.ㅤࣶ࣮࣫ = ㅤࣦࣵࣥ(var1, "badge_outline_px", 1.0, 0.0, 8.0);
        this.ㅤࣶࣹࣳ = ㅤࣦࣵࣥ(var1, "button_fill", -14012362);
        this.ㅤ࣯࣫ࣼ = ㅤࣦࣵࣥ(var1, "button_hover", -13222331);
        this.ㅤࣣࣻ࣬ = ㅤࣦࣵࣥ(var1, "button_pressed", -14802136);
        this.ㅤࣩࣨࣴ = ㅤࣦࣵࣥ(var1, "button_text", -1644826);
        this.ㅤ࣮࣮ࣷ = ㅤࣦࣵࣥ(var1, "progress_track", -15723753);
        this.ㅤࣲࣹ࣬ = ㅤࣦࣵࣥ(var1, "progress_fill", -13377312);
        this.ㅤࣾࣼࣼ = ㅤࣦࣵࣥ(var1, "chapter_not_started", -1);
        this.ㅤ࣮ࣩࣳ = ㅤࣦࣵࣥ(var1, "chapter_in_progress", -13377312);
        this.ㅤࣥࣨࣻ = ㅤࣦࣵࣥ(var1, "chapter_completed", -11075754);
        this.ㅤ࣯ࣸࣨ = ㅤࣦࣵࣥ(var1, "chapter_empty", -8750470);
        this.ㅤࣼࣨࣽ = ㅤࣦࣵࣥ(var1, "chapter_selected_fill", -13353914);
        this.ㅤࣣࣸࣴ = ㅤࣦࣵࣥ(var1, "chapter_selected_outline", -9538438);
        this.ㅤࣦࣻࣧ = ㅤࣦࣵࣥ(var1, "chapter_selected_bar", -2052032);
        this.ㅤࣲ࣮࣭ = ㅤࣦࣵࣥ(var1, "chapter_group_text", -7696232);
        this.ㅤࣧࣼࣤ = ㅤࣦࣵࣥ(var1, "scrollbar_track", -15065823);
        this.ㅤࣰࣹࣳ = ㅤࣦࣵࣥ(var1, "scrollbar_thumb", -10853264);
        this.ㅤࣲࣺ࣬ = ㅤࣦࣵࣥ(var1, "node_fill", -14012618);
        this.ㅤࣰࣱࣽ = ㅤࣦࣵࣥ(var1, "node_fill_top", -13091256);
        this.ㅤ࣪ࣴ࣪ = ㅤࣦࣵࣥ(var1, "node_fill_bottom", -14407632);
        this.ㅤࣲࣵࣴ = ㅤࣦࣵࣥ(var1, "node_fill_locked_top", -14012876);
        this.ㅤࣰࣦࣸ = ㅤࣦࣵࣥ(var1, "node_fill_locked_bottom", -14802393);
        this.ㅤࣣࣾࣤ = ㅤࣦࣵࣥ(var1, "node_fill_completed_top", -13484997);
        this.ㅤࣶࣶ࣫ = ㅤࣦࣵࣥ(var1, "node_fill_completed_bottom", -14537943);
        this.ㅤࣴ࣫ࣧ = ㅤࣦࣵࣥ(var1, "node_fill_tech_top", -13350818);
        this.ㅤ࣭ࣺࣧ = ㅤࣦࣵࣥ(var1, "node_fill_tech_bottom", -14338746);
        this.ㅤࣱࣲࣼ = ㅤࣦࣵࣥ(var1, "node_fill_tech_locked_top", -13878970);
        this.ㅤࣲ࣭࣫ = ㅤࣦࣵࣥ(var1, "node_fill_tech_locked_bottom", -14735053);
        this.ㅤࣹࣴࣼ = ㅤࣦࣵࣥ(var1, "node_fill_backdrop_alpha", 230, 0, 255);
        this.ㅤࣦ࣯࣫ = ㅤࣦࣵࣥ(var1, "node_fill_backdrop_locked_alpha", 217, 0, 255);
        this.ㅤ࣭ࣵࣥ = ㅤࣦࣵࣥ(var1, "node_stroke_backdrop", -6906974);
        this.ㅤࣴࣽࣽ = ㅤࣦࣵࣥ(var1, "node_inner_top", 520093695);
        this.ㅤࣹࣸࣾ = ㅤࣦࣵࣥ(var1, "node_inner_bottom", 1073741824);
        this.ㅤ࣭࣫࣫ = ㅤࣦࣵࣥ(var1, "node_shadow", 1426063360);
        this.ㅤ࣬ࣨࣥ = ㅤࣦࣵࣥ(var1, "node_outer", -653652978);
        this.ㅤࣹࣷ࣪ = ㅤࣦࣵࣥ(var1, "node_ring_edge", -653652978);
        this.ㅤ࣮ࣸࣥ = ㅤࣦࣵࣥ(var1, "node_dim_overlay", 1074795287);
        this.ㅤ࣮ࣦࣦ = ㅤࣦࣵࣥ(var1, "node_hover_wash", 520093695);
        this.ㅤࣽࣾࣴ = ㅤࣦࣵࣥ(var1, "node_viewing_pulse", 50, 0, 255);
        this.ㅤ࣯ࣻࣽ = ㅤࣦࣵࣥ(var1, "node_stroke_ratio", 0.035, 0.0, 1.0);
        this.ㅤࣩࣹࣴ = ㅤࣦࣵࣥ(var1, "node_stroke_min_px", 2.0, 0.0, 16.0);
        this.ㅤࣰ࣮ࣷ = Math.max(this.ㅤࣩࣹࣴ, ㅤࣦࣵࣥ(var1, "node_stroke_max_px", 4.0, 0.0, 16.0));
        this.ㅤ࣮ࣶࣹ = ㅤࣦࣵࣥ(var1, "node_stroke_locked_ratio", 0.02, 0.0, 1.0);
        this.ㅤࣰ࣪࣫ = ㅤࣦࣵࣥ(var1, "node_stroke_locked_min_px", 1.25, 0.0, 16.0);
        this.ㅤࣩࣩࣦ = Math.max(this.ㅤࣰ࣪࣫, ㅤࣦࣵࣥ(var1, "node_stroke_locked_max_px", 2.0, 0.0, 16.0));
        this.ㅤࣲ࣯ࣻ = ㅤࣦࣵࣥ(var1, "node_inner_ratio", 0.025, 0.0, 1.0);
        this.ㅤࣰࣨ࣪ = ㅤࣦࣵࣥ(var1, "node_inner_min_px", 1.0, 0.0, 16.0);
        this.ㅤࣲࣴࣷ = Math.max(this.ㅤࣰࣨ࣪, ㅤࣦࣵࣥ(var1, "node_inner_max_px", 4.0, 0.0, 16.0));
        this.ㅤ࣫ࣻࣥ = ㅤࣦࣵࣥ(var1, "node_shadow_offset_ratio", 0.02, 0.0, 1.0);
        this.ㅤࣹࣸࣸ = ㅤࣦࣵࣥ(var1, "node_shadow_offset_min_px", 1, 0, 16);
        this.ㅤࣩࣷࣤ = Math.max(this.ㅤࣹࣸࣸ, ㅤࣦࣵࣥ(var1, "node_shadow_offset_max_px", 8, 0, 16));
        this.ㅤࣺ࣯ࣤ = ㅤࣦࣵࣥ(var1, "node_shadow_spread_ratio", 0.04, 0.0, 1.0);
        this.ㅤࣱ࣭ࣻ = ㅤࣦࣵࣥ(var1, "node_shadow_spread_min_px", 2.0, 0.0, 32.0);
        this.ㅤࣱࣶࣳ = Math.max(this.ㅤࣱ࣭ࣻ, ㅤࣦࣵࣥ(var1, "node_shadow_spread_max_px", 12.0, 0.0, 32.0));
        this.ㅤࣻࣳࣨ = ㅤࣦࣵࣥ(var1, "node_halo_ratio", 0.0, 0.0, 1.0);
        this.ㅤࣦ࣮ࣸ = ㅤࣦࣵࣥ(var1, "node_halo_min_px", 1.5, 0.0, 16.0);
        this.ㅤࣺࣾ࣬ = Math.max(this.ㅤࣦ࣮ࣸ, ㅤࣦࣵࣥ(var1, "node_halo_max_px", 1.5, 0.0, 16.0));
        this.ㅤ࣮ࣣࣾ = ㅤࣦࣵࣥ(var1, "node_ring_gap_ratio", 0.03, 0.0, 1.0);
        this.ㅤ࣭ࣼ࣫ = ㅤࣦࣵࣥ(var1, "node_ring_gap_min_px", 1.0, 0.0, 16.0);
        this.ㅤ࣭ࣴࣻ = Math.max(this.ㅤ࣭ࣼ࣫, ㅤࣦࣵࣥ(var1, "node_ring_gap_max_px", 3.0, 0.0, 16.0));
        this.ㅤࣣࣷ࣬ = ㅤࣦࣵࣥ(var1, "node_ring_width_ratio", 0.045, 0.0, 1.0);
        this.ㅤࣣ࣮ࣾ = ㅤࣦࣵࣥ(var1, "node_ring_width_min_px", 2.0, 0.0, 16.0);
        this.ㅤ࣮ࣦࣸ = Math.max(this.ㅤࣣ࣮ࣾ, ㅤࣦࣵࣥ(var1, "node_ring_width_max_px", 3.0, 0.0, 16.0));
        this.ㅤࣺࣴࣽ = ㅤࣦࣵࣥ(var1, "node_ring_edge_px", 2.0, 0.0, 16.0);
        this.ㅤ࣯ࣳࣵ = ㅤࣦࣵࣥ(var1, "deco_stroke_ratio", 0.0234, 0.0, 1.0);
        this.ㅤࣦࣩࣷ = ㅤࣦࣵࣥ(var1, "deco_stroke_min_px", 1.0, 0.0, 16.0);
        this.ㅤࣩ࣫ࣳ = Math.max(this.ㅤࣦࣩࣷ, ㅤࣦࣵࣥ(var1, "deco_stroke_max_px", 3.0, 0.0, 16.0));
        this.ㅤ࣫ࣸࣽ = ㅤࣦࣵࣥ(var1, "frame_ring_ratio", 0.06, 0.0, 1.0);
        this.ㅤࣵࣽࣴ = ㅤࣦࣵࣥ(var1, "frame_ring_min_px", 2.0, 0.0, 32.0);
        this.ㅤࣰࣹࣤ = Math.max(this.ㅤࣵࣽࣴ, ㅤࣦࣵࣥ(var1, "frame_ring_max_px", 3.0, 0.0, 32.0));
        this.ㅤࣲࣦࣨ = ㅤࣦࣵࣥ(var1, "frame_edge", -1609954290);
        this.ㅤࣲ࣮ࣥ = ㅤࣦࣵࣥ(var1, "frame_edge_px", 1.0, 0.0, 16.0);
        this.ㅤࣶ࣬ࣽ = ㅤࣦࣵࣥ(var1, "frame_glow_px", 4.0, 0.0, 32.0);
        this.ㅤࣲࣩࣶ = ㅤࣦࣵࣥ(var1, "frame_glow_alpha", 0.15, 0.0, 1.0);
        this.ㅤࣹࣼࣵ = ㅤࣦࣵࣥ(var1, "frame_breathe_min", 0.85, 0.0, 1.0);
        this.ㅤࣻࣵࣷ = ㅤࣦࣵࣥ(var1, "frame_light_ratio", 0.02, 0.0, 1.0);
        this.ㅤࣧࣥࣷ = ㅤࣦࣵࣥ(var1, "frame_light_min_px", 1.0, 0.0, 16.0);
        this.ㅤࣦ࣭ࣸ = Math.max(this.ㅤࣧࣥࣷ, ㅤࣦࣵࣥ(var1, "frame_light_max_px", 2.0, 0.0, 16.0));
        this.ㅤࣩࣾࣸ = ㅤࣦࣵࣥ(var1, "frame_light_mix", 0.3, 0.0, 1.0);
        this.ㅤࣴࣳࣧ = ㅤࣦࣵࣥ(var1, "frame_light_alpha", 0.35, 0.0, 1.0);
        this.ㅤࣺࣹࣵ = ㅤࣦࣵࣥ(var1, "frame_tint_saturation", 0.75, 0.0, 4.0);
        this.ㅤࣦࣥ࣬ = ㅤࣦࣵࣥ(var1, "frame_tint_value", 0.78, 0.0, 4.0);
        this.ㅤࣣࣵࣤ = ㅤࣦࣵࣥ(var1, "frame_breathe_period_ms", 2000, 100, 60000);
        this.ㅤࣩࣧࣨ = ㅤࣦࣵࣥ(var1, "node_icon_fraction", 0.68, 0.1, 1.0);
        this.ㅤࣣࣥࣷ = ㅤࣦࣵࣥ(var1, "node_icon_min_px", 20, 1, 256);
        this.ㅤࣣࣩࣸ = ㅤࣦࣵࣥ(var1, "badge_size_ratio", 0.2, 0.0, 1.0);
        this.ㅤࣰࣦ࣪ = ㅤࣦࣵࣥ(var1, "badge_min_px", 12, 1, 128);
        this.ㅤ࣯࣮ࣼ = Math.max(this.ㅤࣰࣦ࣪, ㅤࣦࣵࣥ(var1, "badge_max_px", 36, 1, 128));
        this.ㅤࣥࣽࣧ = ㅤࣦࣵࣥ(var1, "badge_node_min_px", 18, 1, 256);
        this.ㅤࣹࣹ࣬ = ㅤࣦࣵࣥ(var1, "badge_anchor_out_ratio", 0.35, 0.0, 2.0);
        this.ㅤࣹࣴࣽ = ㅤࣦࣵࣥ(var1, "badge_avoid_ratio", 0.6, 0.0, 1.0);
        this.ㅤࣶࣽࣽ = ㅤࣦࣵࣥ(var1, "node_completed", -11356058);
        this.ㅤࣩࣦࣧ = ㅤࣦࣵࣥ(var1, "node_in_progress", -532752160);
        this.ㅤ࣭ࣻࣻ = ㅤࣦࣵࣥ(var1, "node_startable", -421994778);
        this.ㅤࣶࣶࣧ = ㅤࣦࣵࣥ(var1, "node_locked", -10854296);
        this.ㅤ࣭࣫ࣸ = ㅤࣦࣵࣥ(var1, "node_hover", -1);
        this.ㅤࣣࣸࣳ = ㅤࣦࣵࣥ(var1, "node_viewing", -251658241);
        this.ㅤࣹࣼࣻ = ㅤࣦࣵࣥ(var1, "line_completed", -530856854);
        this.ㅤ࣯ࣥ࣪ = ㅤࣦࣵࣥ(var1, "line_default", -792411960);
        this.ㅤࣩࣶࣷ = ㅤࣦࣵࣥ(var1, "line_underlay", -2146562029);
        this.ㅤࣺࣸࣥ = ㅤࣦࣵࣥ(var1, "line_requires", -865972);
        this.ㅤ࣮ࣹࣴ = ㅤࣦࣵࣥ(var1, "line_required_for", -4748033);
        this.ㅤ࣭ࣥࣽ = ㅤࣦࣵࣥ(var1, "line_width_ratio", 0.22, 0.0, 1.0);
        this.ㅤࣹࣺ࣬ = ㅤࣦࣵࣥ(var1, "line_speed_idle", 0.0, -16.0, 16.0);
        this.ㅤࣩࣺ࣮ = ㅤࣦࣵࣥ(var1, "line_speed_highlight", 2.0, -16.0, 16.0);
        this.ㅤࣣࣸࣥ = ㅤࣦࣵࣥ(var1, "line_start_brightness", 75, 0, 100);
        this.ㅤࣵ࣫ࣷ = ㅤࣦࣵࣥ(var1, "line_faded_min_alpha", 30, 0, 255);
        this.ㅤࣦࣵࣸ = ㅤࣦࣵࣥ(var1, "grid_min_px", 16, 2, 256);
        this.ㅤࣰࣲࣲ = ㅤࣦࣵࣥ(var1, "grid_accent_every", 4, 1, 64);
        this.ㅤࣩࣣࣽ = ㅤࣦࣵࣥ(var1, "line_underlay_backdrop", -871493613);
        this.ㅤࣤࣽࣤ = ㅤࣦࣵࣥ(var1, "line_edge_px", 1, 0, 8);
        this.ㅤ࣯ࣶ࣮ = ㅤࣦࣵࣥ(var1, "line_body_gray", 0.55, 0.0, 1.0);
        this.ㅤࣣࣹ࣬ = ㅤࣦࣵࣥ(var1, "line_chevron_min_px", 2, 1, 64);
        this.ㅤࣲ࣭࣮ = ㅤࣦࣵࣥ(var1, "line_chevron_period_ratio", 3.0, 0.5, 16.0);
        this.ㅤࣰࣹࣽ = ㅤࣦࣵࣥ(var1, "line_chevron_gray", 1.0, 0.0, 1.0);
        this.ㅤࣧ࣬࣬ = ㅤࣦࣵࣥ(var1, "line_chevron", 1946157055);
        this.ㅤࣽࣴ࣫ = ㅤࣦࣵࣥ(var1, "line_supersample", 2, 1, 4);
        this.ㅤࣲ࣬ࣳ = ㅤࣦࣵࣥ(var1, "line_chevron_stroke_ratio", 0.4, 0.0, 2.0);
        this.ㅤࣦ࣮࣪ = ㅤࣦࣵࣥ(var1, "line_chevron_stroke_min_px", 2.0, 0.5, 16.0);
        this.ㅤࣩࣸࣸ = ㅤࣦࣵࣥ(var1, "line_chevron_slope", 0.9, 0.0, 4.0);
        this.ㅤࣧ࣪ࣴ = ㅤࣦࣵࣥ(var1, "grid_fade_start_px", 24, 1, 256);
        this.ㅤ࣯ࣳࣳ = ㅤࣦࣵࣥ(var1, "grid_fade_end_px", 12, 0, 256);
        this.ㅤࣦࣾࣽ = ㅤࣦࣵࣥ(var1, "strip_fill", -15592167);
        this.ㅤࣦࣩࣽ = ㅤࣦࣵࣥ(var1, "strip_border", -15000290);
        this.ㅤࣷࣳࣵ = ㅤࣦࣵࣥ(var1, "image_hover_outline", -2130706433);
        this.ㅤࣣࣵࣥ = ㅤࣦࣵࣥ(var1, "toolbar_icon", -3092272);
        this.ㅤࣵ࣬ࣳ = ㅤࣦࣵࣥ(var1, "toolbar_icon_hover", -1);
        this.ㅤ࣪ࣵࣻ = ㅤࣦࣵࣥ(var1, "toolbar_claim", -22016);
        this.ㅤ࣯ࣶࣴ = ㅤࣦࣵࣥ(var1, "toolbar_toggle_on", -13353914);
        this.ㅤࣺࣶࣻ = ㅤࣦࣵࣥ(var1, "help_key", -11702);
        this.ㅤࣱ࣭ࣣ = ㅤࣦࣵࣥ(var1, "help_desc", -3092272);
        this.ㅤࣻࣧࣧ = ㅤࣦࣵࣥ(var1, "search_match", 788529151);
        this.ㅤ࣭ࣾࣷ = ㅤࣦࣵࣥ(var1, "search_match_underline", -16384);
        this.ㅤࣦࣻࣾ = ㅤࣦࣵࣥ(var1, "search_chapter", -7696231);
        this.ㅤࣲ࣮ࣺ = ㅤࣦࣵࣥ(var1, "canvas_title_fill", -1342177280);
        this.ㅤࣧࣴࣧ = ㅤࣦࣵࣥ(var1, "chapter_panel_min_width", 100, 40, 400);
        this.ㅤࣰ࣯ࣤ = Math.max(this.ㅤࣧࣴࣧ, ㅤࣦࣵࣥ(var1, "chapter_panel_max_width", 200, 40, 800));
        this.ㅤࣰࣲࣸ = ㅤࣦࣵࣥ(var1, "side_strip_width", 20, 12, 40);
        this.ㅤࣲࣶࣷ = ㅤࣦࣵࣥ(var1, "chapter_row_height", 18, 12, 32);
        this.ㅤࣸࣧࣨ = ㅤࣦࣵࣥ(var1, "toolbar_button_height", 18, 12, 32);
        this.ㅤࣰࣺࣼ = ㅤࣦࣵࣥ(var1, "chapter_idle_brightness", 65, 0, 100);
        this.ㅤࣹࣴࣥ = ㅤࣦࣵࣥ(var1, "chapter_empty_icon_brightness", 50, 0, 100);
        this.ㅤࣲ࣫ࣧ = ㅤࣦࣵࣥ(var1, "ui_color_scheme", "gtceu:midnight");
        this.ㅤࣦࣼࣼ = ㅤࣦࣵࣥ(var1, "ui_texture_pack", "gtceu:default");
        this.ㅤ࣮ࣦ࣫ = new ㅤࣰ࣭ࣼ(var1, true);
        this.ㅤࣩࣧࣧ = new ㅤࣰ࣭ࣼ(var1, false);
        this.ㅤࣸ࣫ࣼ = new QuestBookStyle.ㅤࣩࣸࣻ(
            this.ㅤ࣯ࣴ࣪,
            this.ㅤࣱࣳࣥ,
            this.ㅤࣥࣼࣷ,
            this.ㅤࣦࣾࣽ,
            this.ㅤࣦࣩࣽ,
            this.ㅤࣹࣳࣷ,
            this.ㅤࣲ࣯ࣣ,
            this.ㅤ࣫ࣼࣴ,
            this.ㅤ࣮ࣽࣨ,
            this.ㅤࣰࣥࣳ,
            this.ㅤ࣭ࣩࣶ,
            this.ㅤࣲ࣮࣭,
            this.ㅤࣾࣼࣼ,
            this.ㅤ࣮ࣩࣳ,
            this.ㅤࣥࣨࣻ,
            this.ㅤ࣯ࣸࣨ,
            this.ㅤࣼࣨࣽ,
            this.ㅤࣦࣻࣧ,
            this.ㅤࣧࣼࣤ,
            this.ㅤࣰࣹࣳ,
            this.ㅤࣲ࣮ࣺ,
            this.ㅤ࣯ࣶࣴ,
            this.ㅤࣰࣱࣽ,
            this.ㅤ࣪ࣴ࣪,
            this.ㅤࣲࣵࣴ,
            this.ㅤࣰࣦࣸ,
            this.ㅤࣣࣾࣤ,
            this.ㅤࣶࣶ࣫,
            this.ㅤࣴࣽࣽ,
            this.ㅤࣹࣸࣾ,
            this.ㅤ࣭࣫࣫,
            this.ㅤ࣬ࣨࣥ,
            this.ㅤࣹࣷ࣪,
            this.ㅤ࣮ࣸࣥ,
            this.ㅤ࣮ࣦࣦ,
            this.ㅤ࣭ࣻࣻ,
            this.ㅤࣶࣶࣧ,
            this.ㅤ࣭࣫ࣸ,
            this.ㅤࣣࣸࣳ,
            this.ㅤ࣯ࣥ࣪,
            this.ㅤࣹࣼࣻ,
            this.ㅤࣩࣶࣷ,
            this.ㅤࣧ࣬࣬,
            this.ㅤࣺࣸࣥ,
            this.ㅤ࣮ࣹࣴ,
            this.ㅤࣳࣥࣸ,
            this.ㅤࣴ࣫ࣧ,
            this.ㅤ࣭ࣺࣧ,
            this.ㅤࣱࣲࣼ,
            this.ㅤࣲ࣭࣫,
            this.ㅤࣺࣶࣻ,
            this.ㅤࣱ࣭ࣣ
        );
        this.ㅤࣦࣩࣧ = new QuestBookStyle.ㅤࣩࣸࣻ(
            ㅤࣦࣵࣥ(var1, "canvas_fill_light", -3750202),
            ㅤࣦࣵࣥ(var1, "grid_line_light", -3355444),
            ㅤࣦࣵࣥ(var1, "grid_accent_light", -2894893),
            ㅤࣦࣵࣥ(var1, "strip_fill_light", -4408132),
            ㅤࣦࣵࣥ(var1, "strip_border_light", -7631989),
            ㅤࣦࣵࣥ(var1, "panel_fill_light", -4210753),
            ㅤࣦࣵࣥ(var1, "panel_outline_light", -7631989),
            ㅤࣦࣵࣥ(var1, "separator_light", -6250336),
            ㅤࣦࣵࣥ(var1, "hover_fill_light", 469762048),
            ㅤࣦࣵࣥ(var1, "text_light", -14671840),
            ㅤࣦࣵࣥ(var1, "text_secondary_light", -12566464),
            ㅤࣦࣵࣥ(var1, "chapter_group_text_light", -11908534),
            ㅤࣦࣵࣥ(var1, "chapter_not_started_light", -14671840),
            ㅤࣦࣵࣥ(var1, "chapter_in_progress_light", -16750740),
            ㅤࣦࣵࣥ(var1, "chapter_completed_light", -14718169),
            ㅤࣦࣵࣥ(var1, "chapter_empty_light", -9539986),
            ㅤࣦࣵࣥ(var1, "chapter_selected_fill_light", -5723992),
            ㅤࣦࣵࣥ(var1, "chapter_selected_bar_light", -5211632),
            ㅤࣦࣵࣥ(var1, "scrollbar_track_light", -5723992),
            ㅤࣦࣵࣥ(var1, "scrollbar_thumb_light", -9539986),
            ㅤࣦࣵࣥ(var1, "canvas_title_fill_light", -423838532),
            ㅤࣦࣵࣥ(var1, "toolbar_toggle_on_light", -5723992),
            ㅤࣦࣵࣥ(var1, "node_fill_top_light", -3618616),
            ㅤࣦࣵࣥ(var1, "node_fill_bottom_light", -3618616),
            ㅤࣦࣵࣥ(var1, "node_fill_locked_top_light", -4671304),
            ㅤࣦࣵࣥ(var1, "node_fill_locked_bottom_light", -4671304),
            ㅤࣦࣵࣥ(var1, "node_fill_completed_top_light", -4008254),
            ㅤࣦࣵࣥ(var1, "node_fill_completed_bottom_light", -4008254),
            ㅤࣦࣵࣥ(var1, "node_inner_top_light", -1070123209),
            ㅤࣦࣵࣥ(var1, "node_inner_bottom_light", -1056964609),
            ㅤࣦࣵࣥ(var1, "node_shadow_light", 0),
            ㅤࣦࣵࣥ(var1, "node_outer_light", -13158601),
            ㅤࣦࣵࣥ(var1, "node_ring_edge_light", -13158601),
            ㅤࣦࣵࣥ(var1, "node_dim_overlay_light", 1079005264),
            ㅤࣦࣵࣥ(var1, "node_hover_wash_light", 1090519039),
            ㅤࣦࣵࣥ(var1, "node_startable_light", -2434342),
            ㅤࣦࣵࣥ(var1, "node_locked_light", -10855846),
            ㅤࣦࣵࣥ(var1, "node_hover_light", -1),
            ㅤࣦࣵࣥ(var1, "node_viewing_light", -251658241),
            ㅤࣦࣵࣥ(var1, "line_default_light", -9803158),
            ㅤࣦࣵࣥ(var1, "line_completed_light", -12345265),
            ㅤࣦࣵࣥ(var1, "line_underlay_light", 0),
            ㅤࣦࣵࣥ(var1, "line_chevron_light", -1929379841),
            ㅤࣦࣵࣥ(var1, "line_requires_light", -26081),
            ㅤࣦࣵࣥ(var1, "line_required_for_light", -3703297),
            ㅤࣦࣵࣥ(var1, "badge_check_plate_light", -2697514),
            ㅤࣦࣵࣥ(var1, "node_fill_tech_top_light", -4204564),
            ㅤࣦࣵࣥ(var1, "node_fill_tech_bottom_light", -4204564),
            ㅤࣦࣵࣥ(var1, "node_fill_tech_locked_top_light", -5324592),
            ㅤࣦࣵࣥ(var1, "node_fill_tech_locked_bottom_light", -5324592),
            ㅤࣦࣵࣥ(var1, "help_key_light", -8762880),
            ㅤࣦࣵࣥ(var1, "help_desc_light", -13619152)
        );
    }

    public static QuestBookStyle ㅤࣦࣵࣥ() {
        return ㅤࣦࣨࣻ;
    }

    public ㅤࣰ࣭ࣼ ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ(QuestBookSession.ㅤࣺ࣬ࣾ());
    }

    public ㅤࣰ࣭ࣼ ㅤࣦࣵࣥ(boolean var1) {
        return var1 ? this.ㅤ࣮ࣦ࣫ : this.ㅤࣩࣧࣧ;
    }

    public QuestBookStyle.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(boolean var1) {
        return var1 ? this.ㅤࣸ࣫ࣼ : this.ㅤࣦࣩࣧ;
    }

    public static void ㅤࣦࣵࣥ(ResourceManager var0) {
        QuestBookStyle var1 = ㅤࣰ࣯ࣤ();

        try {
            Resource var6;
            if ((var6 = (Resource)var0.getResource(ㅤࣦࣵࣥ).orElse(null)) != null) {
                try (BufferedReader var7 = var6.openAsReader()) {
                    JsonObject var2;
                    if ((var2 = (JsonObject)ㅤ࣮࣭ࣺ.fromJson(var7, JsonObject.class)) != null) {
                        var1 = new QuestBookStyle(var2);
                    }
                }
            }
        } catch (Exception var5) {
            GTOCore.LOGGER.warn("Failed to load {}", ㅤࣦࣵࣥ, var5);
        }

        ㅤࣦࣨࣻ = var1;
    }

    private static QuestBookStyle ㅤࣰ࣯ࣤ() {
        return new QuestBookStyle(new JsonObject());
    }

    public static int ㅤࣦࣵࣥ(JsonObject var0, String var1, int var2) {
        JsonElement var6;
        if ((var6 = var0.get(var1)) != null && !var6.isJsonNull()) {
            try {
                if (var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isNumber()) {
                    return var6.getAsInt();
                }

                String var7;
                if ((var7 = var6.getAsString().trim()).startsWith("#")) {
                    var7 = var7.substring(1);
                }

                if (var7.startsWith("0x") || var7.startsWith("0X")) {
                    var7 = var7.substring(2);
                }

                long var3 = Long.parseLong(var7, 16);
                return (int)(var7.length() <= 6 ? var3 | 4278190080L : var3);
            } catch (RuntimeException var5) {
                return var2;
            }
        } else {
            return var2;
        }
    }

    private static int ㅤࣦࣵࣥ(JsonObject var0, String var1, int var2, int var3, int var4) {
        JsonElement var6;
        if ((var6 = var0.get(var1)) != null && var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isNumber()) {
            try {
                return Math.max(var3, Math.min(var4, var6.getAsInt()));
            } catch (RuntimeException var5) {
                return var2;
            }
        } else {
            return var2;
        }
    }

    static double ㅤࣦࣵࣥ(JsonObject var0, String var1, double var2, double var4, double var6) {
        JsonElement var11;
        if ((var11 = var0.get(var1)) != null && var11.isJsonPrimitive() && var11.getAsJsonPrimitive().isNumber()) {
            try {
                double var8;
                return Double.isFinite(var8 = var11.getAsDouble()) ? Math.max(var4, Math.min(var6, var8)) : var2;
            } catch (RuntimeException var10) {
                return var2;
            }
        } else {
            return var2;
        }
    }

    private static ResourceLocation ㅤࣦࣵࣥ(JsonObject var0, String var1, String var2) {
        JsonElement var3 = var0.get(var1);
        ResourceLocation var4 = null;
        if (var3 != null && var3.isJsonPrimitive()) {
            var4 = ResourceLocation.tryParse(var3.getAsString().trim());
        }

        return var4 != null ? var4 : ResourceLocation.tryParse(var2);
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public int ㅤࣦࣨࣻ() {
        return this.ㅤࣱࣳࣥ;
    }

    public int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣥࣼࣷ;
    }

    public int ㅤࣱࣳࣥ() {
        return this.ㅤࣹࣳࣷ;
    }

    public int ㅤࣥࣼࣷ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public int ㅤࣹࣳࣷ() {
        return this.ㅤࣲࣦࣻ;
    }

    public int ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public int ㅤࣲࣦࣻ() {
        return this.ㅤࣰࣥࣳ;
    }

    public int ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public int ㅤࣰࣥࣳ() {
        return this.ㅤࣹࣦ࣪;
    }

    public int ㅤ࣭ࣩࣶ() {
        return this.ㅤࣲࣶࣥ;
    }

    public int ㅤࣹࣦ࣪() {
        return this.ㅤࣩࣴࣻ;
    }

    public int ㅤࣲࣶࣥ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public int ㅤࣩࣴࣻ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    public int ㅤ࣮ࣽࣨ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    public int ㅤࣹ࣪ࣵ() {
        return this.ㅤࣱࣾࣧ;
    }

    public int ㅤ࣫ࣼࣴ() {
        return this.ㅤࣰࣶࣷ;
    }

    public int ㅤࣱࣾࣧ() {
        return this.ㅤࣩ࣭ࣨ;
    }

    public int ㅤࣰࣶࣷ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    public int ㅤࣩ࣭ࣨ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    public int ㅤ࣬ࣾࣨ() {
        return this.ㅤࣶࣵࣤ;
    }

    public int ㅤࣲ࣮ࣤ() {
        return this.ㅤࣲࣦࣵ;
    }

    public int ㅤࣶࣵࣤ() {
        return this.ㅤࣶࣾࣷ;
    }

    public int ㅤࣲࣦࣵ() {
        return this.ㅤ࣬ࣻࣤ;
    }

    public int ㅤࣶࣾࣷ() {
        return this.ㅤࣶࣻࣧ;
    }

    public int ㅤ࣬ࣻࣤ() {
        return this.ㅤࣳࣥࣸ;
    }

    public int ㅤࣶࣻࣧ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    public int ㅤࣳࣥࣸ() {
        return this.ㅤࣶࣹࣳ;
    }

    public int ㅤࣺ࣪ࣼ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    public int ㅤࣶࣹࣳ() {
        return this.ㅤࣣࣻ࣬;
    }

    public int ㅤ࣯࣫ࣼ() {
        return this.ㅤࣩࣨࣴ;
    }

    public int ㅤࣣࣻ࣬() {
        return this.ㅤ࣮࣮ࣷ;
    }

    public int ㅤࣩࣨࣴ() {
        return this.ㅤࣲࣹ࣬;
    }

    public int ㅤ࣮࣮ࣷ() {
        return this.ㅤࣾࣼࣼ;
    }

    public int ㅤࣲࣹ࣬() {
        return this.ㅤ࣮ࣩࣳ;
    }

    public int ㅤࣾࣼࣼ() {
        return this.ㅤࣥࣨࣻ;
    }

    public int ㅤ࣮ࣩࣳ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    public int ㅤࣥࣨࣻ() {
        return this.ㅤࣼࣨࣽ;
    }

    public int ㅤ࣯ࣸࣨ() {
        return this.ㅤࣣࣸࣴ;
    }

    public int ㅤࣼࣨࣽ() {
        return this.ㅤࣦࣻࣧ;
    }

    public int ㅤࣣࣸࣴ() {
        return this.ㅤࣲ࣮࣭;
    }

    public int ㅤࣦࣻࣧ() {
        return this.ㅤࣧࣼࣤ;
    }

    public int ㅤࣲ࣮࣭() {
        return this.ㅤࣰࣹࣳ;
    }

    public int ㅤࣧࣼࣤ() {
        return this.ㅤࣲࣺ࣬;
    }

    public int ㅤࣰࣹࣳ() {
        return this.ㅤࣰࣱࣽ;
    }

    public int ㅤࣲࣺ࣬() {
        return this.ㅤ࣪ࣴ࣪;
    }

    public int ㅤࣰࣱࣽ() {
        return this.ㅤࣲࣵࣴ;
    }

    public int ㅤ࣪ࣴ࣪() {
        return this.ㅤࣰࣦࣸ;
    }

    public int ㅤࣲࣵࣴ() {
        return this.ㅤࣣࣾࣤ;
    }

    public int ㅤࣰࣦࣸ() {
        return this.ㅤࣶࣶ࣫;
    }

    public int ㅤࣣࣾࣤ() {
        return this.ㅤࣹࣴࣼ;
    }

    public int ㅤࣶࣶ࣫() {
        return this.ㅤࣦ࣯࣫;
    }

    public int ㅤࣴ࣫ࣧ() {
        return this.ㅤ࣭ࣵࣥ;
    }

    public int ㅤ࣭ࣺࣧ() {
        return this.ㅤࣴࣽࣽ;
    }

    public int ㅤࣱࣲࣼ() {
        return this.ㅤࣹࣸࣾ;
    }

    public int ㅤࣲ࣭࣫() {
        return this.ㅤ࣭࣫࣫;
    }

    public int ㅤࣹࣴࣼ() {
        return this.ㅤࣹࣷ࣪;
    }

    public double ㅤࣦ࣯࣫() {
        return this.ㅤ࣮ࣶࣹ;
    }

    public double ㅤ࣭ࣵࣥ() {
        return this.ㅤࣰ࣪࣫;
    }

    public double ㅤࣴࣽࣽ() {
        return this.ㅤࣩࣩࣦ;
    }

    public double ㅤࣹࣸࣾ() {
        return this.ㅤࣲ࣯ࣻ;
    }

    public double ㅤ࣭࣫࣫() {
        return this.ㅤࣰࣨ࣪;
    }

    public double ㅤࣹࣷ࣪() {
        return this.ㅤࣲࣴࣷ;
    }

    public double ㅤࣲࣦࣨ() {
        return this.ㅤ࣫ࣻࣥ;
    }

    public int ㅤࣺࣦࣦ() {
        return this.ㅤࣹࣸࣸ;
    }

    public int ㅤ࣬ࣨࣥ() {
        return this.ㅤࣩࣷࣤ;
    }

    public double ㅤ࣮ࣸࣥ() {
        return this.ㅤࣺ࣯ࣤ;
    }

    public double ㅤ࣮ࣦࣦ() {
        return this.ㅤࣱ࣭ࣻ;
    }

    public double ㅤࣽࣾࣴ() {
        return this.ㅤࣱࣶࣳ;
    }

    public double ㅤ࣯ࣻࣽ() {
        return this.ㅤࣺࣴࣽ;
    }

    public double ㅤࣩࣹࣴ() {
        return this.ㅤ࣫ࣸࣽ;
    }

    public double ㅤࣰ࣮ࣷ() {
        return this.ㅤࣵࣽࣴ;
    }

    public double ㅤ࣮ࣶࣹ() {
        return this.ㅤࣰࣹࣤ;
    }

    public int ㅤࣰ࣪࣫() {
        return this.ㅤࣲࣦࣨ;
    }

    public double ㅤࣩࣩࣦ() {
        return this.ㅤࣲ࣮ࣥ;
    }

    public double ㅤࣲ࣯ࣻ() {
        return this.ㅤࣶ࣬ࣽ;
    }

    public double ㅤࣰࣨ࣪() {
        return this.ㅤࣲࣩࣶ;
    }

    public double ㅤࣲࣴࣷ() {
        return this.ㅤࣹࣼࣵ;
    }

    public double ㅤ࣫ࣻࣥ() {
        return this.ㅤࣻࣵࣷ;
    }

    public double ㅤࣹࣸࣸ() {
        return this.ㅤࣧࣥࣷ;
    }

    public double ㅤࣩࣷࣤ() {
        return this.ㅤࣦ࣭ࣸ;
    }

    public double ㅤࣺ࣯ࣤ() {
        return this.ㅤࣩࣾࣸ;
    }

    public double ㅤࣱ࣭ࣻ() {
        return this.ㅤࣴࣳࣧ;
    }

    public double ㅤࣱࣶࣳ() {
        return this.ㅤࣺࣹࣵ;
    }

    public double ㅤࣺࣴࣽ() {
        return this.ㅤࣦࣥ࣬;
    }

    public int ㅤ࣫ࣸࣽ() {
        return this.ㅤࣣࣵࣤ;
    }

    public int ㅤࣵࣽࣴ() {
        return this.ㅤࣺࣦࣦ;
    }

    public double ㅤࣰࣹࣤ() {
        return this.ㅤࣶ࣮࣫;
    }

    public int ㅤࣲ࣮ࣥ() {
        return this.ㅤ࣬ࣨࣥ;
    }

    public int ㅤࣶ࣬ࣽ() {
        return this.ㅤ࣮ࣸࣥ;
    }

    public int ㅤࣲࣩࣶ() {
        return this.ㅤ࣮ࣦࣦ;
    }

    public int ㅤࣹࣼࣵ() {
        return this.ㅤࣽࣾࣴ;
    }

    public double ㅤࣻࣵࣷ() {
        return this.ㅤ࣯ࣻࣽ;
    }

    public double ㅤࣧࣥࣷ() {
        return this.ㅤࣩࣹࣴ;
    }

    public double ㅤࣦ࣭ࣸ() {
        return this.ㅤࣰ࣮ࣷ;
    }

    public double ㅤࣩࣾࣸ() {
        return this.ㅤࣻࣳࣨ;
    }

    public double ㅤࣴࣳࣧ() {
        return this.ㅤࣦ࣮ࣸ;
    }

    public double ㅤࣺࣹࣵ() {
        return this.ㅤࣺࣾ࣬;
    }

    public double ㅤࣦࣥ࣬() {
        return this.ㅤ࣮ࣣࣾ;
    }

    public double ㅤࣣࣵࣤ() {
        return this.ㅤ࣭ࣼ࣫;
    }

    public double ㅤࣶ࣮࣫() {
        return this.ㅤ࣭ࣴࣻ;
    }

    public double ㅤࣻࣳࣨ() {
        return this.ㅤࣣࣷ࣬;
    }

    public double ㅤࣦ࣮ࣸ() {
        return this.ㅤࣣ࣮ࣾ;
    }

    public double ㅤࣺࣾ࣬() {
        return this.ㅤ࣮ࣦࣸ;
    }

    public double ㅤ࣮ࣣࣾ() {
        return this.ㅤ࣯ࣳࣵ;
    }

    public double ㅤ࣭ࣼ࣫() {
        return this.ㅤࣦࣩࣷ;
    }

    public double ㅤ࣭ࣴࣻ() {
        return this.ㅤࣩ࣫ࣳ;
    }

    public double ㅤࣣࣷ࣬() {
        return this.ㅤࣩࣧࣨ;
    }

    public int ㅤࣣ࣮ࣾ() {
        return this.ㅤࣣࣥࣷ;
    }

    public double ㅤ࣮ࣦࣸ() {
        return this.ㅤࣣࣩࣸ;
    }

    public int ㅤ࣯ࣳࣵ() {
        return this.ㅤࣰࣦ࣪;
    }

    public int ㅤࣦࣩࣷ() {
        return this.ㅤ࣯࣮ࣼ;
    }

    public int ㅤࣩ࣫ࣳ() {
        return this.ㅤࣥࣽࣧ;
    }

    public double ㅤࣩࣧࣨ() {
        return this.ㅤࣹࣹ࣬;
    }

    public double ㅤࣣࣥࣷ() {
        return this.ㅤࣹࣴࣽ;
    }

    public int ㅤࣣࣩࣸ() {
        return this.ㅤࣶࣽࣽ;
    }

    public int ㅤࣰࣦ࣪() {
        return this.ㅤࣩࣦࣧ;
    }

    public int ㅤ࣯࣮ࣼ() {
        return this.ㅤ࣭ࣻࣻ;
    }

    public int ㅤࣥࣽࣧ() {
        return this.ㅤࣶࣶࣧ;
    }

    public int ㅤࣹࣹ࣬() {
        return this.ㅤ࣭࣫ࣸ;
    }

    public int ㅤࣹࣴࣽ() {
        return this.ㅤࣣࣸࣳ;
    }

    public int ㅤࣶࣽࣽ() {
        return this.ㅤࣹࣼࣻ;
    }

    public int ㅤࣩࣦࣧ() {
        return this.ㅤ࣯ࣥ࣪;
    }

    public int ㅤ࣭ࣻࣻ() {
        return this.ㅤࣩࣶࣷ;
    }

    public int ㅤࣶࣶࣧ() {
        return this.ㅤࣺࣸࣥ;
    }

    public int ㅤ࣭࣫ࣸ() {
        return this.ㅤ࣮ࣹࣴ;
    }

    public double ㅤࣣࣸࣳ() {
        return this.ㅤ࣭ࣥࣽ;
    }

    public double ㅤࣹࣼࣻ() {
        return this.ㅤࣹࣺ࣬;
    }

    public double ㅤ࣯ࣥ࣪() {
        return this.ㅤࣩࣺ࣮;
    }

    public int ㅤࣩࣶࣷ() {
        return this.ㅤࣣࣸࣥ;
    }

    public int ㅤࣺࣸࣥ() {
        return this.ㅤࣵ࣫ࣷ;
    }

    public int ㅤ࣮ࣹࣴ() {
        return this.ㅤࣩࣣࣽ;
    }

    public int ㅤ࣭ࣥࣽ() {
        return this.ㅤࣤࣽࣤ;
    }

    public double ㅤࣹࣺ࣬() {
        return this.ㅤ࣯ࣶ࣮;
    }

    public int ㅤࣩࣺ࣮() {
        return this.ㅤࣣࣹ࣬;
    }

    public double ㅤࣣࣸࣥ() {
        return this.ㅤࣲ࣭࣮;
    }

    public double ㅤࣵ࣫ࣷ() {
        return this.ㅤࣰࣹࣽ;
    }

    public int ㅤࣩࣣࣽ() {
        return this.ㅤࣧ࣬࣬;
    }

    public int ㅤࣤࣽࣤ() {
        return this.ㅤࣽࣴ࣫;
    }

    public double ㅤ࣯ࣶ࣮() {
        return this.ㅤࣲ࣬ࣳ;
    }

    public double ㅤࣣࣹ࣬() {
        return this.ㅤࣦ࣮࣪;
    }

    public double ㅤࣲ࣭࣮() {
        return this.ㅤࣩࣸࣸ;
    }

    public int ㅤࣰࣹࣽ() {
        return this.ㅤࣧ࣪ࣴ;
    }

    public int ㅤࣧ࣬࣬() {
        return this.ㅤ࣯ࣳࣳ;
    }

    public int ㅤࣽࣴ࣫() {
        return this.ㅤࣦࣵࣸ;
    }

    public int ㅤࣲ࣬ࣳ() {
        return this.ㅤࣰࣲࣲ;
    }

    public int ㅤࣦ࣮࣪() {
        return this.ㅤࣦࣾࣽ;
    }

    public int ㅤࣩࣸࣸ() {
        return this.ㅤࣦࣩࣽ;
    }

    public int ㅤࣧ࣪ࣴ() {
        return this.ㅤࣷࣳࣵ;
    }

    public int ㅤ࣯ࣳࣳ() {
        return this.ㅤࣣࣵࣥ;
    }

    public int ㅤࣦࣵࣸ() {
        return this.ㅤࣵ࣬ࣳ;
    }

    public int ㅤࣰࣲࣲ() {
        return this.ㅤ࣪ࣵࣻ;
    }

    public int ㅤࣦࣾࣽ() {
        return this.ㅤ࣯ࣶࣴ;
    }

    public int ㅤࣦࣩࣽ() {
        return this.ㅤࣻࣧࣧ;
    }

    public int ㅤࣷࣳࣵ() {
        return this.ㅤ࣭ࣾࣷ;
    }

    public int ㅤࣣࣵࣥ() {
        return this.ㅤࣦࣻࣾ;
    }

    public int ㅤࣵ࣬ࣳ() {
        return this.ㅤࣲ࣮ࣺ;
    }

    public int ㅤ࣪ࣵࣻ() {
        return this.ㅤࣧࣴࣧ;
    }

    public int ㅤ࣯ࣶࣴ() {
        return this.ㅤࣰ࣯ࣤ;
    }

    public int ㅤࣺࣶࣻ() {
        return this.ㅤࣰࣲࣸ;
    }

    public int ㅤࣱ࣭ࣣ() {
        return this.ㅤࣲࣶࣷ;
    }

    public int ㅤࣻࣧࣧ() {
        return this.ㅤࣸࣧࣨ;
    }

    public int ㅤ࣭ࣾࣷ() {
        return this.ㅤࣰࣺࣼ;
    }

    public int ㅤࣦࣻࣾ() {
        return this.ㅤࣹࣴࣥ;
    }

    public ResourceLocation ㅤࣲ࣮ࣺ() {
        return this.ㅤࣲ࣫ࣧ;
    }

    public ResourceLocation ㅤࣧࣴࣧ() {
        return this.ㅤࣦࣼࣼ;
    }

    public static int ㅤࣦࣵࣥ(int var0, int var1) {
        if (var1 >= 100) {
            return var0;
        }

        int var2 = (var0 >> 16 & 0xFF) * var1 / 100;
        int var3 = (var0 >> 8 & 0xFF) * var1 / 100;
        var1 = (var0 & 0xFF) * var1 / 100;
        return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var1;
    }

    public static int ㅤࣺ࣬ࣾ(int var0, int var1) {
        return Math.max(var1, (var0 >>> 24) / 2) << 24 | var0 & 16777215;
    }

    public record ㅤࣩࣸࣻ(int canvasFill, int gridLine, int gridAccent, int stripFill, int stripBorder, int panelFill, int panelOutline, int separator, int hoverFill, int text, int textSecondary, int chapterGroupText, int chapterNotStarted, int chapterInProgress, int chapterCompleted, int chapterEmpty, int chapterSelectedFill, int chapterSelectedBar, int scrollbarTrack, int scrollbarThumb, int canvasTitleFill, int toolbarToggleOn, int nodeFillTop, int nodeFillBottom, int nodeFillLockedTop, int nodeFillLockedBottom, int nodeFillCompletedTop, int nodeFillCompletedBottom, int nodeInnerTop, int nodeInnerBottom, int nodeShadow, int nodeOuter, int nodeRingEdge, int nodeDimOverlay, int nodeHoverWash, int nodeStartable, int nodeLocked, int nodeHover, int nodeViewing, int lineDefault, int lineCompleted, int lineUnderlay, int lineChevron, int lineRequires, int lineRequiredFor, int badgeCheckPlate, int nodeFillTechTop, int nodeFillTechBottom, int nodeFillTechLockedTop, int nodeFillTechLockedBottom, int helpKey, int helpDesc) {
        public ㅤࣩࣸࣻ(int canvasFill, int gridLine, int gridAccent, int stripFill, int stripBorder, int panelFill, int panelOutline, int separator, int hoverFill, int text, int textSecondary, int chapterGroupText, int chapterNotStarted, int chapterInProgress, int chapterCompleted, int chapterEmpty, int chapterSelectedFill, int chapterSelectedBar, int scrollbarTrack, int scrollbarThumb, int canvasTitleFill, int toolbarToggleOn, int nodeFillTop, int nodeFillBottom, int nodeFillLockedTop, int nodeFillLockedBottom, int nodeFillCompletedTop, int nodeFillCompletedBottom, int nodeInnerTop, int nodeInnerBottom, int nodeShadow, int nodeOuter, int nodeRingEdge, int nodeDimOverlay, int nodeHoverWash, int nodeStartable, int nodeLocked, int nodeHover, int nodeViewing, int lineDefault, int lineCompleted, int lineUnderlay, int lineChevron, int lineRequires, int lineRequiredFor, int badgeCheckPlate, int nodeFillTechTop, int nodeFillTechBottom, int nodeFillTechLockedTop, int nodeFillTechLockedBottom, int helpKey, int helpDesc) {
            this.canvasFill = canvasFill;
            this.gridLine = gridLine;
            this.gridAccent = gridAccent;
            this.stripFill = stripFill;
            this.stripBorder = stripBorder;
            this.panelFill = panelFill;
            this.panelOutline = panelOutline;
            this.separator = separator;
            this.hoverFill = hoverFill;
            this.text = text;
            this.textSecondary = textSecondary;
            this.chapterGroupText = chapterGroupText;
            this.chapterNotStarted = chapterNotStarted;
            this.chapterInProgress = chapterInProgress;
            this.chapterCompleted = chapterCompleted;
            this.chapterEmpty = chapterEmpty;
            this.chapterSelectedFill = chapterSelectedFill;
            this.chapterSelectedBar = chapterSelectedBar;
            this.scrollbarTrack = scrollbarTrack;
            this.scrollbarThumb = scrollbarThumb;
            this.canvasTitleFill = canvasTitleFill;
            this.toolbarToggleOn = toolbarToggleOn;
            this.nodeFillTop = nodeFillTop;
            this.nodeFillBottom = nodeFillBottom;
            this.nodeFillLockedTop = nodeFillLockedTop;
            this.nodeFillLockedBottom = nodeFillLockedBottom;
            this.nodeFillCompletedTop = nodeFillCompletedTop;
            this.nodeFillCompletedBottom = nodeFillCompletedBottom;
            this.nodeInnerTop = nodeInnerTop;
            this.nodeInnerBottom = nodeInnerBottom;
            this.nodeShadow = nodeShadow;
            this.nodeOuter = nodeOuter;
            this.nodeRingEdge = nodeRingEdge;
            this.nodeDimOverlay = nodeDimOverlay;
            this.nodeHoverWash = nodeHoverWash;
            this.nodeStartable = nodeStartable;
            this.nodeLocked = nodeLocked;
            this.nodeHover = nodeHover;
            this.nodeViewing = nodeViewing;
            this.lineDefault = lineDefault;
            this.lineCompleted = lineCompleted;
            this.lineUnderlay = lineUnderlay;
            this.lineChevron = lineChevron;
            this.lineRequires = lineRequires;
            this.lineRequiredFor = lineRequiredFor;
            this.badgeCheckPlate = badgeCheckPlate;
            this.nodeFillTechTop = nodeFillTechTop;
            this.nodeFillTechBottom = nodeFillTechBottom;
            this.nodeFillTechLockedTop = nodeFillTechLockedTop;
            this.nodeFillTechLockedBottom = nodeFillTechLockedBottom;
            this.helpKey = helpKey;
            this.helpDesc = helpDesc;
        }
    }
}
