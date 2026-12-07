package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* loaded from: classes3.dex */
final class zzjyh implements zzjxr {
    final Executor zza;
    final zzjxr zzb;

    public zzjyh(Executor executor, zzjxr zzjxrVar) {
        this.zza = executor;
        this.zzb = zzjxrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final void zza(zzjxu zzjxuVar) {
        Objects.requireNonNull(zzjxuVar, "callback == null");
        this.zzb.zza(new zzjyg(this, zzjxuVar));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final void zzb() {
        this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final boolean zzc() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzjxr clone() {
        return new zzjyh(this.zza, this.zzb.clone());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final Request zze() {
        return this.zzb.zze();
    }
}
