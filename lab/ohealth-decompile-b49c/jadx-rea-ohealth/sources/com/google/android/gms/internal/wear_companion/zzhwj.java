package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhwj implements zzjsm {
    private final zzjss zza;

    private zzhwj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhwj zza(zzjss zzjssVar) {
        return new zzhwj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.timesync.impl.zze builder = (com.google.android.libraries.wear.companion.timesync.impl.zze) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
