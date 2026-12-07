package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcdz implements zzjsm {
    private final zzjss zza;

    private zzcdz(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcdz zza(zzjss zzjssVar) {
        return new zzcdz(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.calendar.scheduler.zzh builder = (com.google.android.libraries.wear.companion.calendar.scheduler.zzh) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
