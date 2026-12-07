package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfad implements zzjsm {
    private final zzjss zza;

    private zzfad(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfad zza(zzjss zzjssVar) {
        return new zzfad(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.notification.service.zzb builder = (com.google.android.libraries.wear.companion.notification.service.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
