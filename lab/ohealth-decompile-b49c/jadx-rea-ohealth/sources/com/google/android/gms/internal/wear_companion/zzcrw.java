package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcrw implements zzjsm {
    private final zzjss zza;

    private zzcrw(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcrw zza(zzjss zzjssVar) {
        return new zzcrw(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.communication.wearable.wls.zza builder = (com.google.android.libraries.wear.companion.communication.wearable.wls.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
