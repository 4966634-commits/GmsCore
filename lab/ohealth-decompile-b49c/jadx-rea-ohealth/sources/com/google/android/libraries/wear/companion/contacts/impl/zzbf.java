package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zziy;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzbf extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzbj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbj zzbjVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzbf(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzbf) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZza = ((Result) obj).getZza();
        } else {
            zzbib zzbibVar = this.zzb.zzh;
            String strZza = zziy.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            objZza = zzbibVar.zza(strZza, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m4794boximpl(objZza);
    }
}
