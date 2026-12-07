package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzhen extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhep zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhen(zzhep zzhepVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhepVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhen(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhen) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            long j = zzhep.zzt;
            this.zza = 1;
            if (DelayKt.m6353delayVtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzhep.zzu.zze(zzhem.zza);
        zzhep zzhepVar = this.zzb;
        zzhepVar.zzs();
        zzhepVar.zzg.zze(zzhepVar, zzbpm.zzV, false);
        zzhepVar.zzm.zzb(new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNRECOVERABLE));
        return Unit.INSTANCE;
    }
}
