package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbzt implements zzjsm {
    private final zzjss zza;

    private zzbzt(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbzt zza(zzjss zzjssVar) {
        return new zzbzt(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.bondloss.receiver.zza builder = (com.google.android.libraries.wear.companion.bondloss.receiver.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
