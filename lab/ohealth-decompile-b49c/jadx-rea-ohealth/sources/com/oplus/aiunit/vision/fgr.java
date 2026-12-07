package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class fgr extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final fgr zzb;
    private odr zzd = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();

    static {
        fgr fgrVar = new fgr();
        zzb = fgrVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(fgr.class, fgrVar);
    }

    public static gar C() {
        return (gar) zzb.g();
    }

    public static /* synthetic */ void E(fgr fgrVar, pyq pyqVar) {
        pyqVar.getClass();
        odr odrVar = fgrVar.zzd;
        if (!odrVar.zzc()) {
            fgrVar.zzd = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.q(odrVar);
        }
        fgrVar.zzd.add(pyqVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", pyq.class});
        }
        if (i2 == 3) {
            return new fgr();
        }
        v4r v4rVar = null;
        if (i2 == 4) {
            return new gar(v4rVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
