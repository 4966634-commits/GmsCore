package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.mwr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.rwr;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class g0 extends o implements bjr {
    private static final g0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private odr zzg = o.p();
    private int zzh;

    static {
        g0 g0Var = new g0();
        zzb = g0Var;
        o.v(g0.class, g0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", rwr.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new g0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new mwr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
