package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.yur;

/* loaded from: classes3.dex */
public final class d0 extends o implements bjr {
    private static final d0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        d0 d0Var = new d0();
        zzb = d0Var;
        o.v(d0.class, d0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new d0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new yur(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
