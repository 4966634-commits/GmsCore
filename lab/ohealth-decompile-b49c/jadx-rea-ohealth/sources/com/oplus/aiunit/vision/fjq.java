package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* loaded from: classes4.dex */
public final class fjq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final fjq zzb;
    private int zzd;
    private String zze = "";
    private zzdf zzf;
    private String zzg;
    private zzdf zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        fjq fjqVar = new fjq();
        zzb = fjqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(fjq.class, fjqVar);
    }

    public fjq() {
        zzdf zzdfVar = zzdf.zzb;
        this.zzf = zzdfVar;
        this.zzg = "";
        this.zzh = zzdfVar;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static siq C() {
        return (siq) zzb.g();
    }

    public static /* synthetic */ void E(fjq fjqVar, zzdf zzdfVar) {
        zzdfVar.getClass();
        fjqVar.zzd |= 2;
        fjqVar.zzf = zzdfVar;
    }

    public static /* synthetic */ void F(fjq fjqVar, zzdf zzdfVar) {
        zzdfVar.getClass();
        fjqVar.zzd |= 8;
        fjqVar.zzh = zzdfVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new fjq();
        }
        diq diqVar = null;
        if (i2 == 4) {
            return new siq(diqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
