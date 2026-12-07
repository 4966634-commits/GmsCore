package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzeuj extends zzbir {
    final /* synthetic */ ConcurrentHashMap zza;
    final /* synthetic */ ProducerScope zzb;

    public zzeuj(ConcurrentHashMap concurrentHashMap, ProducerScope producerScope) {
        this.zza = concurrentHashMap;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        String host;
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        DataItem dataItem = dataEvent.getDataItem();
        if (dataItem == null || (host = dataEvent.getDataItem().getUri().getHost()) == null) {
            return;
        }
        com.google.android.clockwork.api.common.settings.zzu zzuVarZza = com.google.android.clockwork.api.common.settings.zzu.zza(dataItem.getData());
        ConcurrentHashMap concurrentHashMap = this.zza;
        concurrentHashMap.put(host, Boolean.valueOf(zzuVarZza.zzb()));
        ChannelsKt.trySendBlocking(this.zzb, MapsKt.toMap(concurrentHashMap));
    }
}
