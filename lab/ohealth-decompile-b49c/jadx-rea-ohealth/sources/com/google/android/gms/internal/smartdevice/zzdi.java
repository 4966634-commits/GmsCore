package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzdi implements zzdp {
    private final zzdp[] zza;

    public zzdi(zzdp... zzdpVarArr) {
        this.zza = zzdpVarArr;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdp
    public final zzdo zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzdp zzdpVar = this.zza[i];
            if (zzdpVar.zzc(cls)) {
                return zzdpVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdp
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
