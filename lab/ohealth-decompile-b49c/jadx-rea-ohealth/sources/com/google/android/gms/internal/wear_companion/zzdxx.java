package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdxx implements zzekq {
    final /* synthetic */ ProducerScope zza;
    final /* synthetic */ zzekr zzb;

    public zzdxx(ProducerScope producerScope, zzekr zzekrVar) {
        this.zza = producerScope;
        this.zzb = zzekrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzekq
    public final void zza(List controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        zzekr zzekrVar = this.zzb;
        if (!zzdue.zza.zza(ChannelsKt.trySendBlocking(this.zza, zzekrVar.zza()))) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
