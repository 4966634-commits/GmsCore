package com.google.android.gms.internal.wear_companion;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzemv extends MediaRouter2$RouteCallback {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzenb zzb;

    public zzemv(ProducerScope producerScope, zzenb zzenbVar) {
        this.zza = producerScope;
        this.zzb = zzenbVar;
    }

    public final void onRoutesUpdated(List routes) {
        Intrinsics.checkNotNullParameter(routes, "routes");
        if (!zzems.zza.zza(this.zza.mo6364trySendJP2dKIU(this.zzb.zzc()))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
