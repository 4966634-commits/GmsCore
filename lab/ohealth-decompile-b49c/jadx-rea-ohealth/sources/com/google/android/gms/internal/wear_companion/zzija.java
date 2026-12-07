package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzija implements zzjsm {
    private final zzjss zza;

    private zzija(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzija zza(zzjss zzjssVar) {
        return new zzija(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzifp builder = (zzifp) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
