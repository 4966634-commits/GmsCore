package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdku implements zzfdx {
    private final /* synthetic */ zzdlt zza;
    private final /* synthetic */ CancellableContinuation zzb;

    public /* synthetic */ zzdku(zzdlt zzdltVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzdltVar;
        this.zzb = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfdx
    public final /* synthetic */ void zza(zzfdz zzfdzVar) {
        zzdlt.zzal(this.zza, this.zzb, zzfdzVar);
    }
}
