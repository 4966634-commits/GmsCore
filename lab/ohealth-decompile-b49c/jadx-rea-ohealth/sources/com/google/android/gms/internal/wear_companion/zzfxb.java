package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.remoteevent.DeepLinkRemoteEventRequest;
import com.google.android.libraries.wear.companion.remoteevent.NotificationRemoteEventRequest;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfxb implements RemoteEventApi {
    private final zzfxg zza;
    private final ValueStream zzb;
    private final ValueStream zzc;

    public zzfxb(zzfxg remoteEventMessageListener) {
        Intrinsics.checkNotNullParameter(remoteEventMessageListener, "remoteEventMessageListener");
        this.zza = remoteEventMessageListener;
        this.zzb = remoteEventMessageListener.zza().zzc();
        this.zzc = remoteEventMessageListener.zzb().zzc();
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventApi
    public final ValueStream<DeepLinkRemoteEventRequest> getDeepLink() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventApi
    public final ValueStream<NotificationRemoteEventRequest> getNotification() {
        return this.zzc;
    }
}
