package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgyo extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyo(zzgyw zzgywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgyo(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgyo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgyw zzgywVar = this.zzb;
            zzgywVar.zzn.zzj(zzgyn.zza);
            zzgja zzgjaVar = zzgywVar.zzg;
            this.zza = 1;
            if (zzgjaVar.zza(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Unit unit = Unit.INSTANCE;
        this.zzb.zzn.zzg(zzgym.zza);
        return Result.m4794boximpl(Unit.INSTANCE);
    }
}
