package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes3.dex */
final class zzgfk extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgfl zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgfk(zzgfl zzgflVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgflVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgfk zzgfkVar = new zzgfk(this.zzc, continuation);
        zzgfkVar.zzd = obj;
        return zzgfkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgfk) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r7.collect(r1, r6) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        FlowCollector flowCollector2;
        FlowCollector flowCollector3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.zzd;
            zzgfl zzgflVar = this.zzc;
            this.zzd = flowCollector;
            this.zza = flowCollector;
            this.zzb = 1;
            obj = zzgflVar.zzf(this);
            if (obj != coroutine_suspended) {
                flowCollector2 = flowCollector;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            flowCollector = (FlowCollector) this.zza;
            flowCollector2 = (FlowCollector) this.zzd;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            flowCollector3 = (FlowCollector) this.zzd;
            ResultKt.throwOnFailure(obj);
            SharedFlow sharedFlow = this.zzc.zzd;
            this.zzd = null;
            this.zzb = 3;
        }
        zzgep zzgepVar = new zzgep((List) obj);
        this.zzd = flowCollector2;
        this.zza = null;
        this.zzb = 2;
        if (flowCollector.emit(zzgepVar, this) != coroutine_suspended) {
            flowCollector3 = flowCollector2;
            SharedFlow sharedFlow2 = this.zzc.zzd;
            this.zzd = null;
            this.zzb = 3;
        }
        return coroutine_suspended;
    }
}
