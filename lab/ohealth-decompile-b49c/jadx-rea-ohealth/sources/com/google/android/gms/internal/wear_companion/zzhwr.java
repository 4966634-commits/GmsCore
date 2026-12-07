package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhwr implements zzjsm {
    private final zzjss zza;

    private zzhwr(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhwr zza(zzjss zzjssVar) {
        return new zzhwr(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzhwm builder = (zzhwm) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
