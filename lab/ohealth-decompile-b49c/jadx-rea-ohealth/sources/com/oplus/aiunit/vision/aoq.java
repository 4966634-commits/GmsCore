package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class aoq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final aoq zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        aoq aoqVar = new aoq();
        zzb = aoqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(aoq.class, aoqVar);
    }

    public static aoq D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", onq.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new aoq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new jnq(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String E() {
        return this.zzg;
    }

    public final String F() {
        return this.zze;
    }

    public final int G() {
        int iA = snq.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
