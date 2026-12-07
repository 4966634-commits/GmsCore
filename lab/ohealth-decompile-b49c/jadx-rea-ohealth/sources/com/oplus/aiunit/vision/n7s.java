package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class n7s extends gnq {
    public final jjq k;

    public n7s(jjq jjqVar) {
        super("internal.eventLogger");
        this.k = jjqVar;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        hlr.g(this.i, 3, list);
        String strZzf = krrVar.b(list.get(0)).zzf();
        long jA = (long) hlr.a(krrVar.b(list.get(1)).zze().doubleValue());
        ioq ioqVarB = krrVar.b(list.get(2));
        this.k.c(strZzf, jA, ioqVarB instanceof coq ? hlr.e((coq) ioqVarB) : new HashMap<>());
        return ioq.P;
    }
}
