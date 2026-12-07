package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjzq extends zzjzu {
    private final zzjyc zza;
    private final boolean zzb;

    public zzjzq(zzjyc zzjycVar, boolean z) {
        this.zza = zzjycVar;
        this.zzb = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        zzjzzVar.zze(obj.toString(), null, this.zzb);
    }
}
