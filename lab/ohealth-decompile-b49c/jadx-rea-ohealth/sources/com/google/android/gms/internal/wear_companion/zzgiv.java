package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgiv extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgja zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgiv(zzgja zzgjaVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgjaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgiv(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgiv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Flow flowTakeWhile = FlowKt.takeWhile(this.zzb.zzd.zzaq().zzc().zzf(), new zzgir(null));
            zzgit zzgitVar = zzgit.zza;
            this.zza = 1;
            if (flowTakeWhile.collect(zzgitVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzgja.zzj.zzg(zzgiu.zza);
        return Unit.INSTANCE;
    }
}
