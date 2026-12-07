package com.google.android.gms.internal.wear_companion;

import android.media.MediaRouter;
import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdxn extends MediaRouter.SimpleCallback {
    final /* synthetic */ ProducerScope zza;

    public zzdxn(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        String str = zzdxp.zzb;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onRouteVolumeChanged", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zza, Unit.INSTANCE))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
