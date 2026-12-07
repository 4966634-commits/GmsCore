package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeko implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzeko(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzeko zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzeko(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        ISdkConfiguration sdkConfiguration = (ISdkConfiguration) this.zza.zzb();
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        zzjss tokenBucketProvider = this.zzb;
        Intrinsics.checkNotNullParameter(tokenBucketProvider, "tokenBucketProvider");
        zzjss noOpTokenBucketProvider = this.zzc;
        Intrinsics.checkNotNullParameter(noOpTokenBucketProvider, "noOpTokenBucketProvider");
        if (sdkConfiguration.getMediaRateLimitConfiguration().isRateLimitingEnabled() || sdkConfiguration.getMediaBridgingConfiguration().getRateLimitConfiguration().isRateLimitingEnabled()) {
            zzeai zzeaiVarZzb = ((zzeaj) tokenBucketProvider).zzb();
            Intrinsics.checkNotNull(zzeaiVarZzb);
            return zzeaiVarZzb;
        }
        zzeaa zzeaaVar = new zzeaa();
        Intrinsics.checkNotNull(zzeaaVar);
        return zzeaaVar;
    }
}
