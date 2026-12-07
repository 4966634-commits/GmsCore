package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.hcr;
import com.oplus.aiunit.vision.j0s;
import com.oplus.aiunit.vision.n0s;
import com.oplus.aiunit.vision.s0s;
import com.oplus.aiunit.vision.utr;

/* loaded from: classes3.dex */
public final class l0 extends o implements bjr {
    private static final l0 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private zzdf zzh = zzdf.zzb;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        l0 l0Var = new l0();
        zzb = l0Var;
        o.v(l0.class, l0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            hcr hcrVar = n0s.a;
            hcr hcrVar2 = s0s.a;
            return o.s(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", hcrVar, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", hcrVar2, "zzn", hcrVar2, "zzo"});
        }
        if (i2 == 3) {
            return new l0();
        }
        utr utrVar = null;
        if (i2 == 4) {
            return new j0s(utrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
