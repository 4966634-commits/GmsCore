package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzimc implements zzjsm {
    private final zzjss zza;

    private zzimc(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzimc zza(zzjss zzjssVar) {
        return new zzimc(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzila builder = (zzila) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
