package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.Player;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzefj extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;

    public zzefj(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzefj zzefjVar = new zzefj(continuation);
        zzefjVar.zza = obj;
        return zzefjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzefj) create((Player.Events) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Player.Events events = (Player.Events) this.zza;
        boolean z = true;
        if (!events.contains(14) && !events.contains(11)) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }
}
