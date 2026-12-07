package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes3.dex */
public final class w3t extends gnq {
    public iiq k;

    public w3t(iiq iiqVar) {
        super("internal.registerCallback");
        this.k = iiqVar;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        hlr.g(this.i, 3, list);
        String strZzf = krrVar.b(list.get(0)).zzf();
        ioq ioqVarB = krrVar.b(list.get(1));
        if (!(ioqVarB instanceof poq)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        ioq ioqVarB2 = krrVar.b(list.get(2));
        if (!(ioqVarB2 instanceof coq)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        coq coqVar = (coq) ioqVarB2;
        if (!coqVar.zzc("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.k.c(strZzf, coqVar.zzc("priority") ? hlr.i(coqVar.zza("priority").zze().doubleValue()) : 1000, (poq) ioqVarB, coqVar.zza("type").zzf());
        return ioq.P;
    }
}
