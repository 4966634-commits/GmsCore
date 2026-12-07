package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzewb implements FlowCollector {
    final /* synthetic */ zzewe zza;
    final /* synthetic */ CoroutineScope zzb;

    public zzewb(zzewe zzeweVar, CoroutineScope coroutineScope) {
        this.zza = zzeweVar;
        this.zzb = coroutineScope;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            zzewe zzeweVar = this.zza;
            zzeweVar.zzc(BuildersKt__Builders_commonKt.launch$default(this.zzb, null, null, new zzewa(zzeweVar, null), 3, null));
        } else {
            Job jobZzb = this.zza.zzb();
            if (jobZzb != null) {
                Job.DefaultImpls.cancel$default(jobZzb, (CancellationException) null, 1, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }
}
