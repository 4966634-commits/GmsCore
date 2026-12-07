package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class z1s extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final z1s zzb;
    private int zzd;
    private String zze = "";
    private odr zzf = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();

    static {
        z1s z1sVar = new z1s();
        zzb = z1sVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(z1s.class, z1sVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", i5t.class});
        }
        if (i2 == 3) {
            return new z1s();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new gxr(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
