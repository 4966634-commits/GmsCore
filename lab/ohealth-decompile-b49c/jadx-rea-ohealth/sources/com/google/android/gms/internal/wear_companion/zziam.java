package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziam extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziaq zzb;
    final /* synthetic */ DataItem zzc;
    final /* synthetic */ Function1 zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziam(zziaq zziaqVar, DataItem dataItem, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziaqVar;
        this.zzc = dataItem;
        this.zzd = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziam(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziam) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zziaq zziaqVar = this.zzb;
            CoroutineDispatcher coroutineDispatcher = zziaqVar.zzf;
            zzial zzialVar = new zzial(zziaqVar, this.zzc, null);
            this.zza = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, zzialVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzhys zzhysVar = (zzhys) obj;
        if (zzhysVar != null) {
            this.zzd.invoke(zzhysVar);
        }
        return Unit.INSTANCE;
    }
}
