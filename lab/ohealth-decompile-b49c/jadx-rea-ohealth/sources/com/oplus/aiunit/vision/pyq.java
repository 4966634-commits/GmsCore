package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class pyq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final pyq zzb;
    private int zzd;
    private ncr zze = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.m();
    private ncr zzf = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.m();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        pyq pyqVar = new pyq();
        zzb = pyqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(pyq.class, pyqVar);
    }

    public static urq C() {
        return (urq) zzb.g();
    }

    public static /* synthetic */ void E(pyq pyqVar, int i) {
        pyqVar.zzd |= 2;
        pyqVar.zzh = i;
    }

    public static /* synthetic */ void F(pyq pyqVar, float f) {
        ncr ncrVar = pyqVar.zze;
        if (!ncrVar.zzc()) {
            pyqVar.zze = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.n(ncrVar);
        }
        pyqVar.zze.zzh(f);
    }

    public static /* synthetic */ void G(pyq pyqVar, float f) {
        ncr ncrVar = pyqVar.zzf;
        if (!ncrVar.zzc()) {
            pyqVar.zzf = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.n(ncrVar);
        }
        pyqVar.zzf.zzh(f);
    }

    public static /* synthetic */ void H(pyq pyqVar, int i) {
        pyqVar.zzd |= 1;
        pyqVar.zzg = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new pyq();
        }
        jhq jhqVar = null;
        if (i2 == 4) {
            return new urq(jhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
