package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class i5t extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final i5t zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";

    static {
        i5t i5tVar = new i5t();
        zzb = i5tVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(i5t.class, i5tVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new i5t();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new s3t(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
