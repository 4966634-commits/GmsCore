package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* loaded from: classes4.dex */
public final class gjq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final gjq zzb;
    private int zzd;
    private int zze;
    private zzdf zzf = zzdf.zzb;

    static {
        gjq gjqVar = new gjq();
        zzb = gjqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(gjq.class, gjqVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new gjq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new tiq(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
