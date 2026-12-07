package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/* loaded from: classes3.dex */
final class zzjxv implements zzjxu {
    private final CompletableFuture zza;

    public zzjxv(zzjxw zzjxwVar, CompletableFuture completableFuture) {
        Objects.requireNonNull(zzjxwVar);
        this.zza = completableFuture;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        if (zzkacVar.zzg()) {
            this.zza.complete(zzkacVar.zzh());
        } else {
            this.zza.completeExceptionally(new zzjyj(zzkacVar));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        this.zza.completeExceptionally(th);
    }
}
