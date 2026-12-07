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
final class zzild extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzilr zzb;
    final /* synthetic */ DataItem zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzild(zzilr zzilrVar, DataItem dataItem, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzilrVar;
        this.zzc = dataItem;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzild(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzild) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzilr zzilrVar = this.zzb;
            DataItem dataItem = this.zzc;
            zzbpe zzbpeVar = this.zzd;
            this.zza = 1;
            if (zzilrVar.zzt(dataItem, zzbpeVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
