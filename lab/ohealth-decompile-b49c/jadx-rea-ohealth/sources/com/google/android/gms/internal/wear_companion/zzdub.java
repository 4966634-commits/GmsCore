package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdub extends zzbhy {
    final /* synthetic */ ProducerScope zza;

    public zzdub(ProducerScope producerScope) {
        this.zza = producerScope;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        if (!zzdue.zza.zza(this.zza.mo6364trySendJP2dKIU(reachableNodesForCapability))) {
            throw new IllegalStateException("Conflated channels are guaranteed to have capacity.");
        }
    }
}
