package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
final class zzdi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdi(zzdm zzdmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdi(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Flow<Result<List<Watch>, WatchApi.PairedWatchesError>> flow = this.zzb.zzc.getPairedWatches().toFlow();
            this.zza = 1;
            obj = FlowKt.firstOrNull(flow, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result result = (Result) obj;
        if (result == null) {
            return null;
        }
        Object zza = result.getZza();
        return (List) (true != (zza instanceof com.google.android.libraries.wear.common.result.zza) ? zza : null);
    }
}
