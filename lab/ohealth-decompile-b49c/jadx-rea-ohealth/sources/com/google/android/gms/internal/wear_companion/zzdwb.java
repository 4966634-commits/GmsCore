package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.EvictingQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzdwb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzekp zzb;
    final /* synthetic */ zzdwk zzc;
    final /* synthetic */ zzeku zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdwb(zzekp zzekpVar, zzdwk zzdwkVar, zzeku zzekuVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzekpVar;
        this.zzc = zzdwkVar;
        this.zzd = zzekuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdwb zzdwbVar = new zzdwb(this.zzb, this.zzc, this.zzd, continuation);
        zzdwbVar.zze = obj;
        return zzdwbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdwb) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00de, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r4, r14, r13) == r3) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.zze;
            zzeak zzeakVar = new zzeak(zzdwv.zza.zza(this.zzb));
            this.zze = flowCollector;
            this.zza = 1;
            if (flowCollector.emit(zzeakVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        flowCollector = (FlowCollector) this.zze;
        ResultKt.throwOnFailure(obj);
        zzekp zzekpVar = this.zzb;
        Intrinsics.checkNotNullParameter(zzekpVar, "<this>");
        Flow flowConflate = FlowKt.conflate(FlowKt.callbackFlow(new zzdwo(zzekpVar, null)));
        final zzdwk zzdwkVar = this.zzc;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final EvictingQueue evictingQueueCreate = EvictingQueue.create(200);
        Intrinsics.checkNotNullExpressionValue(evictingQueueCreate, "create(...)");
        Intrinsics.checkNotNullParameter(zzekpVar, "<this>");
        zzdwg zzdwgVar = new zzdwg(FlowKt.debounceDuration(FlowKt.conflate(FlowKt.callbackFlow(new zzdwr(zzekpVar, null))), new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdvt
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                return zzdwk.zzp(booleanRef, zzdwkVar, evictingQueueCreate, (Unit) obj2);
            }
        }), zzekpVar);
        zzdwa zzdwaVar = new zzdwa(zzdwkVar.zzk.zza(), zzekpVar);
        zzeku zzekuVar = this.zzd;
        Intrinsics.checkNotNullParameter(zzekpVar, "<this>");
        Flow flowConflate2 = FlowKt.conflate(FlowKt.callbackFlow(new zzdwu(zzekpVar, null)));
        zzdxp zzdxpVar = zzdxp.zza;
        Intrinsics.checkNotNullParameter(zzekuVar, "<this>");
        Flow flowMerge = FlowKt.merge(flowConflate, zzdwgVar, zzdwaVar, new zzdvr(FlowKt.m6397debounceHG0u8IE(FlowKt.merge(flowConflate2, FlowKt.conflate(FlowKt.callbackFlow(new zzdxo(zzekuVar, null)))), zzdwk.zzx), zzekpVar));
        this.zze = null;
        this.zza = 2;
    }
}
