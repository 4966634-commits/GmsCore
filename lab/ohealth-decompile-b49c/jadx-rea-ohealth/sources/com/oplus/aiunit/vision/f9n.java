package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8n;

/* loaded from: classes9.dex */
public class f9n extends d71 implements tk6 {
    public e9n h;

    public f9n() {
    }

    public void o(e9n e9nVar) {
        this.h = e9nVar;
        if (e9nVar != null) {
            j(e9nVar.c());
            h(e9nVar.b());
        }
    }

    public tk6 p(ff3 ff3Var) {
        e9n e9nVar = this.h;
        z3l bVar = e9nVar instanceof v8n.a ? new v8n.b((v8n.a) e9nVar) : new z3l(e9nVar);
        bVar.z(ff3Var);
        bVar.E(a(), k());
        b4l b4lVar = new b4l(bVar);
        b4lVar.b(l());
        b4lVar.c(g());
        b4lVar.f(i());
        b4lVar.d(e());
        return b4lVar;
    }

    public f9n(e9n e9nVar) {
        o(e9nVar);
    }

    public f9n(f9n f9nVar) {
        super(f9nVar);
        o(f9nVar.h);
    }
}
