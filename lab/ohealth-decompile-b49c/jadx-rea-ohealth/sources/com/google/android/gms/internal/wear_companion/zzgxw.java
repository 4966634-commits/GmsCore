package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgxw extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgxw(zzgyw zzgywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgxw(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgxw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgyw zzgywVar = this.zzb;
            zzgywVar.zzn.zzg(zzgxv.zza);
            zzgywVar.zzu.zzb(ExitSetupStep.Status.InProgress.INSTANCE);
            this.zza = 1;
            if (zzgywVar.zzz(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzb.zzu.zzb(ExitSetupStep.Status.Success.INSTANCE);
        return Unit.INSTANCE;
    }
}
