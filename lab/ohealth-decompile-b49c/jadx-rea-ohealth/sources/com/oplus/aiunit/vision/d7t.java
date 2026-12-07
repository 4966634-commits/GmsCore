package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class d7t extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final d7t zzb;

    static {
        d7t d7tVar = new d7t();
        zzb = d7tVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(d7t.class, d7tVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        g5t g5tVar = null;
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new d7t();
        }
        if (i2 == 4) {
            return new d6t(g5tVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
