package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.ilr;
import com.oplus.aiunit.vision.mrr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.vwr;

/* loaded from: classes3.dex */
public final class o0 extends o implements bjr {
    private static final o0 zzb;
    private int zzd;
    private int zzg;
    private a1 zzh;
    private z0 zzi;
    private x0 zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private odr zzf = o.p();
    private odr zzl = o.p();

    static {
        o0 o0Var = new o0();
        zzb = o0Var;
        o.v(o0.class, o0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", vwr.a, "zzf", c.class, "zzg", "zzh", "zzi", "zzk", "zzl", d.class, "zzj"});
        }
        if (i2 == 3) {
            return new o0();
        }
        ilr ilrVar = null;
        if (i2 == 4) {
            return new mrr(ilrVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
