package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ChannelClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcpg extends ChannelClient.ChannelCallback {
    final /* synthetic */ zzcpi zza;

    public zzcpg(zzcpi zzcpiVar) {
        this.zza = zzcpiVar;
    }

    @Override // com.google.android.gms.wearable.ChannelClient.ChannelCallback
    public final void onChannelClosed(ChannelClient.Channel channel, int i, int i2) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.zza.zzp(channel, "onChannelClosed", i, i2);
    }

    @Override // com.google.android.gms.wearable.ChannelClient.ChannelCallback
    public final void onChannelOpened(ChannelClient.Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.google.android.gms.wearable.ChannelClient.ChannelCallback
    public final void onInputClosed(ChannelClient.Channel channel, int i, int i2) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.zza.zzp(channel, "onInputClosed", i, i2);
    }

    @Override // com.google.android.gms.wearable.ChannelClient.ChannelCallback
    public final void onOutputClosed(ChannelClient.Channel channel, int i, int i2) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.zza.zzp(channel, "onOutputClosed", i, i2);
    }
}
