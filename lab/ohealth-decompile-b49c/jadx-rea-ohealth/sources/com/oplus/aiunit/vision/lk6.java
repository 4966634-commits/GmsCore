package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* loaded from: classes12.dex */
public class lk6 extends o41 {
    public hy1 o;
    public t3l p;
    public q3l q;
    public boolean r = false;
    public boolean s = true;

    public lk6() {
        g();
        t3l t3lVar = new t3l();
        this.p = t3lVar;
        t3lVar.e = 2000000.0f;
        t3lVar.f = 100.0f;
    }

    private void M() {
        if (e(this.l)) {
            this.m.i(this.j.d);
            q3l q3lVarF = f(this.p, this.o);
            this.q = q3lVarF;
            if (q3lVarF != null) {
                q3lVarF.i(this.j.d);
                this.o.l(true);
            }
        }
    }

    private void N() {
        if (k()) {
            l(this.q);
            this.o.l(false);
        }
    }

    private void V(fbo fboVar) {
        D(this.k, fboVar);
        hy1 hy1Var = this.o;
        if (hy1Var != null) {
            D(hy1Var, fboVar);
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public <T extends o41> T A(float f, float f2) {
        hy1 hy1Var = this.k;
        if (hy1Var != null) {
            hy1Var.k(f);
        }
        return (T) super.A(f, f2);
    }

    @Override // com.oplus.aiunit.vision.o41
    public void B() {
        super.B();
        M();
    }

    @Override // com.oplus.aiunit.vision.o41
    public boolean C() {
        N();
        return super.C();
    }

    public void K(float f, float f2) {
        L(f, 0.0f, f2, 0.0f);
    }

    public void L(float f, float f2, float f3, float f4) {
        if (l75.b()) {
            l75.c("DragBehavior : beginDrag : x =:" + f + ",y =:" + f2 + ",currentX =:" + f3 + ",currentY =:" + f4);
        }
        this.k.m(f - f3, f2 - f4);
        this.k.y(this);
        this.k.e.f();
        hy1 hy1Var = this.o;
        if (hy1Var != null) {
            hy1Var.e.f();
        }
        this.j.d.d(R(gk3.d(f)), S(gk3.d(f2)));
        V(this.j.d);
        this.r = true;
        B();
    }

    public final void O(float f, float f2) {
        if (l75.b()) {
            l75.c("DragBehavior : dragTo : x =:" + f + ",y =:" + f2);
        }
        if (this.m != null) {
            this.j.d.d(R(gk3.d(f)), S(gk3.d(f2)));
            this.m.i(this.j.d);
            q3l q3lVar = this.q;
            if (q3lVar != null) {
                q3lVar.i(this.j.d);
            }
        }
    }

    public void P(float f) {
        Q(f, 0.0f);
    }

    public void Q(float f, float f2) {
        if (l75.b()) {
            l75.c("DragBehavior : endDrag : xVel =:" + f + ",yVel =:" + f2);
        }
        N();
        hy1 hy1Var = this.o;
        if (hy1Var != null) {
            fbo fboVar = hy1Var.e;
            float f3 = fboVar.a;
            f = f3 == 0.0f ? 0.0f : (f3 / qib.a(f3)) * qib.a(f);
            float f4 = fboVar.b;
            f2 = f4 == 0.0f ? 0.0f : qib.a(f2) * (f4 / qib.a(f4));
        }
        this.j.e(f, f2);
        this.r = false;
        this.k.b(this);
    }

    public float R(float f) {
        RectF rectF;
        if (!this.s && (rectF = this.k.i) != null && (this.c || !rectF.isEmpty())) {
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

    public float S(float f) {
        RectF rectF;
        if (!this.s && (rectF = this.k.i) != null && (this.c || !rectF.isEmpty())) {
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

    public boolean T() {
        return this.r;
    }

    public void U(float f) {
        O(f, 0.0f);
    }

    @Override // com.oplus.aiunit.vision.o41
    public int r() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.o41
    public boolean t() {
        return !this.r;
    }

    @Override // com.oplus.aiunit.vision.o41
    public void v(hy1 hy1Var) {
        super.v(hy1Var);
        t3l t3lVar = this.p;
        if (t3lVar != null) {
            t3lVar.a = hy1Var;
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void w() {
    }

    @Override // com.oplus.aiunit.vision.o41
    public void y() {
        super.y();
        this.k.k(this.l.e);
        if (this.p != null) {
            hy1 hy1VarD = d("SimulateTouch", this.o);
            this.o = hy1VarD;
            this.p.b = hy1VarD;
        }
    }

    @Override // com.oplus.aiunit.vision.o41
    public void z() {
        super.z();
        hy1 hy1Var = this.o;
        if (hy1Var != null) {
            j(hy1Var);
        }
    }
}
