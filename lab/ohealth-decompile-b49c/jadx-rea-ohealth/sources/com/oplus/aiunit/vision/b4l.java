package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8n;

/* loaded from: classes9.dex */
public class b4l extends d71 implements tk6 {
    public z3l h;

    public b4l() {
    }

    public void o(z3l z3lVar) {
        this.h = z3lVar;
        j(z3lVar.p());
        h(z3lVar.l());
    }

    public b4l p(ff3 ff3Var) {
        z3l z3lVar = this.h;
        z3l bVar = z3lVar instanceof v8n.b ? new v8n.b((v8n.b) z3lVar) : new z3l(z3lVar);
        bVar.z(ff3Var);
        bVar.E(a(), k());
        b4l b4lVar = new b4l(bVar);
        b4lVar.b(l());
        b4lVar.c(g());
        b4lVar.f(i());
        b4lVar.d(e());
        return b4lVar;
    }

    public b4l(z3l z3lVar) {
        o(z3lVar);
    }
}
