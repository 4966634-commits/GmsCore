package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.hwr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.w4s;

/* loaded from: classes3.dex */
public final class v0 extends o implements bjr {
    private static final v0 zzb;
    private int zzd;
    private int zze;
    private t0 zzf;
    private k0 zzg;
    private c0 zzh;
    private n0 zzi;
    private i0 zzj;
    private e0 zzk;
    private w0 zzl;
    private f0 zzm;
    private l0 zzn;
    private m0 zzo;
    private m0 zzp;
    private m0 zzq;
    private boolean zzr;
    private j0 zzs;
    private int zzt = -1;
    private boolean zzu;
    private u0 zzv;
    private d0 zzw;

    static {
        v0 v0Var = new v0();
        zzb = v0Var;
        o.v(v0.class, v0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\n\u0007ဉ\u000b\bဉ\f\tဇ\r\nဉ\u0005\u000bဉ\u000e\fဉ\u0006\rဉ\u0007\u000eင\u000f\u000fဉ\b\u0010ဇ\u0010\u0011ဉ\u0011\u0012ဉ\t\u0013ဉ\u0012", new Object[]{"zzd", "zze", hwr.a, "zzf", "zzg", "zzh", "zzi", "zzo", "zzp", "zzq", "zzr", "zzj", "zzs", "zzk", "zzl", "zzt", "zzm", "zzu", "zzv", "zzn", "zzw"});
        }
        if (i2 == 3) {
            return new v0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new w4s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
