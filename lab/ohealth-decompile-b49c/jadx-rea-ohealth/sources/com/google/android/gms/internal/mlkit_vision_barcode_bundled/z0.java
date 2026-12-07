package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.els;
import com.oplus.aiunit.vision.ncr;
import com.oplus.aiunit.vision.sos;
import com.oplus.aiunit.vision.tcr;

/* loaded from: classes3.dex */
public final class z0 extends o implements bjr {
    private static final z0 zzb;
    private int zzd;
    private x0 zzj;
    private byte zzk = 2;
    private tcr zze = o.o();
    private ncr zzf = o.m();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        z0 z0Var = new z0();
        zzb = z0Var;
        o.v(z0.class, z0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new z0();
        }
        els elsVar = null;
        if (i2 == 4) {
            return new sos(elsVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
