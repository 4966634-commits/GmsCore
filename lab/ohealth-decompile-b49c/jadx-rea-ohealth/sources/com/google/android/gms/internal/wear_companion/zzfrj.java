package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfrj implements zzjsm {
    private final zzjss zza;

    private zzfrj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfrj zza(zzjss zzjssVar) {
        return new zzfrj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzfqc builder = (zzfqc) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
