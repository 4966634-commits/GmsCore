package com.google.android.gms.internal.wear_companion;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzgfj extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgfl zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgfj(zzgfl zzgflVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgflVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgfj zzgfjVar = new zzgfj(this.zzc, continuation);
        zzgfjVar.zzd = obj;
        return zzgfjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgfj) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
    
        if (r8.collect(r3, r7) != r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        FlowCollector flowCollector2;
        Map map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector3 = (FlowCollector) this.zzd;
            zzgfl zzgflVar = this.zzc;
            this.zzd = flowCollector3;
            this.zzb = 1;
            Object objZzf = zzgflVar.zzf(this);
            if (objZzf != coroutine_suspended) {
                flowCollector = flowCollector3;
                obj = objZzf;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            flowCollector = (FlowCollector) this.zzd;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            map = (Map) this.zza;
            flowCollector2 = (FlowCollector) this.zzd;
            ResultKt.throwOnFailure(obj);
            SharedFlow sharedFlow = this.zzc.zzd;
            zzgfi zzgfiVar = new zzgfi(map, flowCollector2);
            this.zzd = null;
            this.zza = null;
            this.zzb = 3;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : (Iterable) obj) {
            linkedHashMap.put(((zzgag) obj2).zza(), obj2);
        }
        List list = CollectionsKt.toList(linkedHashMap.values());
        this.zzd = flowCollector;
        this.zza = linkedHashMap;
        this.zzb = 2;
        if (flowCollector.emit(list, this) != coroutine_suspended) {
            flowCollector2 = flowCollector;
            map = linkedHashMap;
            SharedFlow sharedFlow2 = this.zzc.zzd;
            zzgfi zzgfiVar2 = new zzgfi(map, flowCollector2);
            this.zzd = null;
            this.zza = null;
            this.zzb = 3;
        }
        return coroutine_suspended;
    }
}
