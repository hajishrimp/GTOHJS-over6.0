package com.gtolib;

import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestTexture;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public final class ㅤࣩ࣭࣬ {
    public static final Object ㅤࣦࣵࣥ = ㅤࣩ࣭࣬.ㅤࣩࣸࣻ.INSTANCE;
    private final ObjectArrayList<Object> ㅤࣺ࣬ࣾ = new ObjectArrayList();

    public ㅤࣩ࣭࣬ ㅤࣦࣵࣥ(String var1, ㅤࣱࣺࣹ... var2) {
        this.ㅤࣺ࣬ࣾ.add(QuestLine.ㅤࣦࣵࣥ(var1, var2));
        return this;
    }

    public ㅤࣩ࣭࣬ ㅤࣦࣵࣥ() {
        this.ㅤࣺ࣬ࣾ.add(ㅤࣹࣽࣾ.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ);
        return this;
    }

    public ㅤࣩ࣭࣬ ㅤࣺ࣬ࣾ() {
        this.ㅤࣺ࣬ࣾ.add(ㅤࣩ࣭࣬.ㅤࣩࣸࣻ.INSTANCE);
        return this;
    }

    public ㅤࣩ࣭࣬ ㅤࣦࣵࣥ(QuestTexture var1, int var2, int var3) {
        return this.ㅤࣦࣵࣥ(var1, var2, var3, 1);
    }

    public ㅤࣩ࣭࣬ ㅤࣺ࣬ࣾ(QuestTexture var1, int var2, int var3) {
        return this.ㅤࣦࣵࣥ(var1, var2, var3, 0);
    }

    public ㅤࣩ࣭࣬ ㅤ࣮࣭ࣺ(QuestTexture var1, int var2, int var3) {
        return this.ㅤࣦࣵࣥ(var1, var2, var3, 2);
    }

    private ㅤࣩ࣭࣬ ㅤࣦࣵࣥ(QuestTexture var1, int var2, int var3, int var4) {
        this.ㅤࣺ࣬ࣾ.add(new ㅤࣹࣽࣾ.ㅤࣩࣶࣤ(var1, var2, var3, var4));
        return this;
    }

    boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ.isEmpty();
    }

    public ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> ㅤࣦࣵࣥ(String var1, String var2, ObjectList<String> var3) {
        return ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var1, var2, var3);
    }

    public static ObjectList<Object> ㅤࣦࣵࣥ(ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> var0) {
        ObjectArrayList var1 = new ObjectArrayList();

        for (int var2 = 0; var2 < var0.size(); var2++) {
            if (var2 > 0) {
                var1.add(ㅤࣩ࣭࣬.ㅤࣩࣸࣻ.INSTANCE);
            }

            ObjectList var3 = ((ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪)var0.get(var2)).blocks();

            for (int var4 = 0; var4 < var3.size(); var4++) {
                ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ var5 = (ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ)var3.get(var4);
                ㅤࣹࣽࣾ.ㅤࣺࣾࣴ var6;
                var1.add(var5 instanceof ㅤࣹࣽࣾ.ㅤࣺࣾࣴ ? (var6 = (ㅤࣹࣽࣾ.ㅤࣺࣾࣴ)var5).line() : var5);
            }
        }

        return var1;
    }

    public static ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> ㅤࣦࣵࣥ(List<Object> var0, String var1, String var2, ObjectList<String> var3) {
        if (var0.isEmpty()) {
            return ObjectLists.emptyList();
        }

        ObjectArrayList var4 = new ObjectArrayList();
        ObjectArrayList var5 = new ObjectArrayList();

        for (int var6 = 0; var6 < var0.size(); var6++) {
            Object var7;
            if ((var7 = var0.get(var6)) == ㅤࣩ࣭࣬.ㅤࣩࣸࣻ.INSTANCE) {
                if (!var5.isEmpty()) {
                    var4.add(new ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪(ObjectLists.unmodifiable(var5)));
                }

                var5 = new ObjectArrayList();
            } else if (var7 instanceof QuestLine) {
                QuestLine var8;
                (var8 = (QuestLine)var7).ㅤࣦࣵࣥ(var1, var2 + " \u63cf\u8ff0\u7b2c " + var6 + " \u884c", var3);
                var5.add(new ㅤࣹࣽࣾ.ㅤࣺࣾࣴ(var8));
            } else if (var7 instanceof ㅤࣹࣽࣾ.ㅤࣩࣶࣤ) {
                ㅤࣹࣽࣾ.ㅤࣩࣶࣤ var9;
                if ((var9 = (ㅤࣹࣽࣾ.ㅤࣩࣶࣤ)var7).texture() == null) {
                    var3.add(var2 + "\uff1a\u63cf\u8ff0\u56fe\u7247\u7f3a\u5c11\u8d34\u56fe");
                }

                if (var9.width() <= 0 || var9.height() <= 0) {
                    var3.add(var2 + "\uff1a\u63cf\u8ff0\u56fe\u7247\u5c3a\u5bf8\u5fc5\u987b\u4e3a\u6b63\u6570");
                }

                var5.add(var9);
            } else {
                var5.add((ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ)var7);
            }
        }

        if (!var5.isEmpty()) {
            var4.add(new ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪(ObjectLists.unmodifiable(var5)));
        }

        return ObjectLists.unmodifiable(var4);
    }

    public static void ㅤࣦࣵࣥ(ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> var0, Consumer<QuestLine> var1) {
        for (int var2 = 0; var2 < var0.size(); var2++) {
            ObjectList var3 = ((ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪)var0.get(var2)).blocks();

            for (int var4 = 0; var4 < var3.size(); var4++) {
                Object var5;
                if ((var5 = (ㅤࣹࣽࣾ.ㅤࣺࣾࣴ)var3.get(var4)) instanceof ㅤࣹࣽࣾ.ㅤࣺࣾࣴ) {
                    var5 = var5;
                    var1.accept(var5.line());
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> var0, BiConsumer<String, String> var1) {
        ㅤࣦࣵࣥ(var0, var1x -> var1x.ㅤࣦࣵࣥ(var1));
    }

    enum ㅤࣩࣸࣻ {
        INSTANCE;
    }
}
