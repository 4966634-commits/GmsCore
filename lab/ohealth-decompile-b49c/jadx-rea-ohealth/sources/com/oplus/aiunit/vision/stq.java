package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.List;

/* loaded from: classes3.dex */
public final class stq extends oqq {
    public stq() {
        this.a.add(zzbv.AND);
        this.a.add(zzbv.NOT);
        this.a.add(zzbv.OR);
    }

    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        int i = kuq.a[hlr.c(str).ordinal()];
        if (i == 1) {
            hlr.f(zzbv.AND, 2, list);
            ioq ioqVarB = krrVar.b(list.get(0));
            return !ioqVarB.zzd().booleanValue() ? ioqVarB : krrVar.b(list.get(1));
        }
        if (i == 2) {
            hlr.f(zzbv.NOT, 1, list);
            return new llq(Boolean.valueOf(!krrVar.b(list.get(0)).zzd().booleanValue()));
        }
        if (i != 3) {
            return super.a(str);
        }
        hlr.f(zzbv.OR, 2, list);
        ioq ioqVarB2 = krrVar.b(list.get(0));
        return ioqVarB2.zzd().booleanValue() ? ioqVarB2 : krrVar.b(list.get(1));
    }
}
