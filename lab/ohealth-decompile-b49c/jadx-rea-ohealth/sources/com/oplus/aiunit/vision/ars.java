package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes4.dex */
public final class ars extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final ars zzb;
    private int zzd;
    private com.google.android.gms.internal.mlkit_vision_barcode_bundled.f zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private odr zzh = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private odr zzi = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private odr zzj = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private odr zzk = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
    private String zzl = "";

    static {
        ars arsVar = new ars();
        zzb = arsVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(ars.class, arsVar);
    }

    public static ars E() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", com.google.android.gms.internal.mlkit_vision_barcode_bundled.g.class, "zzi", d2t.class, "zzj", "zzk", com.google.android.gms.internal.mlkit_vision_barcode_bundled.e.class, "zzl"});
        }
        if (i2 == 3) {
            return new ars();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new jos(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final com.google.android.gms.internal.mlkit_vision_barcode_bundled.f C() {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.f fVar = this.zze;
        return fVar == null ? com.google.android.gms.internal.mlkit_vision_barcode_bundled.f.D() : fVar;
    }

    public final String F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzk;
    }

    public final List I() {
        return this.zzi;
    }

    public final List J() {
        return this.zzh;
    }

    public final List K() {
        return this.zzj;
    }
}
