package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* loaded from: classes3.dex */
final class zzebi extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzebk zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzebi(zzebk zzebkVar, Continuation continuation) {
        super(3, continuation);
        this.zzb = zzebkVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzebi zzebiVar = new zzebi(this.zzb, (Continuation) obj3);
        zzebiVar.zza = (Throwable) obj2;
        return zzebiVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Throwable th = (Throwable) this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(th).length() + 15);
        sb.append("#onCompletion(");
        sb.append(th);
        sb.append(")");
        this.zzb.zzh(sb.toString());
        return Unit.INSTANCE;
    }
}
