package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeln implements zzdsr {
    private final zzbkz zza;
    private final ISdkConfiguration zzb;
    private final zzell zzc;

    public zzeln(zzbkz messageClientReceiver, ISdkConfiguration sdkConfiguration, zzell mediaRoutingMessageRedirector) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(mediaRoutingMessageRedirector, "mediaRoutingMessageRedirector");
        this.zza = messageClientReceiver;
        this.zzb = sdkConfiguration;
        this.zzc = mediaRoutingMessageRedirector;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        if (this.zzb.getMediaRoutingConfiguration().isRemoteMediaRoutingEnabled()) {
            this.zza.zza("media_routing", this.zzc);
        }
    }
}
