package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes3.dex */
public final class frs extends gnq {
    public final /* synthetic */ qos k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frs(bhs bhsVar, String str, qos qosVar) {
        super(str);
        this.k = qosVar;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        hlr.g("getValue", 2, list);
        ioq ioqVarB = krrVar.b(list.get(0));
        ioq ioqVarB2 = krrVar.b(list.get(1));
        String strZza = this.k.zza(ioqVarB.zzf());
        return strZza != null ? new woq(strZza) : ioqVarB2;
    }
}
