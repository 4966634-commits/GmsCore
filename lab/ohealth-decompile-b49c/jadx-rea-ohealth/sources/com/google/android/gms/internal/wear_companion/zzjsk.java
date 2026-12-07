package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjsk implements zzjsm {
    private zzjss zza;

    public static void zza(zzjss zzjssVar, zzjss zzjssVar2) {
        zzjsk zzjskVar = (zzjsk) zzjssVar;
        if (zzjskVar.zza != null) {
            throw new IllegalStateException();
        }
        zzjskVar.zza = zzjssVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final Object zzb() {
        zzjss zzjssVar = this.zza;
        if (zzjssVar != null) {
            return zzjssVar.zzb();
        }
        throw new IllegalStateException();
    }
}
