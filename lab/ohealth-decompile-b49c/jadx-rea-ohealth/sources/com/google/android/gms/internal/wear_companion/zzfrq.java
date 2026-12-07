package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfrq {
    private final zzcwp zza;
    private final zzbmi zzb;
    private final zzfld zzc;
    private final zzdrd zzd;
    private final zzhtl zze;
    private final zzdrl zzf;

    public zzfrq(zzhtl termsApiInternal, zzcwp consentManager, zzbmi mainCoroutineDispatcher, zzfld cloudSyncManager, zzdrl featureFlags, zzdrd featureStatesFactory) {
        Intrinsics.checkNotNullParameter(termsApiInternal, "termsApiInternal");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(featureStatesFactory, "featureStatesFactory");
        this.zze = termsApiInternal;
        this.zza = consentManager;
        this.zzb = mainCoroutineDispatcher;
        this.zzc = cloudSyncManager;
        this.zzf = featureFlags;
        this.zzd = featureStatesFactory;
    }
}
