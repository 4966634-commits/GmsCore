package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzemf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzenb zzb;
    final /* synthetic */ zzemi zzc;
    final /* synthetic */ zzaal zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzemf(zzenb zzenbVar, zzemi zzemiVar, zzaal zzaalVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzenbVar;
        this.zzc = zzemiVar;
        this.zzd = zzaalVar;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzemf(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzemf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzenb zzenbVar = this.zzb;
            zzemi zzemiVar = this.zzc;
            zzeme zzemeVar = new zzeme(zzenbVar.zza(), zzemiVar, this.zzd, zzenbVar);
            zzemb zzembVar = new zzemb(zzemiVar, this.zze);
            this.zza = 1;
            if (zzemeVar.collect(zzembVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
