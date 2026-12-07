package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbt implements zzjsm {
    private final zzjss zza;

    private zzdbt(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdbt zza(zzjss zzjssVar) {
        return new zzdbt(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.dumplogger.writer.zza builder = (com.google.android.libraries.wear.companion.dumplogger.writer.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
