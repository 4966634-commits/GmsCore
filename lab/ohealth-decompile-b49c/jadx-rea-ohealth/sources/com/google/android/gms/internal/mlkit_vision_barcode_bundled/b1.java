package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.k2t;
import com.oplus.aiunit.vision.z3t;

/* loaded from: classes3.dex */
public final class b1 extends o implements bjr {
    private static final b1 zzb;
    private int zzd;
    private a zze;

    static {
        b1 b1Var = new b1();
        zzb = b1Var;
        o.v(b1.class, b1Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new b1();
        }
        k2t k2tVar = null;
        if (i2 == 4) {
            return new z3t(k2tVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
