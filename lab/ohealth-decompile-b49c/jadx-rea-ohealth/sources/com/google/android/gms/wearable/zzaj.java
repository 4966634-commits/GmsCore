package com.google.android.gms.wearable;

import com.google.android.gms.wearable.internal.zzbz;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzaj implements Runnable {
    final /* synthetic */ zzbz zza;
    final /* synthetic */ zzan zzb;

    public zzaj(zzan zzanVar, zzbz zzbzVar) {
        this.zza = zzbzVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzan zzanVar = this.zzb;
        zzbz zzbzVar = this.zza;
        WearableListenerService wearableListenerService = zzanVar.zza;
        zzbzVar.zza(wearableListenerService);
        zzbzVar.zza(wearableListenerService.zzf());
    }
}
