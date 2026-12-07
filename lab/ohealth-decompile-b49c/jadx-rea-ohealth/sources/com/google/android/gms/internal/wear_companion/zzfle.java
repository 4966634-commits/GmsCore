package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzfle extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzflr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfle(zzflr zzflrVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzflrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfle zzfleVar = new zzfle(this.zzb, continuation);
        zzfleVar.zza = obj;
        return zzfleVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfle) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            this.zzb.zzs(true);
        } else {
            zzflr zzflrVar = this.zzb;
            zzflrVar.zzs(false);
            zzanl zzanlVarZzc = zzanl.zzc(zzbjbVar.zzb());
            zzflrVar.zzj.zzb(Boxing.boxBoolean(zzflrVar.zzf ? zzanlVarZzc.zzf() : zzanlVarZzc.zze()));
        }
        return Unit.INSTANCE;
    }
}
