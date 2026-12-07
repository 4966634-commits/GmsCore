package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class d2t extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final d2t zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        d2t d2tVar = new d2t();
        zzb = d2tVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(d2t.class, d2tVar);
    }

    public static d2t D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", fzs.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new d2t();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new cxs(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String E() {
        return this.zzf;
    }

    public final String F() {
        return this.zzh;
    }

    public final String G() {
        return this.zzg;
    }

    public final int H() {
        int iA = t0t.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
