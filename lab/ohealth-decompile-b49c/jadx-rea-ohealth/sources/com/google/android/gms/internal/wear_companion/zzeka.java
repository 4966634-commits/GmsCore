package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzeka extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ Ref.ObjectRef zzc;
    final /* synthetic */ Function2 zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeka(Ref.ObjectRef objectRef, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzc = objectRef;
        this.zzd = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzeka(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeka) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            it = (Iterator) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            it = ((Map) this.zzc.element).values().iterator();
        }
        while (it.hasNext()) {
            Object next = it.next();
            Function2 function2 = this.zzd;
            this.zza = it;
            this.zzb = 1;
            if (function2.invoke(next, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
