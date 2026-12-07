package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class adn extends f9n {
    public final ff3 i;
    public float j;
    public int k;

    public adn() {
        this.i = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
        this.j = 1.0f;
        this.k = 12;
    }

    @Override // com.oplus.aiunit.vision.f9n
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public adn p(ff3 ff3Var) {
        adn adnVar = new adn(this);
        adnVar.i.e(ff3Var);
        adnVar.b(l());
        adnVar.c(g());
        adnVar.f(i());
        adnVar.d(e());
        return adnVar;
    }

    public adn(f9n f9nVar) {
        super(f9nVar);
        this.i = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
        this.j = 1.0f;
        this.k = 12;
    }
}
