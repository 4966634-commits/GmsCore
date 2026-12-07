package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbsu {
    public static final zzbsu zza = new zzbsu();
    private static zzbul zzb;
    private static zzbsz zzc;

    private zzbsu() {
    }

    public final void zza(zzbul assistantActivationApi, zzbsz playStoreDiscoveryApi) {
        Intrinsics.checkNotNullParameter(assistantActivationApi, "assistantActivationApi");
        Intrinsics.checkNotNullParameter(playStoreDiscoveryApi, "playStoreDiscoveryApi");
        zzb = assistantActivationApi;
        zzc = playStoreDiscoveryApi;
    }
}
