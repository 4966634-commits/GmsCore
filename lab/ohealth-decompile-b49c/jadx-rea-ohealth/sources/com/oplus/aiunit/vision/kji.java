package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class kji extends be1 {
    public long f;
    public final ss9 g;
    public bf3 h;
    public com.heytap.log.a i;
    public long j;

    public kji(ss9 ss9Var) {
        this.f = 5000L;
        this.i = null;
        this.g = ss9Var;
        this.j = System.currentTimeMillis();
    }

    @Override // com.oplus.aiunit.vision.be1
    public void c(String str, String str2, boolean z, byte b) {
    }

    public void t(y2b y2bVar, int i) {
        if (y2bVar != null) {
            r0b r0bVar = new r0b(y2bVar, i);
            k1b k1bVar = this.a;
            if (k1bVar != null) {
                k1bVar.m(r0bVar);
                return;
            }
            bf3 bf3Var = this.h;
            if (bf3Var != null) {
                bf3Var.a(y2bVar, i);
            }
        }
    }

    public void u(r0b r0bVar) {
        if (r0bVar == null) {
            return;
        }
        String strF = r0bVar.f();
        String strC = r0bVar.c();
        byte b = r0bVar.b();
        if (TextUtils.isEmpty(strF) || TextUtils.isEmpty(strC) || this.b == null) {
            return;
        }
        com.heytap.log.a aVar = this.i;
        k3o k3oVarU = aVar != null ? aVar.u() : null;
        if (k3oVarU != null) {
            k3oVarU.I();
        }
        if (this.b.n(b)) {
            r0bVar.j(this.b.k(strF, strC));
            w(r0bVar);
        }
    }

    public final b92 v(r0b r0bVar) {
        if (r0bVar == null) {
            return null;
        }
        b92 b92Var = new b92();
        b92Var.k(r0bVar.f());
        b92Var.i(r0bVar.c());
        b92Var.j(r0bVar.b());
        b92Var.l(r0bVar.g());
        b92Var.m(r0bVar.h());
        b92Var.n(g());
        b92Var.h(r0bVar.i());
        return b92Var;
    }

    public final void w(r0b r0bVar) {
        ss9 ss9Var;
        if (r0bVar == null || TextUtils.isEmpty(r0bVar.f()) || TextUtils.isEmpty(r0bVar.c()) || (ss9Var = this.g) == null) {
            return;
        }
        ss9Var.c(v(r0bVar));
    }

    public kji(ss9 ss9Var, qm6 qm6Var, ks ksVar, k1b k1bVar, bf3 bf3Var, com.heytap.log.a aVar) {
        super(k1bVar);
        this.f = 5000L;
        this.i = null;
        this.h = bf3Var;
        this.a = new k1b(this, bf3Var, ss9Var, aVar);
        this.g = ss9Var;
        this.b = qm6Var;
        this.c = ksVar;
        this.i = aVar;
        this.j = System.currentTimeMillis();
    }
}
