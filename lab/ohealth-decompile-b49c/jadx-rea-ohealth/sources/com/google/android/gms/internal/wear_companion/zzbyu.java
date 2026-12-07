package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzbyu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbyu(zzbyw zzbywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbyu(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbyu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzbyw zzbywVar = this.zzb;
        long j = zzbyw.zzk;
        zzbyt zzbytVar = new zzbyt(zzbywVar, null);
        this.zza = 1;
        Object objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzbytVar, this);
        return objM6363withTimeoutOrNullKLykuaI == coroutine_suspended ? coroutine_suspended : objM6363withTimeoutOrNullKLykuaI;
    }
}
