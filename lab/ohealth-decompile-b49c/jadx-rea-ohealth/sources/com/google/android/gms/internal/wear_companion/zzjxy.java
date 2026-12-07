package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/* loaded from: classes3.dex */
final class zzjxy implements zzjxu {
    private final CompletableFuture zza;

    public zzjxy(zzjxz zzjxzVar, CompletableFuture completableFuture) {
        Objects.requireNonNull(zzjxzVar);
        this.zza = completableFuture;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        this.zza.complete(zzkacVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        this.zza.completeExceptionally(th);
    }
}
