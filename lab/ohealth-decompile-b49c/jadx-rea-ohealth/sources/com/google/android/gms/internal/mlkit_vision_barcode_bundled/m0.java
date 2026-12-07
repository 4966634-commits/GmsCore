package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.b1s;
import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.f1s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class m0 extends o implements bjr {
    private static final m0 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        m0 m0Var = new m0();
        zzb = m0Var;
        o.v(m0.class, m0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", b1s.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new m0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new f1s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
