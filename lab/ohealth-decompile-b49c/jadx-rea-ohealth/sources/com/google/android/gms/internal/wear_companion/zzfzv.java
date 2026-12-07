package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfzv implements zzjsm {
    private final zzjss zza;

    private zzfzv(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfzv zza(zzjss zzjssVar) {
        return new zzfzv(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzfzo builder = (zzfzo) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
