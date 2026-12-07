package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfyi implements zzjsm {
    private final zzjss zza;

    private zzfyi(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfyi zza(zzjss zzjssVar) {
        return new zzfyi(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.remoteintent.service.zzb builder = (com.google.android.libraries.wear.companion.remoteintent.service.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
