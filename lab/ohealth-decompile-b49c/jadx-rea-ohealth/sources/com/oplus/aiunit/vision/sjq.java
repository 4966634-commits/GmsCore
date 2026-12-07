package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class sjq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final sjq zzb;
    private odr zzd = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();

    static {
        sjq sjqVar = new sjq();
        zzb = sjqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(sjq.class, sjqVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", gjq.class});
        }
        if (i2 == 3) {
            return new sjq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new eiq(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
