package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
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
public final class zzdye extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    private /* synthetic */ Object zzc;

    public zzdye(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzdye zzdyeVar = new zzdye((Continuation) obj3);
        zzdyeVar.zzc = (FlowCollector) obj;
        zzdyeVar.zzb = obj2;
        return zzdyeVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow zzdxvVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzc;
            List list = (List) this.zzb;
            if (list.isEmpty()) {
                zzdxvVar = FlowKt.flowOf(CollectionsKt.emptyList());
            } else {
                List<zzekp> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (zzekp zzekpVar : list2) {
                    zzdyg zzdygVar = zzdyg.zza;
                    arrayList.add(FlowKt.conflate(FlowKt.onStart(FlowKt.callbackFlow(new zzdyc(zzekpVar, null)), new zzdyd(null))));
                }
                zzdxvVar = new zzdxv(FlowKt.merge(arrayList), list);
            }
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, zzdxvVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
