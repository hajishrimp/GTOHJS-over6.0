package com.gtolib.drone;

import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;

@DataGeneratorScanned
public final class DroneText {
    @RegisterLanguage(cn = "\u65e0\u4eba\u673a\u6a21\u5f0f", en = "Drone mode")
    public static final String ㅤࣦࣵࣥ = "gtocore.drone.mode";
    @RegisterLanguage(cn = "\u4ea4\u4e92\u6a21\u5f0f", en = "Interaction")
    public static final String ㅤࣺ࣬ࣾ = "gtocore.drone.interact";
    @RegisterLanguage(cn = "\u5efa\u6a21\u6a21\u5f0f", en = "Modeling")
    public static final String ㅤ࣮࣭ࣺ = "gtocore.drone.model";
    @RegisterLanguage(cn = "\u89c2\u5bdf\u6a21\u5f0f", en = "Observation")
    public static final String ㅤࣦࣨࣻ = "gtocore.drone.observe";
    @RegisterLanguage(cn = "\u65b9\u5757\u641c\u5bfb", en = "Block search")
    public static final String ㅤ࣯ࣴ࣪ = "gtocore.drone.search";
    @RegisterLanguage(cn = "\u914d\u7f6e\u641c\u5bfb", en = "Configure search")
    public static final String ㅤࣱࣳࣥ = "gtocore.drone.search_configure";
    @RegisterLanguage(cn = "\u5c1a\u672a\u9009\u62e9", en = "Nothing selected")
    public static final String ㅤࣥࣼࣷ = "gtocore.drone.search_empty";
    @RegisterLanguage(cn = "\u65b9\u5757\u6a21\u5f0f", en = "Block mode")
    public static final String ㅤࣹࣳࣷ = "gtocore.drone.search_block";
    @RegisterLanguage(cn = "\u6807\u7b7e\u6a21\u5f0f", en = "Tag mode")
    public static final String ㅤࣲ࣯ࣣ = "gtocore.drone.search_tag";
    @RegisterLanguage(cn = "\u9009\u62e9\u65b9\u5757...", en = "Place a block or drag one from EMI")
    public static final String ㅤࣲࣦࣻ = "gtocore.drone.search_pick";
    @RegisterLanguage(cn = "\u9009\u62e9\u65b9\u5757\u6807\u7b7e...", en = "Select a block tag...")
    public static final String ㅤ࣭ࣤࣳ = "gtocore.drone.search_pick_tag";
    @RegisterLanguage(cn = "\u98de\u884c\u901f\u5ea6", en = "Flight speed")
    public static final String ㅤࣰࣥࣳ = "gtocore.drone.speed";
    @RegisterLanguage(cn = "\u78c1\u94c1\u6a21\u5f0f\uff1a\u5f00", en = "Magnet: ON")
    public static final String ㅤ࣭ࣩࣶ = "gtocore.drone.magnet_on";
    @RegisterLanguage(cn = "\u78c1\u94c1\u6a21\u5f0f\uff1a\u5173", en = "Magnet: OFF")
    public static final String ㅤࣹࣦ࣪ = "gtocore.drone.magnet_off";
    @RegisterLanguage(
        cn = "\u5438\u6536\u65e0\u4eba\u673a\u5468\u56f4 10 \u683c\u534a\u5f84\u5185\u7684\u7ecf\u9a8c\u7403\u4e0e\u6389\u843d\u7269\u3002",
        en = "Absorbs XP orbs and item drops within a 10-block radius of the drone."
    )
    public static final String ㅤࣲࣶࣥ = "gtocore.drone.magnet_tooltip";
    @RegisterLanguage(cn = "\u5efa\u6a21\u9884\u89c8", en = "Model preview")
    public static final String ㅤࣩࣴࣻ = "gtocore.drone.preview";
    @RegisterLanguage(
        cn = "\u6309\u79fb\u52a8\u952e\u79fb\u52a8\u89c6\u89d2\uff0c\u5de6\u952e\u62d6\u52a8\u89c6\u89d2\uff0c\u6eda\u8f6e\u8c03\u6574\u79fb\u52a8\u7075\u654f\u5ea6",
        en = "Use movement keys to move the view, left-drag to rotate, and scroll to adjust movement sensitivity"
    )
    public static final String ㅤ࣮ࣽࣨ = "gtocore.drone.preview_controls";
    @RegisterLanguage(cn = "\u65e0\u4eba\u673a\u7535\u91cf", en = "Drone battery")
    public static final String ㅤࣹ࣪ࣵ = "gtocore.drone.power";
    @RegisterLanguage(cn = "\u65b9\u5f62", en = "Rectangle")
    public static final String ㅤ࣫ࣼࣴ = "gtocore.drone.rectangle";
    @RegisterLanguage(cn = "\u5706\u5f62", en = "Circle")
    public static final String ㅤࣱࣾࣧ = "gtocore.drone.circle";
    @RegisterLanguage(cn = "\u751f\u6210\u9884\u89c8", en = "Build preview")
    public static final String ㅤࣰࣶࣷ = "gtocore.drone.build";
    @RegisterLanguage(cn = "\u5bfc\u51fa\u622a\u56fe...", en = "Export image...")
    public static final String ㅤࣩ࣭ࣨ = "gtocore.drone.capture";
    @RegisterLanguage(cn = "\u622a\u56fe\u6a21\u5f0f", en = "Screenshot")
    public static final String ㅤ࣬ࣾࣨ = "gtocore.drone.capture_image_mode";
    @RegisterLanguage(cn = "\u73af\u7ed5\u5168\u666f\u6a21\u5f0f", en = "Orbit panorama")
    public static final String ㅤࣲ࣮ࣤ = "gtocore.drone.capture_orbit_mode";
    @RegisterLanguage(
        cn = "\u53ef\u6355\u83b7\u9759\u6001\u622a\u56fe\uff1b\u6216\u73af\u7ed5\u5168\u666f\u5bfc\u51fa GIF/APNG \u52a8\u753b\u3002",
        en = "Capture static screenshots or orbit panoramas as GIF/APNG animations."
    )
    public static final String ㅤࣶࣵࣤ = "gtocore.drone.capture_info";
    @RegisterLanguage(
        cn = "\u6b63\u5728\u88c1\u8fb9\u3001\u7f29\u653e\u5e76\u4fdd\u5b58\u622a\u56fe\u2026",
        en = "Cropping, resizing and saving screenshot\u2026"
    )
    public static final String ㅤࣲࣦࣵ = "gtocore.drone.capture_progress";
    @RegisterLanguage(cn = "\u5df2\u53d6\u6d88\u622a\u56fe\u5bfc\u51fa", en = "Screenshot export cancelled")
    public static final String ㅤࣶࣾࣷ = "gtocore.drone.capture_cancelled";
    @RegisterLanguage(cn = "\u89c6\u6781\u89d2 \u03c6\uff08\u5ea6\uff09", en = "Polar angle \u03c6 (degrees)")
    public static final String ㅤ࣬ࣻࣤ = "gtocore.drone.orbit_polar";
    @RegisterLanguage(cn = "\u6309 \u03c6 \u5bf9\u51c6\u4e2d\u5fc3\u8f74", en = "Aim at center axis using \u03c6")
    public static final String ㅤࣶࣻࣧ = "gtocore.drone.orbit_align";
    @RegisterLanguage(cn = "\u65cb\u8f6c\u5468\u671f\uff08\u79d2/\u5708\uff09", en = "Orbit period (seconds)")
    public static final String ㅤࣳࣥࣸ = "gtocore.drone.orbit_seconds";
    @RegisterLanguage(cn = "\u52a8\u753b\u5e27\u95f4\u9694\uff08\u6beb\u79d2\uff09", en = "Frame interval (ms)")
    public static final String ㅤࣺ࣪ࣼ = "gtocore.drone.orbit_interval";
    @RegisterLanguage(cn = "\u52a8\u753b\u683c\u5f0f", en = "Format")
    public static final String ㅤࣶࣹࣳ = "gtocore.drone.orbit_format";
    @RegisterLanguage(cn = "\u538b\u7f29\u8d28\u91cf\uff081\u2013100\uff09", en = "Compression quality (1\u2013100)")
    public static final String ㅤ࣯࣫ࣼ = "gtocore.drone.orbit_quality";
    @RegisterLanguage(cn = "\u6700\u7ec8\u5bbd\u5ea6\uff080 \u81ea\u52a8\uff09", en = "Final width (0 = auto)")
    public static final String ㅤࣣࣻ࣬ = "gtocore.drone.orbit_width";
    @RegisterLanguage(cn = "\u6700\u7ec8\u9ad8\u5ea6\uff080 \u81ea\u52a8\uff09", en = "Final height (0 = auto)")
    public static final String ㅤࣩࣨࣴ = "gtocore.drone.orbit_height";
    @RegisterLanguage(cn = "\u5f00\u59cb\u5bfc\u51fa", en = "Start export")
    public static final String ㅤ࣮࣮ࣷ = "gtocore.drone.orbit_start";
    @RegisterLanguage(
        cn = "\u4f7f\u7528\u79fb\u52a8\u952e\u79fb\u52a8\u89c6\u89d2\uff0c\u5de6\u952e\u62d6\u52a8\u89c6\u89d2\uff0c\u6eda\u8f6e\u8c03\u6574\u79fb\u52a8\u7075\u654f\u5ea6",
        en = "Use movement keys to move the view, left-drag to rotate, and scroll to adjust movement sensitivity"
    )
    public static final String ㅤࣲࣹ࣬ = "gtocore.drone.orbit_info";
    @RegisterLanguage(
        cn = "\u8bf7\u8f93\u5165 0.1\u20133600 \u79d2/\u5708\u30011\u201360000 \u6beb\u79d2\u5e27\u95f4\u9694\uff0c\u4e14\u6bcf\u5708\u4e3a 2\u20133600 \u5e27\u3002",
        en = "Enter 0.1\u20133600 seconds per orbit and a 1\u201360000 ms frame interval, with 2\u20133600 frames per orbit."
    )
    public static final String ㅤࣾࣼࣼ = "gtocore.drone.orbit_invalid";
    @RegisterLanguage(
        cn = "\u5f53\u524d\u76f8\u673a\u4f4d\u4e8e\u7ed3\u6784\u4e2d\u5fc3\u8f74\u4e0a\uff0c\u8bf7\u5728\u53f3\u4fa7\u9884\u89c8\u4e2d\u6a2a\u5411\u79fb\u52a8\u76f8\u673a\u3002",
        en = "The camera is on the structure's center axis. Move sideways in the preview on the right."
    )
    public static final String ㅤ࣮ࣩࣳ = "gtocore.drone.orbit_position";
    @RegisterLanguage(cn = "\u6b63\u5728\u5bfc\u51fa\u73af\u7ed5\u52a8\u753b\uff1a%s / %s \u5e27", en = "Exporting orbit: %s / %s frames")
    public static final String ㅤࣥࣨࣻ = "gtocore.drone.orbit_progress";
    @RegisterLanguage(
        cn = "\u6b63\u5728\u88c1\u8fb9\u3001\u7f29\u653e\u5e76\u538b\u7f29\u73af\u7ed5\u52a8\u753b\u2026",
        en = "Cropping, resizing and compressing orbit animation\u2026"
    )
    public static final String ㅤ࣯ࣸࣨ = "gtocore.drone.orbit_compressing";
    @RegisterLanguage(cn = "\u73af\u7ed5\u52a8\u753b\u5df2\u4fdd\u5b58\u81f3 %s", en = "Orbit animation saved to %s")
    public static final String ㅤࣼࣨࣽ = "gtocore.drone.orbit_saved";
    @RegisterLanguage(cn = "\u5df2\u53d6\u6d88\u73af\u7ed5\u5bfc\u51fa", en = "Orbit export cancelled")
    public static final String ㅤࣣࣸࣴ = "gtocore.drone.orbit_cancelled";
    @RegisterLanguage(cn = "\u5bfc\u51fa\u5206\u8fa8\u7387", en = "Export resolution")
    public static final String ㅤࣦࣻࣧ = "gtocore.drone.capture_resolution";
    @RegisterLanguage(cn = "1\u00d7\uff08\u5f53\u524d\u5206\u8fa8\u7387\uff09", en = "1\u00d7 (current resolution)")
    public static final String ㅤࣲ࣮࣭ = "gtocore.drone.capture_original";
    @RegisterLanguage(cn = "%s\u00d7", en = "%s\u00d7")
    public static final String ㅤࣧࣼࣤ = "gtocore.drone.capture_scale";
    @RegisterLanguage(
        cn = "\u500d\u7387\u540c\u65f6\u4f5c\u7528\u4e8e\u56fe\u7247\u5bbd\u548c\u9ad8\uff0c\u4ec5\u5f71\u54cd\u5bfc\u51fa\u622a\u56fe\uff0c\u4e0d\u5f71\u54cd\u9884\u89c8\u3002",
        en = "Scales both image width and height. Only affects exported images, not the preview."
    )
    public static final String ㅤࣰࣹࣳ = "gtocore.drone.capture_resolution_info";
    @RegisterLanguage(
        cn = "\u8b66\u544a\uff1a%s\u00d7 \u5bfc\u51fa\u5c06\u751f\u6210 %s \u500d\u50cf\u7d20\uff0c\u9700\u8981\u66f4\u591a\u663e\u5b58\u548c\u5185\u5b58\uff0c\u53ef\u80fd\u9020\u6210\u957f\u65f6\u95f4\u5361\u987f\u6216\u5185\u5b58\u4e0d\u8db3\u3002\u8bf7\u6839\u636e\u786c\u4ef6\u914d\u7f6e\u9009\u62e9\uff0c\u914d\u7f6e\u8f83\u4f4e\u65f6\u5efa\u8bae\u964d\u4f4e\u500d\u7387\u3002",
        en = "Warning: %s\u00d7 export produces %s times as many pixels, requires more VRAM and RAM, and may cause long freezes or run out of memory. Choose a scale suited to your hardware; use a lower scale on less powerful systems."
    )
    public static final String ㅤࣲࣺ࣬ = "gtocore.drone.capture_warning";
    @RegisterLanguage(
        cn = "\u65e0\u6cd5\u5bfc\u51fa %s \u00d7 %s \u622a\u56fe\uff1a\u8d85\u8fc7\u5f53\u524d\u663e\u5361\u6216\u56fe\u50cf\u5927\u5c0f\u9650\u5236\uff0c\u8bf7\u964d\u4f4e\u500d\u7387\u6216\u7f29\u5c0f\u9884\u89c8\u9762\u677f\u3002",
        en = "Cannot export a %s \u00d7 %s image: it exceeds your GPU or image size limits. Lower the scale or shrink the preview panel."
    )
    public static final String ㅤࣰࣱࣽ = "gtocore.drone.capture_too_large";
    @RegisterLanguage(cn = "\u9000\u51fa\u65e0\u4eba\u673a", en = "Exit drone")
    public static final String ㅤ࣪ࣴ࣪ = "gtocore.drone.exit";
    @RegisterLanguage(cn = "\u5de6\u952e\u9009\u951a\u70b9 1\uff0c\u53f3\u952e\u9009\u951a\u70b9 2", en = "Left click: anchor 1; right click: anchor 2")
    public static final String ㅤࣲࣵࣴ = "gtocore.drone.anchors";
    @RegisterLanguage(
        cn = "\u9009\u533a\u8d85\u8fc7\u5f53\u524d\u65e0\u4eba\u673a\u7684\u5927\u5c0f\u4e0a\u9650\uff08%s \u683c\uff09",
        en = "Selection exceeds this drone's size limit (%s blocks)"
    )
    public static final String ㅤࣰࣦࣸ = "gtocore.drone.too_large";
    @RegisterLanguage(cn = "\u6b63\u5728\u8bfb\u53d6\u533a\u5757\uff1a%s / %s", en = "Reading chunks: %s / %s")
    public static final String ㅤࣣࣾࣤ = "gtocore.drone.loading";
    @RegisterLanguage(cn = "\u9884\u89c8\u5df2\u5c31\u7eea\uff1a%s \u4e2a\u65b9\u5757", en = "Preview ready: %s blocks")
    public static final String ㅤࣶࣶ࣫ = "gtocore.drone.ready";
    @RegisterLanguage(cn = "\u6b63\u5728\u6784\u5efa\u4e09\u7ef4\u573a\u666f\u2026", en = "Building the 3D scene\u2026")
    public static final String ㅤࣴ࣫ࣧ = "gtocore.drone.preparing";
    @RegisterLanguage(
        cn = "\u533a\u5757\u8bfb\u53d6\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u751f\u6210\u9884\u89c8",
        en = "Chunk loading failed; rebuild the preview"
    )
    public static final String ㅤ࣭ࣺࣧ = "gtocore.drone.failed";
    @RegisterLanguage(cn = "\u622a\u56fe\u5df2\u4fdd\u5b58\u81f3 %s", en = "Image saved to %s")
    public static final String ㅤࣱࣲࣼ = "gtocore.drone.saved";
    @RegisterLanguage(cn = "\u622a\u56fe\u4fdd\u5b58\u5931\u8d25\uff0c\u8be6\u60c5\u89c1\u65e5\u5fd7", en = "Could not save the image; see the log")
    public static final String ㅤࣲ࣭࣫ = "gtocore.drone.save_failed";
    @RegisterLanguage(cn = "%s / %s EU\uff084 EU/\u79d2\uff09", en = "%s / %s EU (4 EU/s)")
    public static final String ㅤࣹࣴࣼ = "gtocore.drone.charge";
    @RegisterLanguage(
        cn = "\u6309\u4f4f %s \u64cd\u4f5c\u9762\u677f\uff1b\u98de\u884c\u65f6\u6309 Esc \u8fd4\u56de",
        en = "Hold %s to edit panels; Esc while flying: return"
    )
    public static final String ㅤࣦ࣯࣫ = "gtocore.drone.controls";
    @RegisterLanguage(
        cn = "\u89c2\u5bdf\uff1a\u5de6\u952e\u5b9e\u4f53\u9644\u8eab\uff0c\u6f5c\u884c\u952e\u79bb\u5f00\u9644\u8eab",
        en = "Observe: left click an entity to spectate; sneak to detach"
    )
    public static final String ㅤ࣭ࣵࣥ = "gtocore.drone.spectate";
    @RegisterLanguage(
        cn = "\u65e0\u4eba\u673a\u6a21\u5f0f\u6bcf\u79d2\u6d88\u8017 4 EU\uff0c\u53ef\u4ee5\u8fdb\u884c\u8fdc\u7a0b\u64cd\u7eb5\u3001\u653b\u51fb\u3001\u89c2\u5bdf\u62163D\u865a\u62df\u573a\u666f\u6784\u5efa\u3002",
        en = "Drone mode consumes 4 EU per second, allowing remote control, attack, observation, or 3D virtual scene construction."
    )
    public static final String TOOLTIP = "gtocore.drone.tooltip";
    @RegisterLanguage(
        cn = "\u53ef\u91cd\u94f8\u795e\u5316\u8bcd\u6761\u4ee5\u6539\u53d8\u653b\u51fb\u6a21\u5f0f\u3002",
        en = "Reforging the Apotheosis attribute can change the attack mode."
    )
    public static final String TOOLTIP1 = "gtocore.drone.tooltip.1";

    private DroneText() {
    }
}
