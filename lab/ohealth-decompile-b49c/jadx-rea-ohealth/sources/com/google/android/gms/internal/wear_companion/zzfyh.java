package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfyh implements zzdsr {
    public static final zzfyg zza = new zzfyg(null);
    private final zzbkz zzb;
    private final zzfyd zzc;

    public zzfyh(zzbkz messageClientReceiver, zzfyd remoteIntentMessageListener) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(remoteIntentMessageListener, "remoteIntentMessageListener");
        this.zzb = messageClientReceiver;
        this.zzc = remoteIntentMessageListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        this.zzb.zza("/remote_intent", this.zzc);
    }
}
