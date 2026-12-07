package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbzx extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzbzy zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbzx(zzbpe zzbpeVar, zzbzy zzbzyVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = zzbzyVar;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbzx(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbzx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            zzbzy zzbzyVar = this.zzd;
            String str = this.zze;
            zzcbe zzcbeVar = zzbzyVar.zza;
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzl = zzcbeVar.zzl(str, this);
            if (objZzl == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzl;
            zzbpeVar = zzbpeVar2;
        }
        zzbpeVar.zzb(obj);
        return Unit.INSTANCE;
    }
}
