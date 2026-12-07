package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzejl extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzejm zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzejl(Continuation continuation, zzejm zzejmVar) {
        super(3, continuation);
        this.zzc = zzejmVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzejl zzejlVar = new zzejl((Continuation) obj3, this.zzc);
        zzejlVar.zzd = (FlowCollector) obj;
        zzejlVar.zzb = obj2;
        return zzejlVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow zzejgVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzd;
            List list = (List) this.zzb;
            if (list.isEmpty()) {
                zzejgVar = FlowKt.flowOf(CollectionsKt.emptyList());
            } else {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(FlowKt.conflate(FlowKt.onStart(FlowKt.callbackFlow(new zzejj((zzekp) it.next(), null)), new zzejk(null))));
                }
                zzejgVar = new zzejg(FlowKt.merge(arrayList), list, this.zzc);
            }
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, zzejgVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
