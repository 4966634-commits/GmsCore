package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class zzbo implements ChannelApi {
    @Override // com.google.android.gms.wearable.ChannelApi
    public final hbe<Status> addListener(c cVar, ChannelApi.ChannelListener channelListener) {
        ise.m(cVar, "client is null");
        ise.m(channelListener, "listener is null");
        return zzg.zza(cVar, new zzbl(new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.CHANNEL_EVENT")}), channelListener);
    }

    @Override // com.google.android.gms.wearable.ChannelApi
    public final hbe<ChannelApi.OpenChannelResult> openChannel(c cVar, String str, String str2) {
        ise.m(cVar, "client is null");
        ise.m(str, "nodeId is null");
        ise.m(str2, "path is null");
        return cVar.a(new zzbk(this, cVar, str, str2));
    }

    @Override // com.google.android.gms.wearable.ChannelApi
    public final hbe<Status> removeListener(c cVar, ChannelApi.ChannelListener channelListener) {
        ise.m(cVar, "client is null");
        ise.m(channelListener, "listener is null");
        return cVar.a(new zzbn(cVar, channelListener, null));
    }
}
