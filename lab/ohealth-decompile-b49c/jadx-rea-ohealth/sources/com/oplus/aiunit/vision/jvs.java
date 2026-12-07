package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class jvs extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final jvs zzb;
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
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        jvs jvsVar = new jvs();
        zzb = jvsVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(jvs.class, jvsVar);
    }

    public static jvs D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new jvs();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new wts(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String E() {
        return this.zzk;
    }

    public final String F() {
        return this.zzl;
    }

    public final String G() {
        return this.zzj;
    }

    public final String H() {
        return this.zzm;
    }

    public final String I() {
        return this.zzq;
    }

    public final String J() {
        return this.zze;
    }

    public final String K() {
        return this.zzp;
    }

    public final String L() {
        return this.zzf;
    }

    public final String M() {
        return this.zzi;
    }

    public final String N() {
        return this.zzo;
    }

    public final String O() {
        return this.zzr;
    }

    public final String P() {
        return this.zzh;
    }

    public final String Q() {
        return this.zzn;
    }

    public final String R() {
        return this.zzg;
    }
}
