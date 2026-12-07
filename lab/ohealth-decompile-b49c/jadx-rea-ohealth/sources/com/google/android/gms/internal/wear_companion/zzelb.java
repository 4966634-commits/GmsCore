package com.google.android.gms.internal.wear_companion;

import android.media.Rating;
import android.media.session.MediaController;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzelb {
    private final MediaController.TransportControls zza;

    public zzelb(MediaController.TransportControls transportControls) {
        Intrinsics.checkNotNullParameter(transportControls, "transportControls");
        this.zza = transportControls;
    }

    public final void zza(long j) {
        this.zza.skipToQueueItem(j);
    }

    public final void zzb(long j) {
        this.zza.seekTo(j);
    }

    public final void zzc() {
        this.zza.rewind();
    }

    public final void zzd() {
        this.zza.fastForward();
    }

    public final void zze(Rating rating) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        this.zza.setRating(rating);
    }

    public final void zzf(String action, Bundle bundle) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.zza.sendCustomAction(action, bundle);
    }
}
