package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhya implements zzjsm {
    private final zzjss zza;

    private zzhya(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhya zza(zzjss zzjssVar) {
        return new zzhya(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzhxv builder = (zzhxv) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
