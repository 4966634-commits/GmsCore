package com.badlogic.gdx.physics.box2d;

/* loaded from: classes9.dex */
public class ChainShape extends Shape {
    public static float[] k = new float[2];
    public boolean j = false;

    public ChainShape() {
        this.i = newChainShape();
    }

    private native void jniCreateLoop(long j, float[] fArr, int i, int i2);

    private native long newChainShape();

    public void h(float[] fArr) {
        jniCreateLoop(this.i, fArr, 0, fArr.length / 2);
        this.j = true;
    }
}
