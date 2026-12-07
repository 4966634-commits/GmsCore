package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbsz implements zzbsw, zzbsx, zzbsy {
    private final zzbsw zza;
    private final zzbsy zzb;
    private final zzbsx zzc;

    public zzbsz(zzbsw playStoreDeeplink, zzbsy playStoreTopCharts, zzbsx playStoreSearch) {
        Intrinsics.checkNotNullParameter(playStoreDeeplink, "playStoreDeeplink");
        Intrinsics.checkNotNullParameter(playStoreTopCharts, "playStoreTopCharts");
        Intrinsics.checkNotNullParameter(playStoreSearch, "playStoreSearch");
        this.zza = playStoreDeeplink;
        this.zzb = playStoreTopCharts;
        this.zzc = playStoreSearch;
    }
}
