package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziht extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziht(zziic zziicVar, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziht(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziht) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zziic zziicVar = this.zzb;
            int i2 = this.zzc;
            int i3 = this.zzd;
            this.zza = 1;
            if (zziicVar.zzaI(i2, i3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
