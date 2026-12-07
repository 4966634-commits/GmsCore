package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* loaded from: classes4.dex */
public final class cxr extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final cxr zzb;
    private int zzd;
    private fgr zzj;
    private com.google.android.gms.internal.mlkit_vision_barcode_bundled.a0 zzl;
    private String zze = "";
    private zzdf zzf = zzdf.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = y6a.PRIORITY_HIGH_20;
    private int zzn = 4;
    private int zzo = 2;

    static {
        cxr cxrVar = new cxr();
        zzb = cxrVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(cxr.class, cxrVar);
    }

    public static vrr C() {
        return (vrr) zzb.g();
    }

    public static /* synthetic */ void E(cxr cxrVar, fgr fgrVar) {
        fgrVar.getClass();
        cxrVar.zzj = fgrVar;
        cxrVar.zzd |= 32;
    }

    public static /* synthetic */ void F(cxr cxrVar, zzdf zzdfVar) {
        zzdfVar.getClass();
        cxrVar.zzd |= 2;
        cxrVar.zzf = zzdfVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new cxr();
        }
        rlr rlrVar = null;
        if (i2 == 4) {
            return new vrr(rlrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
