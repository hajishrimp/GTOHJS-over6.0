package com.gtolib.api.quest;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class QuestLang {
    private static final ObjectArrayList<QuestLang> ㅤࣳࣥࣸ = new ObjectArrayList();
    public static final QuestLang ㅤࣦࣵࣥ = ㅤࣦࣵࣥ("gtocore.questbook.toast.task", "\u76ee\u6807\u5df2\u5b8c\u6210\uff01");
    public static final QuestLang ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ("gtocore.questbook.toast.quest", "\u4efb\u52a1\u5df2\u5b8c\u6210\uff01");
    public static final QuestLang ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ("gtocore.questbook.toast.chapter", "\u7ae0\u8282\u5df2\u5b8c\u6210\uff01");
    public static final QuestLang ㅤࣦࣨࣻ = ㅤࣦࣵࣥ("gtocore.questbook.toast.book", "\u5168\u90e8\u7ae0\u8282\u5df2\u5b8c\u6210\uff01");
    public static final QuestLang ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ("gtocore.questbook.optional", "\u53ef\u9009");
    public static final QuestLang ㅤࣱࣳࣥ = ㅤࣦࣵࣥ("gtocore.questbook.repeatable", "\u53ef\u91cd\u590d");
    public static final QuestLang ㅤࣥࣼࣷ = ㅤࣦࣵࣥ("gtocore.questbook.completed_times", "\u5df2\u5b8c\u6210 %s \u6b21");
    public static final QuestLang ㅤࣹࣳࣷ = ㅤࣦࣵࣥ("gtocore.questbook.locked", "\u5df2\u9501\u5b9a");
    public static final QuestLang ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ("gtocore.questbook.locked.dependencies", "\u9700\u8981\u5148\u5b8c\u6210\u524d\u7f6e\u4efb\u52a1");
    public static final QuestLang ㅤࣲࣦࣻ = ㅤࣦࣵࣥ("gtocore.questbook.locked.cooldown", "\u51b7\u5374\u4e2d\uff0c%s \u540e\u53ef\u518d\u6b21\u5b8c\u6210");
    public static final QuestLang ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ("gtocore.questbook.locked.team", "\u4efb\u52a1\u8fdb\u5ea6\u5df2\u88ab\u9501\u5b9a");
    public static final QuestLang ㅤࣰࣥࣳ = ㅤࣦࣵࣥ("gtocore.questbook.rewards_blocked", "\u5956\u52b1\u5df2\u88ab\u5c01\u9501");
    public static final QuestLang ㅤ࣭ࣩࣶ = ㅤࣦࣵࣥ("gtocore.questbook.item_count", "%s \u00d7%s");
    public static final QuestLang ㅤࣹࣦ࣪ = ㅤࣦࣵࣥ("gtocore.questbook.task.item_tag", "\u4efb\u610f %s");
    public static final QuestLang ㅤࣲࣶࣥ = ㅤࣦࣵࣥ("gtocore.questbook.task.item_any", "%s \u7b49\u4efb\u4e00\u7269\u54c1");
    public static final QuestLang ㅤࣩࣴࣻ = ㅤࣦࣵࣥ("gtocore.questbook.task.checkmark", "\u786e\u8ba4\u5b8c\u6210");
    public static final QuestLang ㅤ࣮ࣽࣨ = ㅤࣦࣵࣥ("gtocore.questbook.task.dimension", "\u524d\u5f80\uff1a%s");
    public static final QuestLang ㅤࣹ࣪ࣵ = ㅤࣦࣵࣥ("gtocore.questbook.task.stat", "%s \u8fbe\u5230 %s");
    public static final QuestLang ㅤ࣫ࣼࣴ = ㅤࣦࣵࣥ("gtocore.questbook.task.kill", "\u51fb\u6740 %s");
    public static final QuestLang ㅤࣱࣾࣧ = ㅤࣦࣵࣥ("gtocore.questbook.task.kill_count", "\u51fb\u6740 %s \u00d7%s");
    public static final QuestLang ㅤࣰࣶࣷ = ㅤࣦࣵࣥ("gtocore.questbook.task.mod", "\u5df2\u5b89\u88c5\u6a21\u7ec4\uff1a%s");
    public static final QuestLang ㅤࣩ࣭ࣨ = ㅤࣦࣵࣥ("gtocore.questbook.task.structure", "\u627e\u5230\u7ed3\u6784\uff1a%s");
    public static final QuestLang ㅤ࣬ࣾࣨ = ㅤࣦࣵࣥ("gtocore.questbook.task.observe", "\u89c2\u5bdf\uff1a%s");
    public static final QuestLang ㅤࣲ࣮ࣤ = ㅤࣦࣵࣥ("gtocore.questbook.reward.xp", "%s \u70b9\u7ecf\u9a8c");
    public static final QuestLang ㅤࣶࣵࣤ = ㅤࣦࣵࣥ("gtocore.questbook.reward.xp_levels", "%s \u7ea7\u7ecf\u9a8c");
    public static final QuestLang ㅤࣲࣦࣵ = ㅤࣦࣵࣥ("gtocore.questbook.reward.command", "\u6267\u884c\u547d\u4ee4");
    public static final QuestLang ㅤࣶࣾࣷ = ㅤࣦࣵࣥ("gtocore.questbook.reward.table", "\u5956\u52b1\u8868");
    public static final QuestLang ㅤ࣬ࣻࣤ = ㅤࣦࣵࣥ("gtocore.questbook.reward.team", "\u961f\u4f0d\u5956\u52b1");
    public static final QuestLang ㅤࣶࣻࣧ = ㅤࣦࣵࣥ("gtocore.questbook.reward.personal", "\u4e2a\u4eba\u5956\u52b1");
    private final String ㅤࣺ࣪ࣼ;
    private final String ㅤࣶࣹࣳ;
    private final Component ㅤ࣯࣫ࣼ;

    private QuestLang(String var1, String var2) {
        this.ㅤࣺ࣪ࣼ = var1;
        this.ㅤࣶࣹࣳ = var2;
        this.ㅤ࣯࣫ࣼ = Component.translatableWithFallback(var1, var2);
    }

    public static QuestLang ㅤࣦࣵࣥ(String var0, String var1) {
        QuestLang var2 = new QuestLang(var0, var1);
        ㅤࣳࣥࣸ.add(var2);
        return var2;
    }

    public String ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤࣶࣹࣳ;
    }

    public Component ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    public MutableComponent ㅤࣦࣵࣥ(Object... var1) {
        return Component.translatableWithFallback(this.ㅤࣺ࣪ࣼ, this.ㅤࣶࣹࣳ, var1);
    }

    static void ㅤࣦࣵࣥ(BiConsumer<String, String> var0) {
        for (int var1 = 0; var1 < ㅤࣳࣥࣸ.size(); var1++) {
            QuestLang var2 = (QuestLang)ㅤࣳࣥࣸ.get(var1);
            var0.accept(var2.ㅤࣺ࣪ࣼ, var2.ㅤࣶࣹࣳ);
        }
    }
}
