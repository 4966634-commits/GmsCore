package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.l4s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class u0 extends o implements bjr {
    private static final u0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        u0 u0Var = new u0();
        zzb = u0Var;
        o.v(u0.class, u0Var);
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
            return new u0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new l4s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
