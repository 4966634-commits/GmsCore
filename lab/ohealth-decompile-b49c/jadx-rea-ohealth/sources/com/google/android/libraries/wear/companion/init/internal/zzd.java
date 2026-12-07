package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;

/* loaded from: classes4.dex */
public final class zzd implements zzjsm {
    private final zza zza;

    private zzd(zza zzaVar) {
        this.zza = zzaVar;
    }

    public static zzd zza(zza zzaVar) {
        return new zzd(zzaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context contextZzb = this.zza.zzb();
        zzjsr.zzb(contextZzb);
        return contextZzb;
    }
}
