package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdch implements zzjsm {
    private final zzjss zza;

    private zzdch(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdch zza(zzjss zzjssVar) {
        return new zzdch(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.emergency.listener.zzb builder = (com.google.android.libraries.wear.companion.emergency.listener.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
