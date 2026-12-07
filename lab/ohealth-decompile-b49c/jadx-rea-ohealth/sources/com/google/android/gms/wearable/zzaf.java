package com.google.android.gms.wearable;

import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzaf implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ zzan zzb;

    public zzaf(zzan zzanVar, List list) {
        this.zza = list;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onConnectedNodes(this.zza);
    }
}
