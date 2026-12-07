package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzimb implements zzjsm {
    private final zzjss zza;

    private zzimb(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzimb zza(zzjss zzjssVar) {
        return new zzimb(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzikq builder = (zzikq) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
