package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbwf implements zzjsm {
    private final zzjss zza;

    private zzbwf(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbwf zza(zzjss zzjssVar) {
        return new zzbwf(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzbve builder = (zzbve) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
