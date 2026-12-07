package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.dyr;
import com.oplus.aiunit.vision.iyr;
import com.oplus.aiunit.vision.nyr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.ryr;
import com.oplus.aiunit.vision.tcr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.wyr;

/* loaded from: classes3.dex */
public final class i0 extends o implements bjr {
    private static final i0 zzb;
    private int zzd;
    private int zze;
    private g0 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private odr zzf = o.p();
    private int zzg = -1;
    private String zzi = "";
    private tcr zzl = o.o();
    private String zzm = "";

    static {
        i0 i0Var = new i0();
        zzb = i0Var;
        o.v(i0.class, i0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", dyr.a, "zzf", h0.class, "zzg", "zzh", "zzi", "zzj", nyr.a, "zzk", ryr.a, "zzl", "zzm", "zzn", wyr.a});
        }
        if (i2 == 3) {
            return new i0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new iyr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
