package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public abstract class k38<T> extends gre<T> {
    public bn0<T> d = new bn0<>();

    @Override // com.oplus.aiunit.vision.gre
    public void b(T t) {
        this.d.j(t, true);
        super.b(t);
    }

    @Override // com.oplus.aiunit.vision.gre
    public void c(bn0<T> bn0Var) {
        this.d.h(bn0Var, true);
        super.c(bn0Var);
    }

    @Override // com.oplus.aiunit.vision.gre
    public T e() {
        T t = (T) super.e();
        this.d.a(t);
        return t;
    }
}
