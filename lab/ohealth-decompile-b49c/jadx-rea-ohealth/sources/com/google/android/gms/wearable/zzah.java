package com.google.android.gms.wearable;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzah implements Runnable {
    final /* synthetic */ com.google.android.gms.wearable.internal.zzr zza;
    final /* synthetic */ zzan zzb;

    public zzah(zzan zzanVar, com.google.android.gms.wearable.internal.zzr zzrVar) {
        this.zza = zzrVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onNotificationReceived(this.zza);
    }
}
