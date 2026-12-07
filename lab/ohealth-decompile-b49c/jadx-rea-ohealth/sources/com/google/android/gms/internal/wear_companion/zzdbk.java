package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbk implements zzjsm {
    private final zzjss zza;

    private zzdbk(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdbk zza(zzjss zzjssVar) {
        return new zzdbk(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzh builder = (com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzh) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
