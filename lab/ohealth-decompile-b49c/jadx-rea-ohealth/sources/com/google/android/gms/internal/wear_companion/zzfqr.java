package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingAvailability;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzfqr extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;

    public zzfqr(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfqr zzfqrVar = new zzfqr(continuation);
        zzfqrVar.zza = obj;
        return zzfqrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfqr) create((PhoneSwitchingAvailability) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(((PhoneSwitchingAvailability) this.zza) == PhoneSwitchingAvailability.AVAILABLE);
    }
}
