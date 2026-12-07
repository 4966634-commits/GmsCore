package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdno {
    public static final zzdno zza = new zzdno();

    private zzdno() {
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs zza(int i, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurations) {
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        if (i == 0) {
            Configuration configurationZzb = carrierConfigurations.zzb();
            if ((configurationZzb != null ? Integer.valueOf(configurationZzb.getPollingOverride()) : null) != null) {
                Configuration configurationZzb2 = carrierConfigurations.zzb();
                Integer numValueOf = configurationZzb2 != null ? Integer.valueOf(configurationZzb2.getPollingOverride()) : null;
                Intrinsics.checkNotNull(numValueOf);
                i = numValueOf.intValue();
            } else {
                i = 0;
            }
        }
        if (i > 0) {
            return new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs(TimeUnit.MINUTES.toSeconds(i), null);
        }
        return null;
    }
}
