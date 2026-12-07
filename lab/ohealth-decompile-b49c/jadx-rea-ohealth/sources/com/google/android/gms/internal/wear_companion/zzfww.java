package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfww implements zzdsr {
    private final zzbkz zza;
    private final zzfwu zzb;

    public zzfww(zzbkz messageClientReceiver, zzfwu remoteActionMessageListener) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(remoteActionMessageListener, "remoteActionMessageListener");
        this.zza = messageClientReceiver;
        this.zzb = remoteActionMessageListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        this.zza.zza("/le_remote_actions", this.zzb);
    }
}
