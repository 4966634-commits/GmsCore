package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzctc implements zzjsm {
    private final zzjss zza;

    private zzctc(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzctc zza(zzjss zzjssVar) {
        return new zzctc(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.companiondevicemanager.service.zzg builder = (com.google.android.libraries.wear.companion.companiondevicemanager.service.zzg) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
