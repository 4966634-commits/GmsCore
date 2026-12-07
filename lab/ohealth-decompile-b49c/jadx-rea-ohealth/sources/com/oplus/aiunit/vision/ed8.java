package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class ed8 implements w5l {
    public final z9o a;
    public final nlm<sca> b;

    public ed8(z9o z9oVar, nlm<sca> nlmVar) {
        this.a = z9oVar;
        this.b = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.w5l
    public boolean a(Exception exc) {
        this.b.d(exc);
        return true;
    }

    @Override // com.oplus.aiunit.vision.w5l
    public boolean b(com.google.firebase.installations.local.b bVar) {
        if (!bVar.k() || this.a.f(bVar)) {
            return false;
        }
        this.b.c(sca.a().b(bVar.b()).d(bVar.c()).c(bVar.h()).a());
        return true;
    }
}
