package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhxr implements zzjsm {
    private final zzjss zza;

    private zzhxr(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhxr zza(zzjss zzjssVar) {
        return new zzhxr(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.watch.impl.zze builder = (com.google.android.libraries.wear.companion.watch.impl.zze) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
