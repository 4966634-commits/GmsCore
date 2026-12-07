package com.google.android.gms.internal.wear_companion;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgez extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzgfa zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgez(zzgfa zzgfaVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgfaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgez zzgezVar = new zzgez(this.zzd, continuation);
        zzgezVar.zze = obj;
        return zzgezVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgez) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
    
        if (r8.collect(r1, r7) != r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078 A[LOOP:0: B:16:0x0072->B:18:0x0078, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, java.util.LinkedHashMap, java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        FlowCollector flowCollector;
        Ref.ObjectRef objectRef2;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector2 = (FlowCollector) this.zze;
            objectRef = new Ref.ObjectRef();
            Flow flowZzb = this.zzd.zzb();
            this.zze = flowCollector2;
            this.zza = objectRef;
            this.zzc = 1;
            Object objFirst = FlowKt.first(flowZzb, this);
            if (objFirst != coroutine_suspended) {
                flowCollector = flowCollector2;
                obj = objFirst;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            objectRef = (Ref.ObjectRef) this.zza;
            flowCollector = (FlowCollector) this.zze;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            list = (List) this.zzb;
            objectRef2 = (Ref.ObjectRef) this.zza;
            flowCollector = (FlowCollector) this.zze;
            ResultKt.throwOnFailure(obj);
            ?? linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list) {
                linkedHashMap.put(((zzgag) obj2).zza(), obj2);
            }
            objectRef2.element = linkedHashMap;
            Flow flowZzb2 = this.zzd.zzb();
            zzgey zzgeyVar = new zzgey(objectRef2, flowCollector);
            this.zze = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = 3;
        }
        List list2 = (List) obj;
        zzgep zzgepVar = new zzgep(list2);
        this.zze = flowCollector;
        this.zza = objectRef;
        this.zzb = list2;
        this.zzc = 2;
        if (flowCollector.emit(zzgepVar, this) != coroutine_suspended) {
            objectRef2 = objectRef;
            list = list2;
            ?? linkedHashMap2 = new LinkedHashMap();
            while (r1.hasNext()) {
            }
            objectRef2.element = linkedHashMap2;
            Flow flowZzb22 = this.zzd.zzb();
            zzgey zzgeyVar2 = new zzgey(objectRef2, flowCollector);
            this.zze = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = 3;
        }
        return coroutine_suspended;
    }
}
