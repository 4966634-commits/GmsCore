package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbob extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzboc zzb;
    final /* synthetic */ zzbph zzc;
    final /* synthetic */ Function1 zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbob(zzboc zzbocVar, zzbph zzbphVar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbocVar;
        this.zzc = zzbphVar;
        this.zzd = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbob(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbob) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzboc zzbocVar = this.zzb;
            this.zza = 1;
            obj = zzbocVar.zzg(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzboc zzbocVar2 = this.zzb;
        zzbph zzbphVar = this.zzc;
        Function1 function1 = this.zzd;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            zzbpj.zzb(zzbocVar2.zzf, zzbphVar, null, 0L, 6, null);
        }
        function1.invoke(Boxing.boxBoolean(zBooleanValue));
        return obj;
    }
}
