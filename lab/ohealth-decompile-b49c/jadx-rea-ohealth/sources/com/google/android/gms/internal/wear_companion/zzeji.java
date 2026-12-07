package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import kotlin.Unit;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzeji extends MediaController.Callback {
    final /* synthetic */ ProducerScope zza;

    public zzeji(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zza, Unit.INSTANCE);
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
            throw new IllegalStateException("trySendBlocking is guaranteed to work on a conflated channel, unless it is closed");
        }
    }
}
