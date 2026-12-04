package com.gtolib.api.quest;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public final class QuestImage {
    @Nullable
    private final QuestTexture ㅤ࣮࣭ࣺ;
    @Nullable
    private final double ㅤࣦࣨࣻ;
    private final double ㅤ࣯ࣴ࣪;
    private final double ㅤࣱࣳࣥ;
    private final double ㅤࣥࣼࣷ;
    private double ㅤࣹࣳࣷ;
    private int ㅤࣲ࣯ࣣ = 16777215;
    private int ㅤࣲࣦࣻ = 255;
    private int ㅤ࣭ࣤࣳ;
    private boolean ㅤࣰࣥࣳ;
    private final ObjectArrayList<QuestLine> ㅤ࣭ࣩࣶ = new ObjectArrayList();
    @Nullable
    private String ㅤࣹࣦ࣪;
    @Nullable
    private Quest ㅤࣲࣶࣥ;
    QuestChapter ㅤࣦࣵࣥ;
    int ㅤࣺ࣬ࣾ = -1;

    private QuestImage(@Nullable QuestTexture var1, double var2, double var4, double var6, double var8) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var2;
        this.ㅤ࣯ࣴ࣪ = var4;
        this.ㅤࣱࣳࣥ = var6;
        this.ㅤࣥࣼࣷ = var8;
    }

    public static QuestImage of(QuestTexture var0, double var1, double var3, double var5, double var7) {
        return new QuestImage(var0, var1, var3, var5, var7);
    }

    public QuestImage ㅤࣦࣵࣥ(double var1) {
        this.ㅤࣹࣳࣷ = var1;
        return this;
    }

    public QuestImage ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣲ࣯ࣣ = var1 & 16777215;
        return this;
    }

    public QuestImage ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤࣲࣦࣻ = var1;
        return this;
    }

    public QuestImage ㅤ࣮࣭ࣺ(int var1) {
        this.ㅤ࣭ࣤࣳ = var1;
        return this;
    }

    public QuestImage ㅤࣦࣵࣥ() {
        this.ㅤࣰࣥࣳ = true;
        return this;
    }

    public QuestImage ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        this.ㅤ࣭ࣩࣶ.add(QuestLine.ㅤࣦࣵࣥ(var1, var2));
        return this;
    }

    public QuestImage ㅤࣦࣵࣥ(String var1) {
        this.ㅤࣹࣦ࣪ = var1;
        return this;
    }

    public QuestImage ㅤࣦࣵࣥ(Quest var1) {
        this.ㅤࣲࣶࣥ = var1;
        return this;
    }

    void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        String var2 = "\u7ae0\u8282 " + this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ() + " \u7684\u7b2c " + this.ㅤࣺ࣬ࣾ + " \u5f20\u56fe\u7247";
        if (this.ㅤ࣮࣭ࣺ == null) {
            var1.add(var2 + "\u7f3a\u5c11\u8d34\u56fe");
        }

        if (this.ㅤࣱࣳࣥ <= 0.0 || this.ㅤࣥࣼࣷ <= 0.0) {
            var1.add(var2 + "\u5c3a\u5bf8\u5fc5\u987b\u4e3a\u6b63\u6570");
        }

        if (this.ㅤࣲࣦࣻ < 0 || this.ㅤࣲࣦࣻ > 255) {
            var1.add(var2 + "\u900f\u660e\u5ea6\u8d85\u51fa 0~255");
        }

        if (this.ㅤࣲࣶࣥ != null && this.ㅤࣲࣶࣥ.ㅤࣲࣵࣴ() < 0) {
            var1.add(var2 + "\u7684\u663e\u793a\u6761\u4ef6\u6307\u5411\u672a\u767b\u8bb0\u7684\u4efb\u52a1");
        }

        for (int var3 = 0; var3 < this.ㅤ࣭ࣩࣶ.size(); var3++) {
            ((QuestLine)this.ㅤ࣭ࣩࣶ.get(var3)).ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ(), var2 + "\u60ac\u505c\u6587\u5b57", var1);
        }
    }

    void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        for (int var2 = 0; var2 < this.ㅤ࣭ࣩࣶ.size(); var2++) {
            ((QuestLine)this.ㅤ࣭ࣩࣶ.get(var2)).ㅤࣦࣵࣥ(var1);
        }
    }

    public QuestChapter ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Nullable
    public QuestTexture ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Nullable
    public double ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ;
    }

    public double ㅤ࣯ࣴ࣪() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public double ㅤࣱࣳࣥ() {
        return this.ㅤࣱࣳࣥ;
    }

    public double ㅤࣥࣼࣷ() {
        return this.ㅤࣥࣼࣷ;
    }

    public double ㅤࣹࣳࣷ() {
        return this.ㅤࣹࣳࣷ;
    }

    public int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public int ㅤࣲࣦࣻ() {
        return this.ㅤࣲࣦࣻ;
    }

    public int ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    public boolean ㅤࣰࣥࣳ() {
        return this.ㅤࣰࣥࣳ;
    }

    public ObjectList<Component> ㅤ࣭ࣩࣶ() {
        return QuestLine.ㅤࣦࣵࣥ(this.ㅤ࣭ࣩࣶ);
    }

    @Nullable
    public String ㅤࣹࣦ࣪() {
        return this.ㅤࣹࣦ࣪;
    }

    @Nullable
    public Quest ㅤࣲࣶࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    public boolean ㅤࣩࣴࣻ() {
        return this.ㅤࣹࣦ࣪ != null || !this.ㅤ࣭ࣩࣶ.isEmpty();
    }
}
