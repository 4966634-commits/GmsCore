package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes3.dex */
public final class zzfwl implements zzjsm {
    public static zzfwl zza() {
        return zzfwk.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        zzjsr.zzb(channelChannel$default);
        return channelChannel$default;
    }
}
