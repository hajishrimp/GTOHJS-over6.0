package com.gtolib;

import com.gregtechceu.gtceu.uipro.canvas.ScreenPen;
import com.gtolib.quest.client.book.QuestIconRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
final class ㅤࣣࣴ࣬ {
    int ㅤࣦࣵࣥ;
    int ㅤࣺ࣬ࣾ;
    double ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ;
    int ㅤ࣯ࣴ࣪;
    int ㅤࣱࣳࣥ;
    int ㅤࣥࣼࣷ;
    double ㅤࣹࣳࣷ = 1.0;
    float ㅤࣲ࣯ࣣ;
    float ㅤࣲࣦࣻ;
    double ㅤ࣭ࣤࣳ;
    double ㅤࣰࣥࣳ;
    double ㅤ࣭ࣩࣶ;
    double ㅤࣹࣦ࣪;
    double ㅤࣲࣶࣥ;
    double ㅤࣩࣴࣻ;
    double ㅤ࣮ࣽࣨ;
    private boolean ㅤࣹ࣪ࣵ;

    boolean ㅤࣦࣵࣥ(ScreenPen var1) {
        int var2 = var1.x(0.0);
        int var3 = var1.y(0.0);
        double var4 = var1.pixelsPerUnit();
        Matrix4f var6;
        float var7 = (var6 = var1.graphics().pose().last().pose()).m30();
        float var11 = var6.m31();
        double var9 = QuestIconRenderer.ㅤࣦࣵࣥ();
        boolean var8 = !this.ㅤࣹ࣪ࣵ
            || var2 != this.ㅤࣦࣵࣥ
            || var3 != this.ㅤࣺ࣬ࣾ
            || var4 != this.ㅤ࣮࣭ࣺ
            || var7 != this.ㅤࣲ࣯ࣣ
            || var11 != this.ㅤࣲࣦࣻ
            || var9 != this.ㅤࣹࣳࣷ;
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣺ࣬ࣾ = var3;
        this.ㅤ࣮࣭ࣺ = var4;
        this.ㅤࣲ࣯ࣣ = var7;
        this.ㅤࣲࣦࣻ = var11;
        this.ㅤࣹࣳࣷ = var9;
        this.ㅤࣦࣨࣻ = var1.clipLeft();
        this.ㅤ࣯ࣴ࣪ = var1.clipTop();
        this.ㅤࣱࣳࣥ = var1.clipRight();
        this.ㅤࣥࣼࣷ = var1.clipBottom();
        this.ㅤ࣭ࣤࣳ = var4 * var9;
        this.ㅤࣰࣥࣳ = (var2 + var7) * var9;
        this.ㅤ࣭ࣩࣶ = (var3 + var11) * var9;
        this.ㅤࣹࣦ࣪ = (this.ㅤࣦࣨࣻ + var7) * var9;
        this.ㅤࣲࣶࣥ = (this.ㅤ࣯ࣴ࣪ + var11) * var9;
        this.ㅤࣩࣴࣻ = (this.ㅤࣱࣳࣥ + var7) * var9;
        this.ㅤ࣮ࣽࣨ = (this.ㅤࣥࣼࣷ + var11) * var9;
        this.ㅤࣹ࣪ࣵ = true;
        return var8;
    }

    void ㅤࣦࣵࣥ() {
        this.ㅤࣹ࣪ࣵ = false;
    }

    int ㅤࣦࣵࣥ(double var1) {
        return this.ㅤࣦࣵࣥ + (int)Math.round(var1 * this.ㅤ࣮࣭ࣺ);
    }

    int ㅤࣺ࣬ࣾ(double var1) {
        return this.ㅤࣺ࣬ࣾ + (int)Math.round(var1 * this.ㅤ࣮࣭ࣺ);
    }

    double ㅤࣦࣵࣥ(int var1) {
        return (var1 - this.ㅤࣦࣵࣥ) / this.ㅤ࣮࣭ࣺ;
    }

    double ㅤࣺ࣬ࣾ(int var1) {
        return (var1 - this.ㅤࣺ࣬ࣾ) / this.ㅤ࣮࣭ࣺ;
    }

    double ㅤ࣮࣭ࣺ(double var1) {
        return this.ㅤࣰࣥࣳ + var1 * this.ㅤ࣭ࣤࣳ;
    }

    double ㅤࣦࣨࣻ(double var1) {
        return this.ㅤ࣭ࣩࣶ + var1 * this.ㅤ࣭ࣤࣳ;
    }

    double ㅤ࣯ࣴ࣪(double var1) {
        return (var1 - this.ㅤࣰࣥࣳ) / this.ㅤ࣭ࣤࣳ;
    }

    double ㅤࣱࣳࣥ(double var1) {
        return (var1 - this.ㅤ࣭ࣩࣶ) / this.ㅤ࣭ࣤࣳ;
    }

    float ㅤࣥࣼࣷ(double var1) {
        return (float)(var1 / this.ㅤࣹࣳࣷ - this.ㅤࣲ࣯ࣣ);
    }

    float ㅤࣹࣳࣷ(double var1) {
        return (float)(var1 / this.ㅤࣹࣳࣷ - this.ㅤࣲࣦࣻ);
    }
}
