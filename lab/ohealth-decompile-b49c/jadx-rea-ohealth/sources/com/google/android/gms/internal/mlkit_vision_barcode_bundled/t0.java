package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.b4s;
import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.g4s;
import com.oplus.aiunit.vision.t3s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class t0 extends o implements bjr {
    private static final t0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private int zzi;
    private j0 zzj;
    private boolean zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private long zzp;

    static {
        t0 t0Var = new t0();
        zzb = t0Var;
        o.v(t0.class, t0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005င\u0004\u0006ဉ\u0005\u0007ဇ\u0006\b᠌\u0007\tဇ\b\nဇ\t\u000bဇ\n\fဂ\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", b4s.a, "zzi", "zzj", "zzk", "zzl", g4s.a, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new t0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new t3s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
