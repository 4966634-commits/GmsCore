package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* loaded from: classes3.dex */
final class zzisn extends zzisr {
    private static final zzisn zza = new zzisn(zzisr.zze());
    private final AtomicReference zzb;

    public zzisn(zzisr zzisrVar) {
        this.zzb = new AtomicReference(zzisrVar);
    }

    public static final zzisn zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisr
    public final boolean zzb(String str, Level level, boolean z) {
        ((zzisr) this.zzb.get()).zzb(str, level, z);
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisr
    public final zzitd zzc() {
        return ((zzisr) this.zzb.get()).zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisr
    public final zzirf zzd() {
        return ((zzisr) this.zzb.get()).zzd();
    }
}
