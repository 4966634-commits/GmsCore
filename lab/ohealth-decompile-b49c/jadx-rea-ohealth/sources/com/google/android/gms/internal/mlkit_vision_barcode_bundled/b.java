package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.ajq;
import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.kts;
import com.oplus.aiunit.vision.ljq;

/* loaded from: classes3.dex */
public final class b extends o implements bjr {
    private static final b zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        b bVar = new b();
        zzb = bVar;
        o.v(b.class, bVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", kts.a, "zzf"});
        }
        if (i2 == 3) {
            return new b();
        }
        ajq ajqVar = null;
        if (i2 == 4) {
            return new ljq(ajqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
