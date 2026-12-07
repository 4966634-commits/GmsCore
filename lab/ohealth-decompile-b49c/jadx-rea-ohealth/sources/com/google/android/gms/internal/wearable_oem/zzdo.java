package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzdo implements zzdv {
    private final zzdv[] zza;

    public zzdo(zzdv... zzdvVarArr) {
        this.zza = zzdvVarArr;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdv
    public final boolean zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdv
    public final zzdu zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzdv zzdvVar = this.zza[i];
            if (zzdvVar.zzb(cls)) {
                return zzdvVar.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
