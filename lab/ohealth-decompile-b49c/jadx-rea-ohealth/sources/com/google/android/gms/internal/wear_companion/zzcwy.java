package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcwy implements zzjsm {
    private final zzjss zza;

    private zzcwy(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcwy zza(zzjss zzjssVar) {
        return new zzcwy(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzcwq builder = (zzcwq) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
