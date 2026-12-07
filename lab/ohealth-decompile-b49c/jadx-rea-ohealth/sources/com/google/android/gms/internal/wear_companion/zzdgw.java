package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdgw {
    private final zzius zza;

    public zzdgw(zzius cwEsimBuilder) {
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        this.zza = cwEsimBuilder;
    }

    public final zziys zza() {
        zzius zziusVar = this.zza;
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzg((zzivh) zziusVar.zzR());
        return (zziys) zziunVarZzc.zzR();
    }

    public final void zzb(CompletionStatus completionStatus) {
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        this.zza.zzf(zzdgv.zza.zza(completionStatus));
    }
}
