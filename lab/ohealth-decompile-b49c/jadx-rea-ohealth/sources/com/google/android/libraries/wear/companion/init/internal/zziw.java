package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzdsj;
import com.google.android.gms.internal.wear_companion.zzdsk;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zziw {
    private final zzdsk zza;

    public zziw(zzdsk sdkConfigurationRestricted) {
        Intrinsics.checkNotNullParameter(sdkConfigurationRestricted, "sdkConfigurationRestricted");
        this.zza = sdkConfigurationRestricted;
    }

    public final ISdkConfiguration zza() {
        return this.zza;
    }

    public final zzdsk zzb() {
        return this.zza;
    }

    public final zzdsj zzc() {
        return this.zza.zza();
    }

    public final ContactSyncConfiguration zzd() {
        return this.zza.getContactSyncConfiguration();
    }

    public final StyleConfiguration zze() {
        return this.zza.getStyleConfiguration();
    }

    public final CallBridgingConfiguration zzf() {
        return this.zza.getCallBridgingConfiguration();
    }

    public final CdmConfiguration zzg() {
        return this.zza.getCdmConfiguration();
    }

    public final MemoryOptimizationConfiguration zzh() {
        return this.zza.getMemoryOptimizationConfiguration();
    }

    public final ConnectConfiguration zzi() {
        return this.zza.getConnectConfiguration();
    }
}
