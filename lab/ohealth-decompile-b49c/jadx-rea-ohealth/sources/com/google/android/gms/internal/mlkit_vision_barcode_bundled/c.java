package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.olq;
import com.oplus.aiunit.vision.qkq;
import com.oplus.aiunit.vision.tcr;
import com.oplus.aiunit.vision.vkq;

/* loaded from: classes3.dex */
public final class c extends o implements bjr {
    private static final c zzb;
    private int zzd;
    private b1 zzj;
    private x0 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private tcr zzg = o.o();
    private String zzh = "";
    private String zzi = "";

    static {
        c cVar = new c();
        zzb = cVar;
        o.v(c.class, cVar);
        o.i(x0.E(), cVar, cVar, null, 308676116, zzhf.zzk, c.class);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return o.s(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", olq.a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new c();
        }
        qkq qkqVar = null;
        if (i2 == 4) {
            return new vkq(qkqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
