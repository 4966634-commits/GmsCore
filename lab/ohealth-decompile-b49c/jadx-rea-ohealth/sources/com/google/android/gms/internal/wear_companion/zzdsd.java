package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsd implements zzjsm {
    private final zzjss zza;

    private zzdsd(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdsd zza(zzjss zzjssVar) {
        return new zzdsd(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.incomingcall.service.zzb builder = (com.google.android.libraries.wear.companion.incomingcall.service.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
