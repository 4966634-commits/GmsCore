package com.google.android.gms.wearable;

import com.google.android.gms.wearable.internal.zzmi;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzad implements Runnable {
    final /* synthetic */ zzmi zza;
    final /* synthetic */ zzan zzb;

    public zzad(zzan zzanVar, zzmi zzmiVar) {
        this.zza = zzmiVar;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onPeerConnected(this.zza);
    }
}
