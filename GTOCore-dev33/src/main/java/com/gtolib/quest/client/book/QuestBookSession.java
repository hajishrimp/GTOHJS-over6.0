package com.gtolib.quest.client.book;

import com.gregtechceu.gtceu.uipro.utils.UIPreferences;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestChapter;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class QuestBookSession {
    private static final String ㅤࣦࣵࣥ = "gtocore.questbook.canvas.dark";
    private static int ㅤࣺ࣬ࣾ = -1;
    private static byte ㅤ࣮࣭ࣺ = -1;
    private static String ㅤࣦࣨࣻ = "";
    private static boolean ㅤ࣯ࣴ࣪;
    @Nullable
    private static float[][] ㅤࣱࣳࣥ;

    private QuestBookSession() {
    }

    public static int ㅤࣦࣵࣥ() {
        return ㅤࣺ࣬ࣾ;
    }

    public static void ㅤࣦࣵࣥ(int var0) {
        ㅤࣺ࣬ࣾ = var0;
    }

    public static boolean ㅤࣺ࣬ࣾ() {
        if (ㅤ࣮࣭ࣺ < 0) {
            ㅤ࣮࣭ࣺ = (byte)(Boolean.parseBoolean(UIPreferences.get("gtocore.questbook.canvas.dark", "false")) ? 1 : 0);
        }

        return ㅤ࣮࣭ࣺ == 1;
    }

    public static void ㅤࣦࣵࣥ(boolean var0) {
        ㅤ࣮࣭ࣺ = (byte)(var0 ? 1 : 0);
        UIPreferences.put("gtocore.questbook.canvas.dark", Boolean.toString(var0));
    }

    public static boolean ㅤ࣮࣭ࣺ() {
        return ㅤ࣯ࣴ࣪;
    }

    public static void ㅤࣺ࣬ࣾ(boolean var0) {
        ㅤ࣯ࣴ࣪ = var0;
    }

    public static String ㅤࣦࣨࣻ() {
        return ㅤࣦࣨࣻ;
    }

    public static void ㅤࣦࣵࣥ(String var0) {
        ㅤࣦࣨࣻ = var0;
    }

    @Nullable
    public static float[] ㅤࣺ࣬ࣾ(int var0) {
        float[][] var1 = ㅤࣱࣳࣥ;
        return ㅤࣱࣳࣥ != null && var0 >= 0 && var0 < var1.length ? var1[var0] : null;
    }

    public static void ㅤࣦࣵࣥ(int var0, float var1, float var2, float var3) {
        int var4 = QuestBook.chapters().size();
        if (var0 >= 0 && var0 < var4) {
            if (ㅤࣱࣳࣥ == null || ㅤࣱࣳࣥ.length != var4) {
                ㅤࣱࣳࣥ = new float[var4][];
            }

            float[] var5;
            if ((var5 = ㅤࣱࣳࣥ[var0]) == null) {
                var5 = new float[3];
                ㅤࣱࣳࣥ[var0] = var5;
            }

            var5[0] = var1;
            var5[1] = var2;
            var5[2] = var3;
        }
    }

    public static void remapChapters(String[] var0) {
        ObjectList var1 = QuestBook.chapters();
        float[][] var2 = ㅤࣱࣳࣥ;
        int var3 = ㅤࣺ࣬ࣾ;
        ㅤࣺ࣬ࣾ = -1;
        ㅤࣱࣳࣥ = null;

        for (int var4 = 0; var4 < var1.size(); var4++) {
            String var5 = ((QuestChapter)var1.get(var4)).ㅤࣦࣨࣻ();

            for (int var6 = 0; var6 < var0.length; var6++) {
                if (var5.equals(var0[var6])) {
                    if (var6 == var3) {
                        ㅤࣺ࣬ࣾ = var4;
                    }

                    float[] var7;
                    if ((var7 = var2 != null && var6 < var2.length ? var2[var6] : null) != null) {
                        ㅤࣦࣵࣥ(var4, var7[0], var7[1], var7[2]);
                    }
                    break;
                }
            }
        }
    }

    public static void clear() {
        ㅤࣺ࣬ࣾ = -1;
        ㅤࣦࣨࣻ = "";
        ㅤࣱࣳࣥ = null;
    }
}
