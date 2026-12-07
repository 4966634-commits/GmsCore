package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class yvp {
    public hy1 a;
    public q3l b;
    public int c;
    public int d;
    public final fbo e;

    public yvp() {
        this(new fbo());
    }

    public hy1 a(fbo fboVar, int i, int i2, float f, float f2, String str) {
        hy1 hy1Var = new hy1(fboVar, i, i2, f, f2);
        hy1Var.u(str);
        hy1Var.j = null;
        hy1 hy1Var2 = this.a;
        hy1Var.k = hy1Var2;
        if (hy1Var2 != null) {
            hy1Var2.j = hy1Var;
        }
        this.a = hy1Var;
        this.c++;
        if (l75.b()) {
            e();
        }
        return hy1Var;
    }

    public q3l b(t3l t3lVar) {
        q3l q3lVarA = q3l.a(this, t3lVar);
        if (q3lVarA == null) {
            return null;
        }
        q3lVarA.a = null;
        q3l q3lVar = this.b;
        q3lVarA.b = q3lVar;
        if (q3lVar != null) {
            q3lVar.a = q3lVarA;
        }
        this.b = q3lVarA;
        this.d++;
        gr6 gr6Var = q3lVarA.c;
        gr6Var.b = q3lVarA;
        gr6Var.a = q3lVarA.c();
        gr6 gr6Var2 = q3lVarA.c;
        gr6Var2.c = null;
        gr6Var2.d = q3lVarA.b().l;
        if (q3lVarA.b().l != null) {
            q3lVarA.b().l.c = q3lVarA.c;
        }
        q3lVarA.b().l = q3lVarA.c;
        gr6 gr6Var3 = q3lVarA.d;
        gr6Var3.b = q3lVarA;
        gr6Var3.a = q3lVarA.b();
        gr6 gr6Var4 = q3lVarA.d;
        gr6Var4.c = null;
        gr6Var4.d = q3lVarA.c().l;
        if (q3lVarA.c().l != null) {
            q3lVarA.c().l.c = q3lVarA.d;
        }
        q3lVarA.c().l = q3lVarA.d;
        return q3lVarA;
    }

    public void c(hy1 hy1Var) {
        if (this.c <= 0) {
            return;
        }
        gr6 gr6Var = hy1Var.l;
        while (gr6Var != null) {
            gr6 gr6Var2 = gr6Var.d;
            q3l q3lVar = gr6Var.b;
            if (q3lVar != null) {
                d(q3lVar);
            }
            hy1Var.l = gr6Var2;
            gr6Var = gr6Var2;
        }
        hy1Var.l = null;
        hy1 hy1Var2 = hy1Var.j;
        if (hy1Var2 != null) {
            hy1Var2.k = hy1Var.k;
        }
        hy1 hy1Var3 = hy1Var.k;
        if (hy1Var3 != null) {
            hy1Var3.j = hy1Var2;
        }
        if (hy1Var == this.a) {
            this.a = hy1Var3;
        }
        this.c--;
    }

    public void d(q3l q3lVar) {
        if (this.d <= 0) {
            return;
        }
        q3l q3lVar2 = q3lVar.a;
        if (q3lVar2 != null) {
            q3lVar2.b = q3lVar.b;
        }
        q3l q3lVar3 = q3lVar.b;
        if (q3lVar3 != null) {
            q3lVar3.a = q3lVar2;
        }
        if (q3lVar == this.b) {
            this.b = q3lVar3;
        }
        hy1 hy1VarB = q3lVar.b();
        hy1 hy1VarC = q3lVar.c();
        gr6 gr6Var = q3lVar.c;
        gr6 gr6Var2 = gr6Var.c;
        if (gr6Var2 != null) {
            gr6Var2.d = gr6Var.d;
        }
        gr6 gr6Var3 = gr6Var.d;
        if (gr6Var3 != null) {
            gr6Var3.c = gr6Var2;
        }
        if (gr6Var == hy1VarB.l) {
            hy1VarB.l = gr6Var3;
        }
        gr6Var.c = null;
        gr6Var.d = null;
        gr6 gr6Var4 = q3lVar.d;
        gr6 gr6Var5 = gr6Var4.c;
        if (gr6Var5 != null) {
            gr6Var5.d = gr6Var4.d;
        }
        gr6 gr6Var6 = gr6Var4.d;
        if (gr6Var6 != null) {
            gr6Var6.c = gr6Var5;
        }
        if (gr6Var4 == hy1VarC.l) {
            hy1VarC.l = gr6Var6;
        }
        gr6Var4.c = null;
        gr6Var4.d = null;
        this.d--;
    }

    public final void e() {
        for (hy1 hy1Var = this.a; hy1Var != null; hy1Var = hy1Var.k) {
            l75.c("world has body ====>>> " + hy1Var);
        }
    }

    public fbo f() {
        return this.e;
    }

    public final void g(float f) {
        for (hy1 hy1Var = this.a; hy1Var != null; hy1Var = hy1Var.k) {
            hy1Var.x = false;
        }
        for (q3l q3lVar = this.b; q3lVar != null; q3lVar = q3lVar.b) {
            q3lVar.e = false;
        }
        for (hy1 hy1Var2 = this.a; hy1Var2 != null; hy1Var2 = hy1Var2.k) {
            if (!hy1Var2.x && hy1Var2.m && hy1Var2.h() != 0) {
                h(hy1Var2, f);
                hy1Var2.x = true;
                hy1Var2.f.f();
            }
        }
    }

    public final void h(hy1 hy1Var, float f) {
        hy1Var.x();
        hy1Var.e.a(hy1Var.f.b(hy1Var.s).b(f));
        hy1Var.e.b(1.0f / ((hy1Var.t * f) + 1.0f));
        for (gr6 gr6Var = hy1Var.l; gr6Var != null; gr6Var = gr6Var.d) {
            q3l q3lVar = gr6Var.b;
            if (!q3lVar.e) {
                q3lVar.e = true;
                hy1 hy1Var2 = gr6Var.a;
                if (!hy1Var2.x && hy1Var2.m) {
                    q3lVar.e(hy1Var, f);
                    for (int i = 0; i < 4; i++) {
                        gr6Var.b.j(hy1Var);
                    }
                }
            }
        }
        fbo fboVar = hy1Var.c;
        float f2 = fboVar.a;
        fbo fboVar2 = hy1Var.e;
        fboVar.a = f2 + (fboVar2.a * f);
        fboVar.b += f * fboVar2.b;
        hy1Var.w();
    }

    public void i(float f) {
        g(f);
    }

    public yvp(fbo fboVar) {
        this.e = fboVar;
        this.a = null;
        this.b = null;
        this.c = 0;
        this.d = 0;
    }
}
