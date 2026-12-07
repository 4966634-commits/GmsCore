package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzejc implements zzekq {
    final /* synthetic */ zzejm zza;
    final /* synthetic */ ProducerScope zzb;

    public zzejc(zzejm zzejmVar, ProducerScope producerScope) {
        this.zza = zzejmVar;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekq
    public final void zza(List controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : controllers) {
            zzejm zzejmVar = this.zza;
            if (zzejmVar.zzg((zzekp) obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        this.zza.zzf((List) pair.component2(), list);
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zzb, list);
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking) && !ChannelResult.m6386isClosedimpl(objTrySendBlocking)) {
            throw new IllegalStateException("trySendBlocking is guaranteed to work on a conflated channel, unless it is closed");
        }
    }
}
