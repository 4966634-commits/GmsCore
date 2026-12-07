package com.oplus.aiunit.vision;

import java.util.HashMap;

/* loaded from: classes12.dex */
public abstract class o41 {
    public HashMap<String, vy7> f;
    public Runnable h;
    public Runnable i;
    public rxn j;
    public hy1 k;
    public t3l l;
    public Object n;
    public float a = 1.0f;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public vy7 e = null;
    public uje g = null;
    public q3l m = null;

    public o41() {
        x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends o41> T A(float f, float f2) {
        t3l t3lVar = this.l;
        if (t3lVar != null) {
            t3lVar.e = f;
            t3lVar.f = f2;
            q3l q3lVar = this.m;
            if (q3lVar != null) {
                q3lVar.g(f);
                this.m.f(f2);
            }
        }
        return this;
    }

    public void B() {
        if (this.c) {
            return;
        }
        H();
        G();
        w();
        m();
        this.g.B(this);
        this.g.x(this);
        this.c = true;
        Runnable runnable = this.h;
        if (runnable != null) {
            runnable.run();
        }
    }

    public boolean C() {
        if (!this.c) {
            return false;
        }
        if (r() != 0) {
            this.j.g.f();
        }
        this.g.z(this);
        this.c = false;
        Runnable runnable = this.i;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    public void D(hy1 hy1Var, fbo fboVar) {
        hy1Var.r(fboVar);
    }

    public void E() {
        HashMap<String, vy7> map = this.f;
        if (map == null) {
            return;
        }
        for (vy7 vy7Var : map.values()) {
            if (vy7Var != null) {
                F(this.j, vy7Var);
            }
        }
    }

    public final void F(rxn rxnVar, vy7 vy7Var) {
        vy7Var.e(rxnVar);
    }

    public void G() {
        HashMap<String, vy7> map = this.f;
        if (map == null) {
            rxn rxnVar = this.j;
            rxnVar.c(rxnVar.a().a, this.j.a().b);
            return;
        }
        for (vy7 vy7Var : map.values()) {
            if (vy7Var != null) {
                vy7Var.f(this.j);
            }
        }
    }

    public void H() {
        if (this.d) {
            this.d = false;
            this.k.d().d(gk3.d(this.j.g.a), gk3.d(this.j.g.b));
        }
    }

    public final void I() {
        uje ujeVar = this.g;
        if (ujeVar != null && this.k == null) {
            rxn rxnVarN = ujeVar.n(this.n);
            this.j = rxnVarN;
            uje ujeVar2 = this.g;
            vy7 vy7Var = this.e;
            this.k = ujeVar2.m(rxnVarN, vy7Var != null ? vy7Var.a : 1);
            y();
            if (l75.b()) {
                l75.c("verifyBodyProperty : mActiveUIItem =:" + this.j + ",mPropertyBody =:" + this.k + ",this =:" + this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends o41> T J(vy7... vy7VarArr) {
        for (vy7 vy7Var : vy7VarArr) {
            a(vy7Var);
        }
        return this;
    }

    public final void a(vy7 vy7Var) {
        if (this.f == null) {
            this.f = new HashMap<>(1);
        }
        if (this.e == null) {
            this.e = vy7Var;
            I();
        }
        this.f.put(vy7Var.b, vy7Var);
        this.a = qib.b(this.a, vy7Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends o41> T b(Object obj) {
        this.n = obj;
        I();
        return this;
    }

    public o41 c(uje ujeVar) {
        this.g = ujeVar;
        I();
        v(this.g.l());
        return this;
    }

    public hy1 d(String str, hy1 hy1Var) {
        o41 o41Var;
        if (hy1Var == null) {
            hy1 hy1Var2 = this.k;
            fbo fboVar = hy1Var2.a;
            int iH = hy1Var2.h();
            int iG = this.k.g();
            hy1 hy1Var3 = this.k;
            o41Var = this;
            hy1Var = o41Var.i(fboVar, iH, iG, hy1Var3.o, hy1Var3.p, str);
        } else {
            o41Var = this;
            hy1 hy1Var4 = o41Var.k;
            hy1Var.t(hy1Var4.o, hy1Var4.p);
        }
        hy1Var.o(o41Var.k.d());
        hy1Var.l(false);
        return hy1Var;
    }

    public boolean e(t3l t3lVar) {
        if (this.b) {
            return false;
        }
        q3l q3lVarF = f(t3lVar, this.k);
        this.m = q3lVarF;
        if (q3lVarF == null) {
            return false;
        }
        this.b = true;
        return true;
    }

    public q3l f(t3l t3lVar, hy1 hy1Var) {
        if (t3lVar == null || hy1Var == null) {
            return null;
        }
        t3lVar.c.e(hy1Var.i());
        return this.g.g(t3lVar);
    }

    public void g() {
        h(4.0f, 0.2f);
    }

    public void h(float f, float f2) {
        t3l t3lVar = new t3l();
        this.l = t3lVar;
        t3lVar.e = 4.0f;
        t3lVar.f = 0.2f;
    }

    public final hy1 i(fbo fboVar, int i, int i2, float f, float f2, String str) {
        return this.g.f(fboVar, i, i2, f, f2, str);
    }

    public boolean j(hy1 hy1Var) {
        return this.g.j(hy1Var);
    }

    public boolean k() {
        if (!this.b) {
            return false;
        }
        l(this.m);
        this.m = null;
        this.b = false;
        return true;
    }

    public void l(q3l q3lVar) {
        this.g.k(q3lVar);
    }

    public void m() {
        this.j.f(gk3.c(this.k.f().a - this.k.c().a), gk3.c(this.k.f().b - this.k.c().b));
    }

    public Object n() {
        vy7 vy7Var = this.e;
        if (vy7Var != null) {
            return Float.valueOf(p(this.j, vy7Var));
        }
        if (q() != null) {
            return Float.valueOf(q().a);
        }
        return null;
    }

    public fbo o() {
        hy1 hy1Var = this.k;
        return hy1Var != null ? hy1Var.d() : new fbo();
    }

    public float p(Object obj, vy7 vy7Var) {
        return vy7Var.a(obj);
    }

    public btn q() {
        rxn rxnVar = this.j;
        if (rxnVar != null) {
            return rxnVar.a();
        }
        return null;
    }

    public abstract int r();

    public boolean s(fbo fboVar) {
        q3l q3lVar = this.m;
        if (q3lVar != null) {
            return gk3.b(qib.a(q3lVar.d().a - fboVar.a) + qib.a(this.m.d().b - fboVar.b));
        }
        return true;
    }

    public boolean t() {
        return u(this.k.e) && s(this.k.f());
    }

    public String toString() {
        return "BaseBehavior{type=" + r() + ", mFirstProperty=" + this.e + ", mValueThreshold=" + this.a + ", mTarget=" + this.n + ", mPropertyBody=" + this.k + ", mActiveUIItem=" + this.j + ", mSpring=" + this.m + ", mSpringDef=" + this.l + ", mIsSpringApplied=" + this.b + ", mIsStarted=" + this.c + ", mHasCustomStartVelocity=" + this.d + "}@" + hashCode();
    }

    public boolean u(fbo fboVar) {
        return gk3.b(qib.a(fboVar.a)) && gk3.b(qib.a(fboVar.b));
    }

    public void v(hy1 hy1Var) {
        t3l t3lVar = this.l;
        if (t3lVar != null) {
            t3lVar.a = hy1Var;
            hy1Var.l(true);
        }
    }

    public void w() {
        rxn rxnVar = this.j;
        rxnVar.d.d((gk3.d(rxnVar.e.a) + this.k.c().a) / this.a, (gk3.d(this.j.e.b) + this.k.c().b) / this.a);
        D(this.k, this.j.d);
    }

    public void x() {
    }

    public void y() {
        t3l t3lVar = this.l;
        if (t3lVar != null) {
            t3lVar.b = this.k;
        }
    }

    public void z() {
        if (l75.b()) {
            l75.c("onRemove mIsStarted =:" + this.c + ",this =:" + this);
        }
        this.i = null;
        C();
    }
}
