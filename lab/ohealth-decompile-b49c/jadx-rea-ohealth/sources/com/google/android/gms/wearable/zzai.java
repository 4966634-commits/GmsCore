package com.google.android.gms.wearable;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzai implements Runnable {
    final /* synthetic */ com.google.android.gms.wearable.internal.zzo zza;
    final /* synthetic */ zzan zzb;

    public zzai(zzan zzanVar, com.google.android.gms.wearable.internal.zzo zzoVar) {
        this.zza = zzoVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onEntityUpdate(this.zza);
    }
}
