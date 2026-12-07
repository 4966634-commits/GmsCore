package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.l4r;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.v9r;

/* loaded from: classes3.dex */
public final class q extends o implements bjr {
    private static final q zzb;
    private int zzd;
    private x0 zzi;
    private q zzj;
    private b1 zzk;
    private byte zzl = 2;
    private String zze = "";
    private odr zzf = o.p();
    private odr zzg = o.p();
    private odr zzh = o.p();

    static {
        q qVar = new q();
        zzb = qVar;
        o.v(q.class, qVar);
        o.i(x0.E(), qVar, qVar, null, 12208774, zzhf.zzk, q.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", o0.class, "zzh", o0.class, "zzg", y0.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new q();
        }
        l4r l4rVar = null;
        if (i2 == 4) {
            return new v9r(l4rVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
