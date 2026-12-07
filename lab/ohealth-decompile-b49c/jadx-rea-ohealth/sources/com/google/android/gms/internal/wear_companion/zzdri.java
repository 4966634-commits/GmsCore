package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdri implements zzjsm {
    private final zzjss zza;

    private zzdri(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdri zza(zzjss zzjssVar) {
        return new zzdri(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzdrf builder = (zzdrf) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
