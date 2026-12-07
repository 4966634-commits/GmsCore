package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.NodeClient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zziiz implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zziiz(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zziiz zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zziiz(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcow zzb() {
        NodeClient nodeClient = ((zzcrb) this.zza).zzb();
        ChannelClient channelClient = ((zzcqx) this.zzb).zzb();
        CoroutineDispatcher mainDispatcher = zzbmt.zzc();
        CoroutineDispatcher blockingDispatcher = zzbmq.zzc();
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(channelClient, "channelClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        return new zzcpi("/wf_editing_session/channel", zzidf.zzu, nodeClient, channelClient, mainDispatcher, blockingDispatcher);
    }
}
