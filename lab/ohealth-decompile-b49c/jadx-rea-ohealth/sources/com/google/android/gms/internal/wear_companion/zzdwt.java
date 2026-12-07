package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaController;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdwt extends MediaController.Callback {
    final /* synthetic */ ProducerScope zza;

    public zzdwt(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zza, Unit.INSTANCE))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
