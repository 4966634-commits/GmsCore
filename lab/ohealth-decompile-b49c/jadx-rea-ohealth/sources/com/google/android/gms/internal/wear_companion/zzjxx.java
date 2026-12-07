package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.CompletableFuture;

/* loaded from: classes3.dex */
final class zzjxx extends CompletableFuture {
    private final zzjxr zza;

    public zzjxx(zzjxr zzjxrVar) {
        this.zza = zzjxrVar;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        if (z) {
            this.zza.zzb();
        }
        return super.cancel(z);
    }
}
