package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfmh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfmi zzb;
    final /* synthetic */ Ref.ObjectRef zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfmh(zzfmi zzfmiVar, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfmiVar;
        this.zzc = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfmh(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfmh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream singleValueStreamZzb = this.zzb.zza().zzb();
            this.zza = 1;
            obj = singleValueStreamZzb.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ((zzbpe) this.zzc.element).zzb(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
        this.zzb.zzc.set(false);
        return Unit.INSTANCE;
    }
}
