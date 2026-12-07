package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.d0r;
import com.oplus.aiunit.vision.h0r;
import com.oplus.aiunit.vision.m0r;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.yzq;
import java.util.List;

/* loaded from: classes3.dex */
public final class e extends o implements bjr {
    private static final e zzb;
    private int zzd;
    private int zze;
    private q zzg;
    private byte zzh = 2;
    private odr zzf = o.p();

    static {
        e eVar = new e();
        zzb = eVar;
        o.v(e.class, eVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", h0r.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new e();
        }
        yzq yzqVar = null;
        if (i2 == 4) {
            return new d0r(yzqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List D() {
        return this.zzf;
    }

    public final int E() {
        int iA = m0r.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
