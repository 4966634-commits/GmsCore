package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcpn extends SuspendLambda implements Function2 {
    final /* synthetic */ zzcpp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpn(zzcpp zzcppVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzcppVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpn(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzcpp zzcppVar = this.zza;
        if (!zzcppVar.zzi.get()) {
            zzcppVar.zzl.zza(zzcot.zzb);
        }
        return Unit.INSTANCE;
    }
}
