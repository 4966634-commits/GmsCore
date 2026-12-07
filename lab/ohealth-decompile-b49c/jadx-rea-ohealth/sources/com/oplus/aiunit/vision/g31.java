package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public final class g31 extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o<g31, c7s> implements bjr {
    private static final g31 zzb;
    private int zzd;
    private cxr zze;
    private fjq zzf;
    private sts zzg;

    static {
        g31 g31Var = new g31();
        zzb = g31Var;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(g31.class, g31Var);
    }

    public static c7s C() {
        return (c7s) zzb.g();
    }

    public static /* synthetic */ void E(g31 g31Var, cxr cxrVar) {
        cxrVar.getClass();
        g31Var.zze = cxrVar;
        g31Var.zzd |= 1;
    }

    public static /* synthetic */ void F(g31 g31Var, fjq fjqVar) {
        fjqVar.getClass();
        g31Var.zzf = fjqVar;
        g31Var.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    @NonNull
    public final Object B(int i, @NonNull Object obj, @NonNull Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new g31();
        }
        w1s w1sVar = null;
        if (i2 == 4) {
            return new c7s(w1sVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
