package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.c0s;
import com.oplus.aiunit.vision.g0s;
import com.oplus.aiunit.vision.hcr;
import com.oplus.aiunit.vision.rzr;
import com.oplus.aiunit.vision.utr;
import com.oplus.aiunit.vision.wzr;

/* loaded from: classes3.dex */
public final class k0 extends o implements bjr {
    private static final k0 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzg = true;
    private String zzl = "";
    private String zzm = "";

    static {
        k0 k0Var = new k0();
        zzb = k0Var;
        o.v(k0.class, k0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            hcr hcrVar = g0s.a;
            hcr hcrVar2 = rzr.a;
            hcr hcrVar3 = c0s.a;
            return o.s(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", hcrVar, "zzg", "zzh", hcrVar2, "zzi", hcrVar3, "zzj", hcrVar3, "zzk", hcrVar3, "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new k0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new wzr(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
