package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgpp implements zzjsm {
    private final zzjss zza;

    private zzgpp(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgpp zza(zzjss zzjssVar) {
        return new zzgpp(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzgly builder = (zzgly) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
