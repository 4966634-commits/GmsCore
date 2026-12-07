package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class sts extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final sts zzb;
    private odr zzd = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private odr zze = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();

    static {
        sts stsVar = new sts();
        zzb = stsVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(sts.class, stsVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", uks.class, "zze", uks.class});
        }
        if (i2 == 3) {
            return new sts();
        }
        gos gosVar = null;
        if (i2 == 4) {
            return new xqs(gosVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
