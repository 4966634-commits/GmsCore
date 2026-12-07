package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzerr extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzers zzb;
    final /* synthetic */ com.google.android.libraries.wear.companion.phoneapps.zza zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerr(zzers zzersVar, com.google.android.libraries.wear.companion.phoneapps.zza zzaVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzersVar;
        this.zzc = zzaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzerr(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzerr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzers zzersVar = this.zzb;
            String strZza = this.zzc.zza();
            this.zza = 1;
            if (zzersVar.zze(strZza, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
