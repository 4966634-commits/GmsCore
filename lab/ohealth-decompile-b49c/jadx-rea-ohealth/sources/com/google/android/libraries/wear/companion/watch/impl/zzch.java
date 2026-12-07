package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzhwk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzch extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ zzcp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzch(zzbpe zzbpeVar, zzcp zzcpVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbpeVar;
        this.zzd = zzcpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzch(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzch) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            zzhwk zzhwkVar = this.zzd.zzl;
            this.zza = zzbpeVar2;
            this.zzb = 1;
            Object objZzc = zzhwkVar.zzc(this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzc;
            zzbpeVar = zzbpeVar2;
        }
        zzbpeVar.zzb(obj);
        return Unit.INSTANCE;
    }
}
