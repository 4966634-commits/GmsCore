package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.lcs;
import com.oplus.aiunit.vision.o7s;
import com.oplus.aiunit.vision.odr;

/* loaded from: classes3.dex */
public final class y0 extends o implements bjr {
    private static final y0 zzb;
    private int zzd;
    private odr zze = o.p();
    private String zzf = "";

    static {
        y0 y0Var = new y0();
        zzb = y0Var;
        o.v(y0.class, y0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new y0();
        }
        o7s o7sVar = null;
        if (i2 == 4) {
            return new lcs(o7sVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
