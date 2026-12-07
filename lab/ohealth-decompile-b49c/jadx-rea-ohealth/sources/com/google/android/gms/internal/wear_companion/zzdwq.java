package com.google.android.gms.internal.wear_companion;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import kotlin.Unit;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdwq extends MediaController.Callback {
    final /* synthetic */ ProducerScope zza;

    public zzdwq(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zza, Unit.INSTANCE))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
