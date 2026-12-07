package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.hvr;
import com.oplus.aiunit.vision.mvr;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class e0 extends o implements bjr {
    private static final e0 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        e0 e0Var = new e0();
        zzb = e0Var;
        o.v(e0.class, e0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", mvr.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new e0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new hvr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
