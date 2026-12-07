package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzfzt extends SuspendLambda implements Function3 {
    final /* synthetic */ Ref.BooleanRef zza;
    final /* synthetic */ Ref.ObjectRef zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzt(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Continuation continuation) {
        super(3, continuation);
        this.zza = booleanRef;
        this.zzb = objectRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return new zzfzt(this.zza, this.zzb, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!this.zza.element) {
            ((StreamDisposable) this.zzb.element).dispose();
        }
        return Unit.INSTANCE;
    }
}
