package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.izr;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class j0 extends o implements bjr {
    private static final j0 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        j0 j0Var = new j0();
        zzb = j0Var;
        o.v(j0.class, j0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new j0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new izr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
