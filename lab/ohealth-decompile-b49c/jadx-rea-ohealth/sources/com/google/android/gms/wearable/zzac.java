package com.google.android.gms.wearable;

import com.google.android.gms.wearable.internal.zzll;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzac implements Runnable {
    final /* synthetic */ zzll zza;
    final /* synthetic */ zzan zzb;

    public zzac(zzan zzanVar, zzll zzllVar) {
        this.zza = zzllVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onMessageReceived(this.zza);
    }
}
