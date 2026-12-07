package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfzj implements zzjsm {
    private final zzjss zza;

    private zzfzj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfzj zza(zzjss zzjssVar) {
        return new zzfzj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzfzd builder = (zzfzd) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
