package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbj implements zzjsm {
    private final zzjss zza;

    private zzdbj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdbj zza(zzjss zzjssVar) {
        return new zzdbj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzdag builder = (zzdag) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
