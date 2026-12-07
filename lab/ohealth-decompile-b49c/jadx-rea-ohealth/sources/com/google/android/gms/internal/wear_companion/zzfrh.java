package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfrh implements zzjsm {
    private final zzjss zza;

    private zzfrh(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfrh zza(zzjss zzjssVar) {
        return new zzfrh(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzfrl builder = (zzfrl) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
