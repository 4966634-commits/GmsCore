package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzips implements Runnable {
    final /* synthetic */ zzipr zza;
    final /* synthetic */ zzipt zzb;

    public zzips(zzipt zziptVar, zzipr zziprVar) {
        this.zza = zziprVar;
        Objects.requireNonNull(zziptVar);
        this.zzb = zziptVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc().remove(this.zza);
    }
}
