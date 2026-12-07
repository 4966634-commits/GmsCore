package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* loaded from: classes12.dex */
public class ny7 extends rz3 {
    public float w;
    public float x;
    public boolean y;

    public ny7() {
        this(0, null);
    }

    @Override // com.oplus.aiunit.vision.rz3, com.oplus.aiunit.vision.o41
    public void B() {
        super.B();
        float f = this.x;
        if (f != 0.0f) {
            hy1 hy1Var = this.k;
            this.w = hy1Var.t;
            hy1Var.n(f);
            hy1 hy1Var2 = this.p;
            if (hy1Var2 != null) {
                hy1Var2.n(this.x);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rz3, com.oplus.aiunit.vision.o41
    public boolean C() {
        float f = this.w;
        if (f != 0.0f) {
            this.k.n(f);
            hy1 hy1Var = this.p;
            if (hy1Var != null) {
                hy1Var.n(this.w);
            }
        }
        return super.C();
    }

    @Override // com.oplus.aiunit.vision.o41
    public void H() {
        if (this.y) {
            return;
        }
        super.H();
    }

    public void h0(float f, float f2) {
        i0(new RectF(f, f, f2, f2));
    }

    public void i0(RectF rectF) {
        super.f0(rectF);
    }

    public ny7 j0(float f) {
        this.x = f;
        return this;
    }

    public void k0() {
        B();
    }

    public void l0(float f) {
        m0(f, 0.0f);
    }

    public void m0(float f, float f2) {
        if (l75.b()) {
            l75.c("FlingBehavior : Fling : start : xVel =:" + f + ",yVel =:" + f2);
        }
        this.y = true;
        this.k.d().d(gk3.d(f), gk3.d(f2));
        k0();
        this.y = false;
    }

    public void n0() {
        C();
    }

    @Override // com.oplus.aiunit.vision.rz3, com.oplus.aiunit.vision.o41
    public int r() {
        return 2;
    }

    public ny7(int i, float f, float f2) {
        this(i, new RectF(f, f, f2, f2));
    }

    public ny7(int i, RectF rectF) {
        super(i, rectF);
        this.w = 0.0f;
        this.x = 0.0f;
        this.y = false;
    }
}
