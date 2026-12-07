package com.google.android.gms.internal.wear_companion;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzehi extends MediaRouter2$ControllerCallback {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzehm zzb;

    public zzehi(ProducerScope producerScope, zzehm zzehmVar) {
        this.zza = producerScope;
        this.zzb = zzehmVar;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zza, this.zzb.zze(controller));
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
