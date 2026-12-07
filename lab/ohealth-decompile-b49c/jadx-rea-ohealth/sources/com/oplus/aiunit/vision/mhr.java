package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class mhr implements oir {
    public final oir[] a;

    public mhr(oir... oirVarArr) {
        this.a = oirVarArr;
    }

    @Override // com.oplus.aiunit.vision.oir
    public final jir zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            oir oirVar = this.a[i];
            if (oirVar.zzc(cls)) {
                return oirVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.oplus.aiunit.vision.oir
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
