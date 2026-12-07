package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import kotlin.Unit;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdyb extends MediaController.Callback {
    final /* synthetic */ ProducerScope zza;

    public zzdyb(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zza, Unit.INSTANCE))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
