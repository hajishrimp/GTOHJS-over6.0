package com.gtolib.quest.client;

import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤ࣫࣬ࣳ;
import com.gtolib.ㅤ࣮ࣣ࣪;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestBookSettings;
import com.gtolib.api.quest.QuestChapter;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.Task;
import com.gtolib.api.rule.RulePreset;
import com.gtolib.quest.client.book.QuestBookScreen;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@OnlyIn(Dist.CLIENT)
public final class ClientQuestData {
    @Nullable
    private static ㅤࣱࣤࣸ ㅤࣦࣵࣥ;
    private static int ㅤࣺ࣬ࣾ;
    @Nullable
    private static RulePreset ㅤ࣮࣭ࣺ;
    @Nullable
    private static Runnable ㅤࣦࣨࣻ;

    private ClientQuestData() {
    }

    public static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
        var0.ㅤࣦࣵࣥ(ㅤ࣮࣭ࣺ);
        ㅤࣦࣵࣥ = var0;
        ㅤࣺ࣬ࣾ++;
        Runnable var1 = ㅤࣦࣨࣻ;
        ㅤࣦࣨࣻ = null;
        if (var1 != null) {
            var1.run();
        }
    }

    @Internal
    public static void ㅤࣦࣵࣥ(Runnable var0) {
        ㅤࣦࣨࣻ = var0;
    }

    @Nullable
    public static RulePreset ㅤࣦࣵࣥ() {
        return ㅤ࣮࣭ࣺ;
    }

    public static void ㅤࣦࣵࣥ(@Nullable RulePreset var0) {
        ㅤ࣮࣭ࣺ = var0;
        if (ㅤࣦࣵࣥ != null) {
            ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var0);
        }

        ㅤࣺ࣬ࣾ++;
    }

    public static void ㅤࣦࣵࣥ(ObjectList<ㅤ࣮ࣣ࣪> var0) {
        ㅤࣱࣤࣸ var1 = ㅤࣦࣵࣥ;
        if (ㅤࣦࣵࣥ != null && !var0.isEmpty()) {
            for (int var2 = 0; var2 < var0.size(); var2++) {
                var1.ㅤࣦࣵࣥ((ㅤ࣮ࣣ࣪)var0.get(var2));
            }

            ㅤࣺ࣬ࣾ++;
        }
    }

    public static void ㅤࣦࣵࣥ(int var0) {
        if (QuestBook.isReady() && var0 >= 0 && var0 < QuestBook.ㅤ࣭ࣤࣳ()) {
            QuestObject var1;
            if (!(var1 = QuestBook.ㅤࣦࣵࣥ(var0)).ㅤ࣮ࣽࣨ()) {
                if (var1 instanceof Task) {
                    ㅤ࣫࣬ࣳ.ㅤࣦࣵࣥ(var1, QuestLang.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ(), false);
                } else if (var1 instanceof Quest) {
                    ㅤ࣫࣬ࣳ.ㅤࣦࣵࣥ(var1, QuestLang.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ(), false);
                } else if (var1 instanceof QuestChapter) {
                    ㅤ࣫࣬ࣳ.ㅤࣦࣵࣥ(var1, QuestLang.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ(), true);
                } else {
                    if (var1 instanceof QuestBookSettings) {
                        ㅤ࣫࣬ࣳ.ㅤࣦࣵࣥ(var1, QuestLang.ㅤࣦࣨࣻ.ㅤ࣮࣭ࣺ(), true);
                    }
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ItemStack var0, Component var1) {
        ㅤ࣫࣬ࣳ.ㅤࣦࣵࣥ(var0, var1);
    }

    public static void ㅤࣺ࣬ࣾ(int var0) {
        QuestBookScreen.open(var0);
    }

    @Nullable
    public static ㅤࣱࣤࣸ ㅤࣺ࣬ࣾ() {
        return ㅤࣦࣵࣥ;
    }

    public static int ㅤ࣮࣭ࣺ() {
        return ㅤࣺ࣬ࣾ;
    }

    public static UUID ㅤࣦࣨࣻ() {
        LocalPlayer var0;
        return (var0 = Minecraft.getInstance().player) == null ? Util.NIL_UUID : var0.getUUID();
    }

    public static void clear() {
        ㅤࣦࣵࣥ = null;
        ㅤࣦࣨࣻ = null;
        ㅤࣺ࣬ࣾ++;
    }
}
