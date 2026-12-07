package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjaj extends zzjeu {
    private zzjbm zza = null;

    private final zzjbm zzf() {
        zzjbm zzjbmVar = this.zza;
        if (zzjbmVar != null) {
            return zzjbmVar;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        return zzf().zza(zzjgwVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzf().zzb(zzjgyVar, obj);
    }

    public final void zzc(zzjbm zzjbmVar) {
        if (this.zza != null) {
            throw new AssertionError("Delegate is already set");
        }
        this.zza = zzjbmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeu
    public final zzjbm zzd() {
        return zzf();
    }
}
