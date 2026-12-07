package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.dyr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.uxr;

/* loaded from: classes3.dex */
public final class h0 extends o implements bjr {
    private static final h0 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        h0 h0Var = new h0();
        zzb = h0Var;
        o.v(h0.class, h0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", dyr.a, "zzf"});
        }
        if (i2 == 3) {
            return new h0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new uxr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
