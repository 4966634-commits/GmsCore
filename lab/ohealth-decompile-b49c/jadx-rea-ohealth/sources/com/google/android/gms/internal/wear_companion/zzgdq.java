package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzgdq extends zzbhy {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ ProducerScope zzb;
    final /* synthetic */ zzbib zzc;
    final /* synthetic */ String zzd;

    public zzgdq(Ref.ObjectRef objectRef, ProducerScope producerScope, boolean z, zzbib zzbibVar, String str) {
        this.zza = objectRef;
        this.zzb = producerScope;
        this.zzc = zzbibVar;
        this.zzd = str;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, kotlinx.coroutines.Job] */
    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        Ref.ObjectRef objectRef = this.zza;
        Job job = (Job) objectRef.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ProducerScope producerScope = this.zzb;
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new zzgdp(true, producerScope, this.zzc, this.zzd, reachableNodesForCapability, null), 3, null);
    }
}
