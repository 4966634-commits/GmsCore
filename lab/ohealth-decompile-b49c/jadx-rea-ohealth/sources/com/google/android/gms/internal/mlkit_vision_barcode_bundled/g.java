package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.g1r;
import com.oplus.aiunit.vision.k1r;
import com.oplus.aiunit.vision.o1r;
import com.oplus.aiunit.vision.yzq;

/* loaded from: classes3.dex */
public final class g extends o implements bjr {
    private static final g zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        g gVar = new g();
        zzb = gVar;
        o.v(g.class, gVar);
    }

    public static g D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", k1r.a, "zzf"});
        }
        if (i2 == 3) {
            return new g();
        }
        yzq yzqVar = null;
        if (i2 == 4) {
            return new g1r(yzqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String E() {
        return this.zzf;
    }

    public final int F() {
        int iA = o1r.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
