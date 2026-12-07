package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfzh extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ nkm zzd;
    final /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzh(zzbpe zzbpeVar, nkm nkmVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = nkmVar;
        this.zze = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfzh(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzbpe zzbpeVar;
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzbpeVar = (zzbpe) this.zza;
            ResultKt.throwOnFailure(obj);
            objCreateFailure = ((Result) obj).getZza();
        } else {
            ResultKt.throwOnFailure(obj);
            zzbpe zzbpeVar2 = this.zzc;
            nkm nkmVar = this.zzd;
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzc = zzbiy.zzc(nkmVar, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzbpeVar = zzbpeVar2;
            objCreateFailure = objZzc;
        }
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object obj2 = this.zze;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl != null) {
            objCreateFailure = obj2;
        }
        zzbpeVar.zzb(objCreateFailure);
        return Unit.INSTANCE;
    }
}
