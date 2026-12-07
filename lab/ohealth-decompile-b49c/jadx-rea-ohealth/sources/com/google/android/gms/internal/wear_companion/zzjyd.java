package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
final class zzjyd implements zzjxt {
    final /* synthetic */ Type zza;
    final /* synthetic */ Executor zzb;

    public zzjyd(zzjyi zzjyiVar, Type type, Executor executor) {
        this.zza = type;
        this.zzb = executor;
        Objects.requireNonNull(zzjyiVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxt
    public final Type zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxt
    public final /* synthetic */ Object zzb(zzjxr zzjxrVar) {
        Executor executor = this.zzb;
        return executor == null ? zzjxrVar : new zzjyh(executor, zzjxrVar);
    }
}
