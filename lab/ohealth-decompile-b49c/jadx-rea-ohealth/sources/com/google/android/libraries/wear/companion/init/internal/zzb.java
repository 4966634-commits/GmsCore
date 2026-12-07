package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;

/* loaded from: classes4.dex */
public final class zzb implements zzjsm {
    private final zza zza;

    private zzb(zza zzaVar) {
        this.zza = zzaVar;
    }

    public static zzb zza(zza zzaVar) {
        return new zzb(zzaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context contextZza = this.zza.zza();
        zzjsr.zzb(contextZza);
        return contextZza;
    }
}
