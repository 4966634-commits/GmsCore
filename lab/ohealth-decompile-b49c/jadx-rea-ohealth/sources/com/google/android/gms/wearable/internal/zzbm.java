package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
final class zzbm implements ChannelApi.OpenChannelResult {
    private final Status zza;
    private final Channel zzb;

    public zzbm(Status status, Channel channel) {
        this.zza = (Status) ise.l(status);
        this.zzb = channel;
    }

    @Override // com.google.android.gms.wearable.ChannelApi.OpenChannelResult
    public final Channel getChannel() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.ChannelApi.OpenChannelResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }
}
