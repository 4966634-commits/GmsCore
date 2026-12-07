package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class dzs extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final dzs zzb;

    static {
        dzs dzsVar = new dzs();
        zzb = dzsVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(dzs.class, dzsVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        hvs hvsVar = null;
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new dzs();
        }
        if (i2 == 4) {
            return new axs(hvsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
