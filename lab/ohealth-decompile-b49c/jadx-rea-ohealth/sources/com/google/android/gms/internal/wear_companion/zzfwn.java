package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes3.dex */
public final class zzfwn implements zzjsm {
    public static zzfwn zza() {
        return zzfwm.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        zzjsr.zzb(channelChannel$default);
        return channelChannel$default;
    }
}
