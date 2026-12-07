package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzekb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Flow zzb;
    final /* synthetic */ Function2 zzc;
    final /* synthetic */ Function2 zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzekb(Flow flow, Function2 function2, Function2 function22, Continuation continuation) {
        super(2, continuation);
        this.zzb = flow;
        this.zzc = function2;
        this.zzd = function22;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzekb zzekbVar = new zzekb(this.zzb, this.zzc, this.zzd, continuation);
        zzekbVar.zze = obj;
        return zzekbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzekb) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r9 == r0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Ref.ObjectRef objectRef = this.zza;
        try {
        } catch (Throwable th) {
            NonCancellable nonCancellable = NonCancellable.INSTANCE;
            zzeka zzekaVar = new zzeka(objectRef, this.zzc, null);
            this.zze = th;
            this.zza = 3;
            if (BuildersKt.withContext(nonCancellable, zzekaVar, this) != coroutine_suspended) {
                throw th;
            }
        }
        if (objectRef == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.zze;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = MapsKt.emptyMap();
            Flow flow = this.zzb;
            zzejz zzejzVar = new zzejz(objectRef2, this.zzc, flowCollector, this.zzd);
            this.zze = objectRef2;
            this.zza = 1;
            objectRef = objectRef2;
            if (flow.collect(zzejzVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (objectRef != 1) {
            if (objectRef == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Throwable th2 = (Throwable) this.zze;
            ResultKt.throwOnFailure(obj);
            throw th2;
        }
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.zze;
        ResultKt.throwOnFailure(obj);
        objectRef = objectRef3;
        NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
        zzeka zzekaVar2 = new zzeka(objectRef, this.zzc, null);
        this.zze = null;
        this.zza = 2;
        this = BuildersKt.withContext(nonCancellable2, zzekaVar2, this);
    }
}
