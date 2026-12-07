package com.google.android.gms.wearable;

import com.google.android.gms.wearable.internal.zzbb;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzag implements Runnable {
    final /* synthetic */ zzbb zza;
    final /* synthetic */ zzan zzb;

    public zzag(zzan zzanVar, zzbb zzbbVar) {
        this.zza = zzbbVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onCapabilityChanged(this.zza);
    }
}
