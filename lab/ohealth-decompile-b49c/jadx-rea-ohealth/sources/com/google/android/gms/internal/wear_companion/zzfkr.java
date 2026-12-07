package com.google.android.gms.internal.wear_companion;

import com.google.common.base.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfkr extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzfkv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfkr(zzbpe zzbpeVar, zzfkv zzfkvVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = zzfkvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfkr(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfkr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            zzfld zzfldVar = this.zzd.zza;
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzf = zzflb.zzf((zzflb) zzfldVar, this);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzf;
            zzbpeVar = zzbpeVar2;
        }
        Optional optionalFromNullable = Optional.fromNullable(obj);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        zzbpeVar.zzb(optionalFromNullable);
        return Unit.INSTANCE;
    }
}
