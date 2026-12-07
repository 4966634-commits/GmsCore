package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzedr {
    private final zzbhg zza;

    public zzedr(zzbhg clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = clock;
    }

    public final zzedt zza(zzzm subscription, MediaBridgingConfiguration mediaBridgingConfiguration) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(mediaBridgingConfiguration, "mediaBridgingConfiguration");
        return subscription.zzd().zza() ? new zzebu(subscription, this.zza, mediaBridgingConfiguration) : new zzeds(subscription, this.zza);
    }
}
