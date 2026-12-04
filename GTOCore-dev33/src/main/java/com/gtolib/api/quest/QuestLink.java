package com.gtolib.api.quest;

import it.unimi.dsi.fastutil.objects.ObjectList;

public final class QuestLink implements QuestDependency {
    private final Quest ㅤࣺ࣬ࣾ;
    private double ㅤ࣮࣭ࣺ;
    private double ㅤࣦࣨࣻ;
    QuestChapter ㅤࣦࣵࣥ;

    private QuestLink(Quest var1, double var2, double var4) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = var4;
    }

    public static QuestLink of(Quest var0, double var1, double var3) {
        return new QuestLink(var0, var1, var3);
    }

    void ㅤࣦࣵࣥ(double var1, double var3) {
        this.ㅤ࣮࣭ࣺ = var1;
        this.ㅤࣦࣨࣻ = var3;
    }

    void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.add("\u7ae0\u8282 " + this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ() + " \u7684\u4efb\u52a1\u94fe\u63a5\u76ee\u6807\u4e3a\u7a7a");
        } else {
            if (this.ㅤࣺ࣬ࣾ.ㅤࣲࣵࣴ() < 0) {
                var1.add("\u7ae0\u8282 " + this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ() + " \u7684\u4efb\u52a1\u94fe\u63a5\u6307\u5411\u672a\u767b\u8bb0\u7684\u4efb\u52a1");
            }
        }
    }

    public QuestChapter ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public Quest target() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public QuestObject ㅤ࣪ࣴ࣪() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public double ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public double ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣨࣻ;
    }
}
