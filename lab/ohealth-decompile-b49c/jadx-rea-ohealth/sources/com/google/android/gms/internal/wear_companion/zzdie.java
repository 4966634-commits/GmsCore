package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdie implements zzjsm {
    private final zzjss zza;

    private zzdie(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdie zzc(zzjss zzjssVar) {
        return new zzdie(zzjssVar);
    }

    public static EsimConfiguration zzd(ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        EsimConfiguration esimConfiguration = sdkConfiguration.getEsimConfiguration();
        zzjsr.zzb(esimConfiguration);
        return esimConfiguration;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final EsimConfiguration zzb() {
        return zzd((ISdkConfiguration) this.zza.zzb());
    }
}
