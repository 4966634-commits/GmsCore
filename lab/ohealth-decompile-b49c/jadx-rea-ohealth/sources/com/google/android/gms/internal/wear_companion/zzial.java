package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzial extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziaq zzb;
    final /* synthetic */ DataItem zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzial(zziaq zziaqVar, DataItem dataItem, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziaqVar;
        this.zzc = dataItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzial(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzial) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zziaq zziaqVar = this.zzb;
        zzbjb zzbjbVarZza = zziaqVar.zzb.zza(this.zzc);
        this.zza = 1;
        Object objZzP = zziaqVar.zzP(zzbjbVarZza, this);
        return objZzP == coroutine_suspended ? coroutine_suspended : objZzP;
    }
}
