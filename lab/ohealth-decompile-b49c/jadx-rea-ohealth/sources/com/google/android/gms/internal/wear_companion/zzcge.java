package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcge implements zzjsm {
    private final zzjss zza;

    private zzcge(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcge zza(zzjss zzjssVar) {
        return new zzcge(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.calling.service.zzc builder = (com.google.android.libraries.wear.companion.calling.service.zzc) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
