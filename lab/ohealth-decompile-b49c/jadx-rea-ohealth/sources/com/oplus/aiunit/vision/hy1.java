package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* loaded from: classes12.dex */
public class hy1 {
    public final fbo a;
    public final fbo b;
    public final fbo c;
    public final fbo d;
    public final fbo e;
    public final fbo f;
    public o41 g;
    public RectF h;
    public RectF i;
    public hy1 j;
    public hy1 k;
    public gr6 l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public String y;

    public hy1(fbo fboVar, int i, int i2, float f, float f2) {
        fbo fboVar2 = new fbo();
        this.a = fboVar2;
        this.b = new fbo();
        this.c = new fbo();
        this.d = new fbo(0.0f, 0.0f);
        this.e = new fbo();
        this.f = new fbo();
        this.g = null;
        this.m = false;
        this.n = 50.0f;
        this.w = false;
        this.x = false;
        this.y = "";
        v(i);
        s(i2);
        fboVar2.e(fboVar);
        this.q = 1.0f;
        t(f, f2);
        this.w = true;
        this.l = null;
        this.j = null;
        this.k = null;
    }

    public void a(o41 o41Var) {
        RectF rectF = this.h;
        if (rectF == null || rectF.isEmpty() || this.g != o41Var) {
            return;
        }
        this.h = null;
        this.i = null;
        k(50.0f);
    }

    public void b(o41 o41Var) {
        o41 o41Var2;
        RectF rectF = this.i;
        if (rectF == null || (o41Var2 = this.g) == null || o41Var2 != o41Var) {
            return;
        }
        rectF.setEmpty();
    }

    public final fbo c() {
        return this.d;
    }

    public final fbo d() {
        return this.e;
    }

    public final float e() {
        return this.r;
    }

    public final fbo f() {
        return this.a;
    }

    public int g() {
        return this.v;
    }

    public int h() {
        return this.u;
    }

    public final fbo i() {
        return this.c;
    }

    public final void j() {
        if (this.u == 0) {
            p(1.0f);
            n(0.0f);
            return;
        }
        p(this.o * this.p * this.q);
        n(gk3.a(this.r));
        if (!this.w || this.v == 1) {
            this.b.d(this.o * 0.5f, this.p * 0.5f);
            this.c.e(this.a).a(this.b);
        }
    }

    public void k(float f) {
        this.n = f;
    }

    public void l(boolean z) {
        this.m = z;
    }

    public final void m(float f, float f2) {
        this.d.d(gk3.d(f), gk3.d(f2));
    }

    public final void n(float f) {
        this.t = f;
    }

    public final void o(fbo fboVar) {
        if (this.u == 0) {
            return;
        }
        this.e.e(fboVar);
    }

    public final void p(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        this.r = f;
        this.s = 1.0f / f;
    }

    public void q(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            return;
        }
        if (this.h == null) {
            this.h = new RectF();
        }
        this.h.set(gk3.d(rectF.left), gk3.d(rectF.top), gk3.d(rectF.right), gk3.d(rectF.bottom));
    }

    public final void r(fbo fboVar) {
        this.a.e(fboVar);
        this.c.e(fboVar).a(this.b);
    }

    public final void s(int i) {
        this.v = i;
    }

    public void t(float f, float f2) {
        this.o = f;
        this.p = f2;
        j();
    }

    public String toString() {
        return "Body{mType=" + this.u + ", mProperty=" + this.v + ", mLinearVelocity=" + this.e + ", mLinearDamping=" + this.t + ", mPosition=" + this.a + ", mHookPosition=" + this.d + ", mOriginActiveRect=" + this.h + ", mActiveRect=" + this.i + ", mMassCenter='" + this.b + ", mWorldCenter='" + this.c + ", mLinearVelocity='" + this.e + ", mForce='" + this.f + ", mWidth='" + this.o + ", mHeight='" + this.p + ", mDensity='" + this.q + ", mMass='" + this.r + ", mInvMass='" + this.s + ", mLinearDamping='" + this.t + ", mType='" + this.u + ", mIsSolved='" + this.x + ", mTag='" + this.y + "}@" + hashCode();
    }

    public void u(String str) {
        this.y = str;
    }

    public final void v(int i) {
        this.u = i;
    }

    public void w() {
        fbo fboVar = this.a;
        fbo fboVar2 = this.c;
        float f = fboVar2.a;
        fbo fboVar3 = this.b;
        fboVar.d(f - fboVar3.a, fboVar2.b - fboVar3.b);
    }

    public void x() {
        o41 o41Var;
        RectF rectF = this.i;
        if (rectF == null || rectF.isEmpty() || (o41Var = this.g) == null || o41Var.r() != 0) {
            return;
        }
        RectF rectF2 = this.i;
        float f = rectF2.left;
        float f2 = rectF2.right;
        float f3 = rectF2.top;
        float f4 = rectF2.bottom;
        fbo fboVar = this.a;
        float f5 = fboVar.a;
        if (f5 < f) {
            this.f.a = f - f5;
        } else if (f5 > f2) {
            this.f.a = f2 - f5;
        }
        float f6 = fboVar.b;
        if (f6 < f3) {
            this.f.b = f3 - f6;
        } else if (f6 > f4) {
            this.f.b = f4 - f6;
        }
        float f7 = this.n * 6.2831855f;
        this.f.b(this.r * f7 * f7 * 1.0f);
    }

    public boolean y(o41 o41Var) {
        RectF rectF = this.h;
        if (rectF == null || rectF.isEmpty()) {
            return false;
        }
        this.g = o41Var;
        if (this.i == null) {
            this.i = new RectF();
        }
        RectF rectF2 = this.i;
        RectF rectF3 = this.h;
        float f = rectF3.left;
        fbo fboVar = this.d;
        float f2 = fboVar.a;
        float f3 = rectF3.top;
        float f4 = fboVar.b;
        rectF2.set(f + f2, f3 + f4, rectF3.right - (this.o - f2), rectF3.bottom - (this.p - f4));
        return true;
    }
}
