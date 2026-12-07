package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfyz implements zzjsm {
    private final zzjss zza;

    private zzfyz(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfyz zza(zzjss zzjssVar) {
        return new zzfyz(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzfyr builder = (zzfyr) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
