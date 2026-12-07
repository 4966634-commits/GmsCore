package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Type;

/* loaded from: classes3.dex */
final class zzjxw implements zzjxt {
    private final Type zza;

    public zzjxw(Type type) {
        this.zza = type;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxt
    public final Type zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxt
    public final /* synthetic */ Object zzb(zzjxr zzjxrVar) {
        zzjxx zzjxxVar = new zzjxx(zzjxrVar);
        zzjxrVar.zza(new zzjxv(this, zzjxxVar));
        return zzjxxVar;
    }
}
