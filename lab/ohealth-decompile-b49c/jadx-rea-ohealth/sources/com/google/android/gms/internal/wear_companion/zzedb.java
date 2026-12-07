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
public final class zzedb extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    private /* synthetic */ Object zzc;

    public zzedb(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzedb zzedbVar = new zzedb((Continuation) obj3);
        zzedbVar.zzc = (FlowCollector) obj;
        zzedbVar.zzb = obj2;
        return zzedbVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow zzecqVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzc;
            zzebz zzebzVar = (zzebz) this.zzb;
            if (zzebzVar.zzc().isEmpty()) {
                zzecqVar = FlowKt.flowOf(zzebzVar);
            } else {
                List listZzc = zzebzVar.zzc();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzc, 10));
                Iterator it = listZzc.iterator();
                while (it.hasNext()) {
                    arrayList.add(FlowKt.onStart(((zzegc) it.next()).zzd(), new zzeci(null)));
                }
                zzecqVar = new zzecq(FlowKt.merge(arrayList), zzebzVar);
            }
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, zzecqVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
