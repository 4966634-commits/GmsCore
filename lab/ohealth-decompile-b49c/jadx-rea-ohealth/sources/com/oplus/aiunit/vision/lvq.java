package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.List;

/* loaded from: classes3.dex */
public final class lvq extends oqq {
    public lvq() {
        this.a.add(zzbv.ADD);
        this.a.add(zzbv.DIVIDE);
        this.a.add(zzbv.MODULUS);
        this.a.add(zzbv.MULTIPLY);
        this.a.add(zzbv.NEGATE);
        this.a.add(zzbv.POST_DECREMENT);
        this.a.add(zzbv.POST_INCREMENT);
        this.a.add(zzbv.PRE_DECREMENT);
        this.a.add(zzbv.PRE_INCREMENT);
        this.a.add(zzbv.SUBTRACT);
    }

    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        switch (awq.a[hlr.c(str).ordinal()]) {
            case 1:
                hlr.f(zzbv.ADD, 2, list);
                ioq ioqVarB = krrVar.b(list.get(0));
                ioq ioqVarB2 = krrVar.b(list.get(1));
                if (!(ioqVarB instanceof ymq) && !(ioqVarB instanceof woq) && !(ioqVarB2 instanceof ymq) && !(ioqVarB2 instanceof woq)) {
                    return new dmq(Double.valueOf(ioqVarB.zze().doubleValue() + ioqVarB2.zze().doubleValue()));
                }
                return new woq(ioqVarB.zzf() + ioqVarB2.zzf());
            case 2:
                hlr.f(zzbv.DIVIDE, 2, list);
                return new dmq(Double.valueOf(krrVar.b(list.get(0)).zze().doubleValue() / krrVar.b(list.get(1)).zze().doubleValue()));
            case 3:
                hlr.f(zzbv.MODULUS, 2, list);
                return new dmq(Double.valueOf(krrVar.b(list.get(0)).zze().doubleValue() % krrVar.b(list.get(1)).zze().doubleValue()));
            case 4:
                hlr.f(zzbv.MULTIPLY, 2, list);
                return new dmq(Double.valueOf(krrVar.b(list.get(0)).zze().doubleValue() * krrVar.b(list.get(1)).zze().doubleValue()));
            case 5:
                hlr.f(zzbv.NEGATE, 1, list);
                return new dmq(Double.valueOf(krrVar.b(list.get(0)).zze().doubleValue() * (-1.0d)));
            case 6:
            case 7:
                hlr.g(str, 2, list);
                ioq ioqVarB3 = krrVar.b(list.get(0));
                krrVar.b(list.get(1));
                return ioqVarB3;
            case 8:
            case 9:
                hlr.g(str, 1, list);
                return krrVar.b(list.get(0));
            case 10:
                hlr.f(zzbv.SUBTRACT, 2, list);
                return new dmq(Double.valueOf(krrVar.b(list.get(0)).zze().doubleValue() + new dmq(Double.valueOf(krrVar.b(list.get(1)).zze().doubleValue() * (-1.0d))).zze().doubleValue()));
            default:
                return super.a(str);
        }
    }
}
