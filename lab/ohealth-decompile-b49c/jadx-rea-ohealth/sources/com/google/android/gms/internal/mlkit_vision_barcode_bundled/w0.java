package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.g5s;
import com.oplus.aiunit.vision.l5s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class w0 extends o implements bjr {
    private static final w0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        w0 w0Var = new w0();
        zzb = w0Var;
        o.v(w0.class, w0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", g5s.a, "zzg"});
        }
        if (i2 == 3) {
            return new w0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new l5s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
