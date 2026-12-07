package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.uvr;
import com.oplus.aiunit.vision.zvr;

/* loaded from: classes3.dex */
public final class f0 extends o implements bjr {
    private static final f0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        f0 f0Var = new f0();
        zzb = f0Var;
        o.v(f0.class, f0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zvr.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new f0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new uvr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
