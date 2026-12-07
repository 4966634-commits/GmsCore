package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbuu implements zzjsm {
    private final zzjss zza;

    private zzbuu(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbuu zza(zzjss zzjssVar) {
        return new zzbuu(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzbji dataClientWriter = (zzbji) this.zza.zzb();
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        return new zzbup(dataClientWriter, zzdc.SETTINGS);
    }
}
