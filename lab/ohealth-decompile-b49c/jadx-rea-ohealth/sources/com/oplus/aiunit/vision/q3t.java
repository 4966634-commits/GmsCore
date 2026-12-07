package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* loaded from: classes4.dex */
public final class q3t extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final q3t zzb;
    private int zzd;
    private com.google.android.gms.internal.mlkit_vision_barcode_bundled.a0 zzf;
    private zzdf zze = zzdf.zzb;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        q3t q3tVar = new q3t();
        zzb = q3tVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(q3t.class, q3tVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new q3t();
        }
        r0t r0tVar = null;
        if (i2 == 4) {
            return new b2t(r0tVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
