package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes3.dex */
public final class zzdmg {
    private final Channel zza;
    private final Channel zzb;

    public zzdmg() {
        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.zza = channelChannel$default;
        this.zzb = channelChannel$default;
    }

    public final Channel zza() {
        return this.zzb;
    }
}
