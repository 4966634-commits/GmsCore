package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class iun<T> implements bun<T> {
    public final eun a;
    public final String b;
    public final hx6 c;
    public final ltn<T, byte[]> d;
    public final jun e;

    public iun(eun eunVar, String str, hx6 hx6Var, ltn<T, byte[]> ltnVar, jun junVar) {
        this.a = eunVar;
        this.b = str;
        this.c = hx6Var;
        this.d = ltnVar;
        this.e = junVar;
    }

    public static /* synthetic */ void c(Exception exc) {
    }

    @Override // com.oplus.aiunit.vision.bun
    public void a(b07<T> b07Var) {
        b(b07Var, new uun() { // from class: com.oplus.aiunit.vision.hun
            @Override // com.oplus.aiunit.vision.uun
            public final void a(Exception exc) {
                iun.c(exc);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bun
    public void b(b07<T> b07Var, uun uunVar) {
        this.e.a(h0i.a().e(this.a).c(b07Var).f(this.b).d(this.d).b(this.c).a(), uunVar);
    }

    public eun d() {
        return this.a;
    }
}
