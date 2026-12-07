package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtl {
    private final ConsentClient zza;
    private final PackageManager zzb;
    private final WatchApi zzc;
    private final zzdrl zzd;

    public zzhtl(ConsentClient consentClient, PackageManager packageManager, zzdrl featureFlags, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(consentClient, "consentClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zza = consentClient;
        this.zzb = packageManager;
        this.zzd = featureFlags;
        this.zzc = watchApi;
    }
}
