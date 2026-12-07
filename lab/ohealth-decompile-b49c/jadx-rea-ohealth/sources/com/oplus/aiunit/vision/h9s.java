package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class h9s implements nas {
    public nas[] a;

    public h9s(nas... nasVarArr) {
        this.a = nasVarArr;
    }

    @Override // com.oplus.aiunit.vision.nas
    public final x9s zza(Class<?> cls) {
        for (nas nasVar : this.a) {
            if (nasVar.zzb(cls)) {
                return nasVar.zza(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
    }

    @Override // com.oplus.aiunit.vision.nas
    public final boolean zzb(Class<?> cls) {
        for (nas nasVar : this.a) {
            if (nasVar.zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
