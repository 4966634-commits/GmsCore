package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbzu extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzbzy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbzu(zzbpe zzbpeVar, zzbzy zzbzyVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = zzbzyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbzu(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbzu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbpe zzbpeVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzbpeVar = (zzbpe) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzbpe zzbpeVar2 = this.zzc;
            zzcbe zzcbeVar = this.zzd.zza;
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzi = zzcbeVar.zzi(this);
            if (objZzi == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzi;
            zzbpeVar = zzbpeVar2;
        }
        zzbpeVar.zzb(obj);
        return Unit.INSTANCE;
    }
}
