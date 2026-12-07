package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjvq extends AtomicReference implements zzjtz, Runnable {
    final zzjvs zza;
    zzjtj zzb;
    long zzc;
    boolean zzd;
    boolean zze;

    public zzjvq(zzjvs zzjvsVar) {
        this.zza = zzjvsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zze(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtz
    public final /* bridge */ /* synthetic */ void zza(Object obj) throws Exception {
        throw null;
    }
}
