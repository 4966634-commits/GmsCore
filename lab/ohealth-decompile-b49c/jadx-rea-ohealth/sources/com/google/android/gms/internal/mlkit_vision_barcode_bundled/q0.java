package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.u2s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class q0 extends o implements bjr {
    private static final q0 zzb;
    private int zzd;
    private odr zze = o.p();
    private r0 zzf;
    private b0 zzg;

    static {
        q0 q0Var = new q0();
        zzb = q0Var;
        o.v(q0.class, q0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", v0.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new q0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new u2s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
