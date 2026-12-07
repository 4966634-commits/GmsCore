package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.d3s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class r0 extends o implements bjr {
    private static final r0 zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        r0 r0Var = new r0();
        zzb = r0Var;
        o.v(r0.class, r0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new r0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new d3s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
