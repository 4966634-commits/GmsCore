package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzgef extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgeh zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgcy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgef(zzgeh zzgehVar, String str, zzgcy zzgcyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgehVar;
        this.zzc = str;
        this.zzd = zzgcyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgef(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgef) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgeh zzgehVar = this.zzb;
            String str = this.zzc;
            zzgcy zzgcyVar = this.zzd;
            MutableSharedFlow mutableSharedFlowZzd = zzgehVar.zzd();
            zzgcs zzgcsVar = new zzgcs(str, zzgcyVar);
            this.zza = 1;
            if (mutableSharedFlowZzd.emit(zzgcsVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
