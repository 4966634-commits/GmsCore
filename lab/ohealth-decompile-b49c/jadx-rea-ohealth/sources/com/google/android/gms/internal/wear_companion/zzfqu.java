package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzfqu extends zzbhy {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzfrd zzb;

    public zzfqu(ProducerScope producerScope, zzfrd zzfrdVar) {
        this.zza = producerScope;
        this.zzb = zzfrdVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        ChannelsKt.trySendBlocking(this.zza, Boolean.valueOf(reachableNodesForCapability.contains(this.zzb.zzp)));
    }
}
