package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class blq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final blq zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        blq blqVar = new blq();
        zzb = blqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(blq.class, blqVar);
    }

    public static ikq E() {
        return (ikq) zzb.g();
    }

    public static /* synthetic */ void G(blq blqVar, int i) {
        blqVar.zzd |= 1;
        blqVar.zze = i;
    }

    public static /* synthetic */ void H(blq blqVar, int i) {
        blqVar.zzd |= 2;
        blqVar.zzf = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new blq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new ikq(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int C() {
        return this.zze;
    }

    public final int D() {
        return this.zzf;
    }
}
