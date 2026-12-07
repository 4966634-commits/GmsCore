package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzimd implements zzjsm {
    private final zzjss zza;

    private zzimd(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzimd zza(zzjss zzjssVar) {
        return new zzimd(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.wifi.zzb builder = (com.google.android.libraries.wear.companion.wifi.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
