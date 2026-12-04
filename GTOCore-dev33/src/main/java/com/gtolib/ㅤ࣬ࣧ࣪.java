package com.gtolib;

import com.gregtechceu.gtceu.uipro.view.scene.SceneView.Camera;
import org.joml.Vector3f;

public final class ㅤ࣬ࣧ࣪ {
    private final Vector3f ㅤࣦࣵࣥ;
    private final float ㅤࣺ࣬ࣾ;
    private final float ㅤ࣮࣭ࣺ;
    private final double ㅤࣦࣨࣻ;

    public ㅤ࣬ࣧ࣪(Vector3f var1, Vector3f var2, double var3) {
        double var5 = var2.x - var1.x;
        double var7 = var2.z - var1.z;
        double var9 = Math.hypot(var5, var7);
        double var11 = Math.toRadians(var3);
        this.ㅤࣦࣵࣥ = new Vector3f(var1.x, (float)(var2.y - var9 / Math.tan(var11)), var1.z);
        this.ㅤ࣮࣭ࣺ = (float)(var9 / Math.sin(var11));
        this.ㅤࣺ࣬ࣾ = (float)(90.0 - var3);
        this.ㅤࣦࣨࣻ = Math.atan2(var7, var5);
    }

    public Camera ㅤࣦࣵࣥ(double var1) {
        float var3 = (float)Math.toDegrees(this.ㅤࣦࣨࣻ + var1 * 6.283185307179586);
        return new Camera(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ, var3, this.ㅤ࣮࣭ࣺ);
    }
}
