package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.m1s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class n0 extends o implements bjr {
    private static final n0 zzb;
    private int zzd;
    private int zze;

    static {
        n0 n0Var = new n0();
        zzb = n0Var;
        o.v(n0.class, n0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new n0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new m1s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
