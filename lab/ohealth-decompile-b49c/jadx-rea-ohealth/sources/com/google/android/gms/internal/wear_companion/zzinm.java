package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzinm implements zzjsm {
    private final zzjss zza;

    private zzinm(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzinm zza(zzjss zzjssVar) {
        return new zzinm(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzimj builder = (zzimj) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
