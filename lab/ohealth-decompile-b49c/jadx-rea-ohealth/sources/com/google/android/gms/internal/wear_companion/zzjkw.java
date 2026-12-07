package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjkw implements zzjle {
    private final zzjle[] zza;

    public zzjkw(zzjle... zzjleVarArr) {
        this.zza = zzjleVarArr;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjle
    public final boolean zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjle
    public final zzjld zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzjle zzjleVar = this.zza[i];
            if (zzjleVar.zzb(cls)) {
                return zzjleVar.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
