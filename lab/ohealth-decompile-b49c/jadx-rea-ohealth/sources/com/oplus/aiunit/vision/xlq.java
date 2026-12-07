package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class xlq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final xlq zzb;
    private int zzd;
    private byte zzg = 2;
    private String zze = "";
    private String zzf = "";

    static {
        xlq xlqVar = new xlq();
        zzb = xlqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(xlq.class, xlqVar);
    }

    public static xlq D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xlq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new glq(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String E() {
        return this.zze;
    }

    public final String F() {
        return this.zzf;
    }
}
