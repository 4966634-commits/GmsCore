package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgpv implements zzjsm {
    private final zzjss zza;

    private zzgpv(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgpv zza(zzjss zzjssVar) {
        return new zzgpv(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.setup.status.impl.zzd builder = (com.google.android.libraries.wear.companion.setup.status.impl.zzd) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
