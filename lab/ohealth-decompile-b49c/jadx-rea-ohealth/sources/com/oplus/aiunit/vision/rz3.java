package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* loaded from: classes12.dex */
public abstract class rz3 extends o41 {
    public hy1 p;
    public int v;
    public final RectF o = new RectF();
    public boolean q = false;
    public boolean r = false;
    public float s = 0.0f;
    public float t = 0.0f;
    public int u = 0;

    public rz3(int i, RectF rectF) {
        this.v = i;
        f0(rectF);
        if (T()) {
            t3l t3lVar = new t3l();
            this.l = t3lVar;
            t3lVar.e = 1.0f;
            t3lVar.f = 0.4f;
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public <T extends o41> T A(float f, float f2) {
        if (this.k != null && T()) {
            hy1 hy1Var = this.k;
            if (hy1Var.n == 50.0f) {
                hy1Var.k(f);
            }
        }
        return (T) super.A(f, f2);
    }

    @Override // com.oplus.aiunit.vision.o41
    public void B() {
        super.B();
        d0();
    }

    @Override // com.oplus.aiunit.vision.o41
    public boolean C() {
        this.k.b(this);
        if (T()) {
            N();
            this.p.l(false);
        }
        return super.C();
    }

    public void K() {
        this.q = b0();
        this.r = c0();
        this.s = O(this.k.f().a);
        this.t = P(this.k.f().b);
    }

    public void L(float f, float f2) {
        this.u = 0;
        RectF rectF = this.k.i;
        if (rectF != null) {
            if (this.c || !rectF.isEmpty()) {
                RectF rectF2 = this.k.i;
                if (f < rectF2.left) {
                    this.u |= 1;
                } else if (f > rectF2.right) {
                    this.u |= 4;
                }
                if (f2 < rectF2.top) {
                    this.u |= 2;
                } else if (f2 > rectF2.bottom) {
                    this.u |= 8;
                }
            }
        }
    }

    public final void M() {
        if (e(this.l)) {
            this.m.h(this.s, this.t);
        }
    }

    public final void N() {
        k();
        e0();
    }

    public float O(float f) {
        RectF rectF = this.k.i;
        if (rectF != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.k.i;
            float f2 = rectF2.left;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.right;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public float P(float f) {
        RectF rectF = this.k.i;
        if (rectF != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.k.i;
            float f2 = rectF2.top;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.bottom;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public void Q() {
        int i = this.v;
        if (i == 0) {
            this.j.d.e(this.k.f());
            D(this.k, this.j.d);
            return;
        }
        if (i == 1) {
            this.j.d.e(this.k.f());
            if (this.q) {
                this.j.d.a = this.p.f().a;
            } else {
                this.s = O(this.j.d.a);
            }
            if (b0()) {
                this.q = true;
            }
            if (this.r) {
                this.j.d.b = this.p.f().b;
            } else {
                this.t = P(this.j.d.b);
            }
            if (c0()) {
                this.r = true;
            }
            g0(this.j.d);
            return;
        }
        if (i == 2) {
            if (this.q || this.r) {
                this.j.d.e(this.p.f());
            } else {
                if (X()) {
                    hy1 hy1Var = this.k;
                    hy1Var.o(hy1Var.d().b(0.5f).c());
                }
                this.j.d.d(O(this.k.f().a), P(this.k.f().b));
                this.s = O(this.j.d.a);
                this.t = P(this.j.d.b);
            }
            g0(this.j.d);
            return;
        }
        if (i == 3) {
            if (this.q || this.r) {
                this.j.d.e(this.p.f());
            } else {
                if (X()) {
                    this.k.d().f();
                }
                this.j.d.d(O(this.k.f().a), P(this.k.f().b));
                this.s = O(this.j.d.a);
                this.t = P(this.j.d.b);
            }
            g0(this.j.d);
            return;
        }
        if (i != 4) {
            return;
        }
        this.j.d.e(this.k.f());
        if (this.q) {
            this.j.d.a = this.p.f().a;
        } else {
            this.s = O(this.j.d.a);
        }
        if (b0()) {
            this.q = true;
        } else {
            this.q = false;
        }
        if (this.r) {
            this.j.d.b = this.p.f().b;
        } else {
            this.t = P(this.j.d.b);
        }
        if (c0()) {
            this.r = true;
        } else {
            this.r = false;
        }
        g0(this.j.d);
    }

    public final boolean R() {
        return this.v == 1;
    }

    public final boolean S() {
        return this.v == 3;
    }

    public final boolean T() {
        return R() || S() || U() || V();
    }

    public final boolean U() {
        return this.v == 2;
    }

    public final boolean V() {
        return this.v == 4;
    }

    public boolean W() {
        return (this.u & 8) != 0;
    }

    public boolean X() {
        return this.u != 0;
    }

    public boolean Y() {
        return (this.u & 1) != 0;
    }

    public boolean Z() {
        return (this.u & 4) != 0;
    }

    public boolean a0() {
        return (this.u & 2) != 0;
    }

    public boolean b0() {
        return Y() || Z();
    }

    public boolean c0() {
        return a0() || W();
    }

    public void d0() {
        if (this.k.y(this) && T()) {
            L(this.k.f().a, this.k.f().b);
            K();
            this.p.l(true);
            this.p.o(this.k.d());
            D(this.p, this.k.f());
            M();
        }
    }

    public final void e0() {
        this.u = 0;
        this.q = false;
        this.r = false;
    }

    public void f0(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            return;
        }
        this.o.set(rectF);
        hy1 hy1Var = this.k;
        if (hy1Var != null) {
            hy1Var.q(this.o);
            this.k.y(this);
        }
    }

    public void g0(fbo fboVar) {
        D(this.k, fboVar);
        q3l q3lVar = this.m;
        if (q3lVar != null) {
            q3lVar.h(this.s, this.t);
            D(this.p, fboVar);
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void m() {
        hy1 hy1Var = this.k;
        if (hy1Var.i != null) {
            L(hy1Var.f().a, this.k.f().b);
        }
        Q();
        super.m();
    }

    @Override // com.oplus.aiunit.vision.o41
    public abstract int r();

    @Override // com.oplus.aiunit.vision.o41
    public boolean t() {
        return T() ? super.t() : u(this.k.e);
    }

    @Override // com.oplus.aiunit.vision.o41
    public String toString() {
        return "ConstraintBehavior{sPhysicalSizeToPixelsRatio=" + gk3.c + ", mConstraintRect=" + this.o + ", mShouldFixXSide=" + this.q + ", mShouldFixYSide=" + this.r + ", mConstraintPointX=" + this.s + ", mConstraintPointY=" + this.t + ", mOverBoundsState=" + this.u + ", mCollisionMode=" + this.v + ", type=" + r() + ", mFirstProperty=" + this.e + ", mValueThreshold=" + this.a + ", mTarget=" + this.n + ", mPropertyBody=" + this.k + ", mActiveUIItem=" + this.j + ", mSpring=" + this.m + ", mSpringDef=" + this.l + ", mIsSpringApplied=" + this.b + ", mIsStarted=" + this.c + ", mHasCustomStartVelocity=" + this.d + ", mAssistBody=" + this.p + "}@" + hashCode();
    }

    @Override // com.oplus.aiunit.vision.o41
    public void v(hy1 hy1Var) {
        if (T()) {
            super.v(hy1Var);
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void w() {
        super.w();
        hy1 hy1Var = this.p;
        if (hy1Var != null) {
            D(hy1Var, this.j.d);
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void y() {
        RectF rectF = this.o;
        if (rectF != null && !rectF.isEmpty()) {
            this.k.q(this.o);
            this.k.y(this);
            if (T()) {
                hy1 hy1Var = this.k;
                if (hy1Var.n == 50.0f) {
                    hy1Var.k(this.l.e);
                }
            }
        }
        if (this.l != null) {
            hy1 hy1VarD = d("Assist", this.p);
            this.p = hy1VarD;
            this.l.b = hy1VarD;
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void z() {
        super.z();
        this.k.a(this);
        if (T()) {
            N();
            j(this.p);
        }
    }
}
