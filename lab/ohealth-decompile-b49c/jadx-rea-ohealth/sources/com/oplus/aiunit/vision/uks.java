package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class uks extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final uks zzb;
    private int zzd = 0;
    private Object zze;

    static {
        uks uksVar = new uks();
        zzb = uksVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(uks.class, uksVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", dzs.class, d7t.class, q3t.class});
        }
        if (i2 == 3) {
            return new uks();
        }
        bcs bcsVar = null;
        if (i2 == 4) {
            return new sgs(bcsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
