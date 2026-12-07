package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Vector3;

/* loaded from: classes9.dex */
public abstract class bmo {
    public lr2 a;
    public float b;
    public float c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final Vector3 h = new Vector3();

    public void a(boolean z) {
        fp8.a(this.d, this.e, this.f, this.g);
        lr2 lr2Var = this.a;
        float f = this.b;
        lr2Var.j = f;
        float f2 = this.c;
        lr2Var.k = f2;
        if (z) {
            lr2Var.a.set(f / 2.0f, f2 / 2.0f, 0.0f);
        }
        this.a.a();
    }

    public lr2 b() {
        return this.a;
    }

    public float c() {
        return this.c;
    }

    public float d() {
        return this.b;
    }

    public void e(lr2 lr2Var) {
        this.a = lr2Var;
    }

    public void f(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }

    public void g(float f, float f2) {
        this.b = f;
        this.c = f2;
    }
}
