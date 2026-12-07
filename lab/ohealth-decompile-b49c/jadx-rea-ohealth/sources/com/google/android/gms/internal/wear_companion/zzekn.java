package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzekn implements zzjsm {
    private final zzjss zza;

    private zzekn(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzekn zzc(zzjss zzjssVar) {
        return new zzekn(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Long zzb() {
        ISdkConfiguration sdkConfiguration = (ISdkConfiguration) this.zza.zzb();
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        return Long.valueOf(sdkConfiguration.getMediaBridgingConfiguration().getMaxCustomActionsToBridge());
    }
}
