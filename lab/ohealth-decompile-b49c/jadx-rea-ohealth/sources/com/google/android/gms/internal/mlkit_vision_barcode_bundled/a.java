package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.k7t;
import com.oplus.aiunit.vision.n6t;

/* loaded from: classes3.dex */
public final class a extends o implements bjr {
    private static final a zzb;
    private int zzd;
    private b zze;
    private boolean zzf;

    static {
        a aVar = new a();
        zzb = aVar;
        o.v(a.class, aVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new a();
        }
        n6t n6tVar = null;
        if (i2 == 4) {
            return new k7t(n6tVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
