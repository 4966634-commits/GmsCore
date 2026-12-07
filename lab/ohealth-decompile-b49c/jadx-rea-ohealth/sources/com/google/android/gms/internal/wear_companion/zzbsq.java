package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.NodeClient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbsq implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzbsq(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzbsq zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzbsq(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    public static zzcow zzd(NodeClient nodeClient, ChannelClient channelClient, CoroutineDispatcher mainDispatcher, CoroutineDispatcher blockingDispatcher) {
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(channelClient, "channelClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        return new zzcpi("/accounts/sync", zzbqq.zzD, nodeClient, channelClient, mainDispatcher, blockingDispatcher);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcow zzb() {
        return zzd(((zzcrb) this.zza).zzb(), ((zzcqx) this.zzb).zzb(), zzbmt.zzc(), zzbmq.zzc());
    }
}
