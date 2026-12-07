package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsz implements zzjsm {
    private final zzjss zza;

    private zzdsz(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdsz zza(zzjss zzjssVar) {
        return new zzdsz(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.locale.impl.zzb builder = (com.google.android.libraries.wear.companion.locale.impl.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
