package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import java.util.List;

/* loaded from: classes4.dex */
public final class f31 extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o<f31, xrr> implements bjr {
    private static final f31 zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private odr zze = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private String zzg = "";
    private zzdf zzh = zzdf.zzb;

    static {
        f31 f31Var = new f31();
        zzb = f31Var;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(f31.class, f31Var);
    }

    public static f31 D(byte[] bArr, i8r i8rVar) throws zzer {
        return (f31) com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.l(zzb, bArr, i8rVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    @NonNull
    public final Object B(int i, @NonNull Object obj, @NonNull Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", wyq.class, "zzf", amq.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new f31();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new xrr(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    @NonNull
    public final List E() {
        return this.zze;
    }
}
