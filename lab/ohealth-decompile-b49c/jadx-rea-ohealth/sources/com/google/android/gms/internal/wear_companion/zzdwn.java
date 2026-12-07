package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdwn extends MediaController.Callback {
    final /* synthetic */ zzekp zza;
    final /* synthetic */ ProducerScope zzb;

    public zzdwn(zzekp zzekpVar, ProducerScope producerScope) {
        this.zza = zzekpVar;
        this.zzb = producerScope;
    }

    private final void zza(zzeas zzeasVar) {
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zzb, zzeasVar))) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        zza(new zzeam(zzdwv.zza.zza(this.zza)));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        zza(new zzeap(zzdwv.zza.zza(this.zza)));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        zza(new zzeaq(zzdwv.zza.zza(this.zza)));
    }
}
