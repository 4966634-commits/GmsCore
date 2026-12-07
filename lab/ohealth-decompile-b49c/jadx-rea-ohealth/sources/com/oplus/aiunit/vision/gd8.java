package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class gd8 implements w5l {
    public final nlm<String> a;

    public gd8(nlm<String> nlmVar) {
        this.a = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.w5l
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.w5l
    public boolean b(com.google.firebase.installations.local.b bVar) {
        if (!bVar.l() && !bVar.k() && !bVar.i()) {
            return false;
        }
        this.a.e(bVar.d());
        return true;
    }
}
