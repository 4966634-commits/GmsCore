package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcbj implements zzjsm {
    private final zzjss zza;

    private zzcbj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcbj zza(zzjss zzjssVar) {
        return new zzcbj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.bugreport.zzc builder = (com.google.android.libraries.wear.companion.bugreport.zzc) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
