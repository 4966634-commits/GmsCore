package com.google.android.gms.internal.wear_companion;

import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzehk extends MediaRouter2$TransferCallback {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzehm zzb;

    public zzehk(ProducerScope producerScope, zzehm zzehmVar) {
        this.zza = producerScope;
        this.zzb = zzehmVar;
    }

    public final void onTransfer(MediaRouter2.RoutingController oldController, MediaRouter2.RoutingController newController) {
        Intrinsics.checkNotNullParameter(oldController, "oldController");
        Intrinsics.checkNotNullParameter(newController, "newController");
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zza, this.zzb.zze(newController));
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
