package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbu implements zzjsm {
    private final zzjss zza;

    private zzdbu(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdbu zza(zzjss zzjssVar) {
        return new zzdbu(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzdbn builder = (zzdbn) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
