package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.fmq;
import com.oplus.aiunit.vision.omq;

/* loaded from: classes3.dex */
public final class d extends o implements bjr {
    private static final d zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        d dVar = new d();
        zzb = dVar;
        o.v(d.class, dVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new d();
        }
        fmq fmqVar = null;
        if (i2 == 4) {
            return new omq(fmqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
