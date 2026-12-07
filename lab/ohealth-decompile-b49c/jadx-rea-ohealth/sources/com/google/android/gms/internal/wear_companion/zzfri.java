package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfri implements zzjsm {
    public static PhoneSwitchingConfiguration zza(ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        PhoneSwitchingConfiguration phoneSwitchingConfiguration = sdkConfiguration.getPhoneSwitchingConfiguration();
        zzjsr.zzb(phoneSwitchingConfiguration);
        return phoneSwitchingConfiguration;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
