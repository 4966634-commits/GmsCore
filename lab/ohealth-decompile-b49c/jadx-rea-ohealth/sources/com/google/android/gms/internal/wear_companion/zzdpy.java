package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdpy extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdpz zzb;
    final /* synthetic */ boolean zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpy(zzdpz zzdpzVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdpzVar;
        this.zzc = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdpy(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpy) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdpz zzdpzVar = this.zzb;
            boolean z = this.zzc;
            zzdpa zzdpaVar = zzdpzVar.zzc;
            this.zza = 1;
            if (zzdpaVar.zzb(z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
