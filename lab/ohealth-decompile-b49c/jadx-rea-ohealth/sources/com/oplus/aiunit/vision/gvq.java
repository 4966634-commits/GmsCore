package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class gvq implements avq {
    public final krr a;
    public final String b;

    public gvq(krr krrVar, String str) {
        this.a = krrVar;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.avq
    public final krr a(ioq ioqVar) {
        krr krrVarD = this.a.d();
        krrVarD.e(this.b, ioqVar);
        return krrVarD;
    }
}
