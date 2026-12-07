package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class q3l {
    public gr6 c;
    public gr6 d;
    public boolean e;
    public float f;
    public float g;
    public float i;
    public float k;
    public hy1 l;
    public hy1 m;
    public final fbo n;
    public final fbo o;
    public final fbo p;
    public final fbo q;
    public final fbo r;
    public final lab s;
    public q3l a = null;
    public q3l b = null;
    public float h = 0.0f;
    public float j = 0.0f;

    public q3l(fbo fboVar, t3l t3lVar) {
        fbo fboVar2 = new fbo();
        this.n = fboVar2;
        this.o = new fbo();
        fbo fboVar3 = new fbo();
        this.p = fboVar3;
        this.q = new fbo();
        this.s = new lab();
        this.r = fboVar;
        this.l = t3lVar.a;
        this.m = t3lVar.b;
        this.e = false;
        this.c = new gr6();
        this.d = new gr6();
        if (t3lVar.e < 0.0f || t3lVar.d < 0.0f || t3lVar.f < 0.0f) {
            return;
        }
        fboVar3.e(t3lVar.c);
        fboVar2.e(fboVar3).g(this.m.f());
        this.i = t3lVar.d;
        this.f = t3lVar.e;
        this.g = t3lVar.f;
    }

    public static q3l a(yvp yvpVar, t3l t3lVar) {
        return new q3l(yvpVar.f(), t3lVar);
    }

    public final hy1 b() {
        return this.l;
    }

    public final hy1 c() {
        return this.m;
    }

    public fbo d() {
        return this.p;
    }

    public void e(hy1 hy1Var, float f) {
        this.k = hy1Var.s;
        float f2 = this.f * 6.2831855f;
        float fE = hy1Var.e() * 2.0f * this.g * f2;
        float fE2 = hy1Var.e() * f2 * f2 * f;
        float f3 = fE + fE2;
        if (f3 > 1.1920929E-7f) {
            this.j = f * f3;
        }
        float f4 = this.j;
        if (f4 != 0.0f) {
            this.j = 1.0f / f4;
        }
        float f5 = this.j;
        this.h = fE2 * f5;
        lab labVar = this.s;
        fbo fboVar = labVar.a;
        float f6 = this.k;
        fboVar.a = f6 + f5;
        labVar.b.b = f6 + f5;
        labVar.a();
        this.o.e(hy1Var.c).g(this.n).g(this.p).b(this.h);
        fbo fboVar2 = hy1Var.e;
        float f7 = fboVar2.a;
        float f8 = this.k;
        fbo fboVar3 = this.q;
        fboVar2.a = f7 + (fboVar3.a * f8);
        fboVar2.b += f8 * fboVar3.b;
    }

    public void f(float f) {
        this.g = f;
    }

    public void g(float f) {
        this.f = f;
    }

    public void h(float f, float f2) {
        fbo fboVar = this.p;
        fboVar.a = f;
        fboVar.b = f2;
    }

    public void i(fbo fboVar) {
        this.p.e(fboVar);
    }

    public void j(hy1 hy1Var) {
        this.r.e(this.q);
        this.r.b(this.j).a(this.o).a(hy1Var.e).c();
        lab labVar = this.s;
        fbo fboVar = this.r;
        lab.b(labVar, fboVar, fboVar);
        this.q.a(this.r);
        hy1Var.e.a(this.r.b(this.k));
    }

    public String toString() {
        return "Spring{mIsSolved=" + this.e + ", mFrequencyHz=" + this.f + ", mDampingRatio=" + this.g + ", mBeta=" + this.h + ", mMaxForce=" + this.i + ", mGamma=" + this.j + ", mInvMass=" + this.k + ", mTarget=" + this.p + ", mLocalAnchor=" + this.n + ", mPositionCenter=" + this.o + ", mImpulse=" + this.q + ", mImpulseTemp=" + this.r + "}@" + hashCode();
    }
}
