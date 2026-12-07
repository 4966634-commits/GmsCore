package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbsv implements zzdrk {
    public static final zzbsv zza = new zzbsv();
    private static zzhle zzb;
    private static zzflu zzc;
    private static zzcyr zzd;
    private static zzdrl zze;
    private static zzfrq zzf;

    private zzbsv() {
    }

    public final void zza(zzdrl featureFlags, zzhle termsOfServiceSetupStepRestricted, zzfrq privacyApiRestricted, zzflu loggingConsentApiRestricted, zzcyr dataSyncCompletionManager) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(termsOfServiceSetupStepRestricted, "termsOfServiceSetupStepRestricted");
        Intrinsics.checkNotNullParameter(privacyApiRestricted, "privacyApiRestricted");
        Intrinsics.checkNotNullParameter(loggingConsentApiRestricted, "loggingConsentApiRestricted");
        Intrinsics.checkNotNullParameter(dataSyncCompletionManager, "dataSyncCompletionManager");
        zze = featureFlags;
        zzf = privacyApiRestricted;
        zzb = termsOfServiceSetupStepRestricted;
        zzc = loggingConsentApiRestricted;
        zzd = dataSyncCompletionManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrk
    public final zzdrl zzb() {
        throw null;
    }
}
