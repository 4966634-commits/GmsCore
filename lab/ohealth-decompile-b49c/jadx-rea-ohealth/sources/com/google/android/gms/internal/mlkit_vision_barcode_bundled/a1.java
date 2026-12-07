package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.izs;
import com.oplus.aiunit.vision.jxs;

/* loaded from: classes3.dex */
public final class a1 extends o implements bjr {
    private static final a1 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private x0 zzg;
    private byte zzh = 2;

    static {
        a1 a1Var = new a1();
        zzb = a1Var;
        o.v(a1.class, a1Var);
        o.i(x0.E(), a1Var, a1Var, null, 13258261, zzhf.zzk, a1.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new a1();
        }
        jxs jxsVar = null;
        if (i2 == 4) {
            return new izs(jxsVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
