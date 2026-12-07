package com.badlogic.gdx.physics.box2d;

import com.oplus.aiunit.vision.qp7;

/* loaded from: classes9.dex */
public class Fixture {
    public Body a;
    public long b;
    public Shape c;
    public Object d;
    public final qp7 e = new qp7();
    public boolean f = true;
    public final short[] g = new short[3];

    public Fixture(Body body, long j) {
        this.a = body;
        this.b = j;
    }

    private native void jniGetFilterData(long j, short[] sArr);

    private native void jniSetFriction(long j, float f);

    private native void jniSetRestitution(long j, float f);

    private native void jniSetSensor(long j, boolean z);

    public Body a() {
        return this.a;
    }

    public qp7 b() {
        if (this.f) {
            jniGetFilterData(this.b, this.g);
            qp7 qp7Var = this.e;
            short[] sArr = this.g;
            qp7Var.b = sArr[0];
            qp7Var.a = sArr[1];
            qp7Var.c = sArr[2];
            this.f = false;
        }
        return this.e;
    }

    public void c(Body body, long j) {
        this.a = body;
        this.b = j;
        this.c = null;
        this.d = null;
        this.f = true;
    }

    public void d(float f) {
        jniSetFriction(this.b, f);
    }

    public void e(float f) {
        jniSetRestitution(this.b, f);
    }

    public void f(boolean z) {
        jniSetSensor(this.b, z);
    }

    public void g(Object obj) {
        this.d = obj;
    }
}
