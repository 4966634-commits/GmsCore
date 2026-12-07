package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class e7t extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final e7t zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        e7t e7tVar = new e7t();
        zzb = e7tVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(e7t.class, e7tVar);
    }

    public static e7t F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new e7t();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new e6t(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double C() {
        return this.zze;
    }

    public final double D() {
        return this.zzf;
    }
}
