package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.List;

/* loaded from: classes3.dex */
public final class aqq extends oqq {
    public aqq() {
        this.a.add(zzbv.BITWISE_AND);
        this.a.add(zzbv.BITWISE_LEFT_SHIFT);
        this.a.add(zzbv.BITWISE_NOT);
        this.a.add(zzbv.BITWISE_OR);
        this.a.add(zzbv.BITWISE_RIGHT_SHIFT);
        this.a.add(zzbv.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(zzbv.BITWISE_XOR);
    }

    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        switch (vqq.a[hlr.c(str).ordinal()]) {
            case 1:
                hlr.f(zzbv.BITWISE_AND, 2, list);
                return new dmq(Double.valueOf(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()) & hlr.i(krrVar.b(list.get(1)).zze().doubleValue())));
            case 2:
                hlr.f(zzbv.BITWISE_LEFT_SHIFT, 2, list);
                return new dmq(Double.valueOf(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()) << ((int) (hlr.m(krrVar.b(list.get(1)).zze().doubleValue()) & 31))));
            case 3:
                hlr.f(zzbv.BITWISE_NOT, 1, list);
                return new dmq(Double.valueOf(~hlr.i(krrVar.b(list.get(0)).zze().doubleValue())));
            case 4:
                hlr.f(zzbv.BITWISE_OR, 2, list);
                return new dmq(Double.valueOf(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()) | hlr.i(krrVar.b(list.get(1)).zze().doubleValue())));
            case 5:
                hlr.f(zzbv.BITWISE_RIGHT_SHIFT, 2, list);
                return new dmq(Double.valueOf(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()) >> ((int) (hlr.m(krrVar.b(list.get(1)).zze().doubleValue()) & 31))));
            case 6:
                hlr.f(zzbv.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, list);
                return new dmq(Double.valueOf(hlr.m(krrVar.b(list.get(0)).zze().doubleValue()) >>> ((int) (hlr.m(krrVar.b(list.get(1)).zze().doubleValue()) & 31))));
            case 7:
                hlr.f(zzbv.BITWISE_XOR, 2, list);
                return new dmq(Double.valueOf(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()) ^ hlr.i(krrVar.b(list.get(1)).zze().doubleValue())));
            default:
                return super.a(str);
        }
    }
}
