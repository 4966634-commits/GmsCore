package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgtv extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgtw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtv(zzgtw zzgtwVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgtwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgtv(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgtv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuccessOrFailure successOrFailure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            ResultKt.throwOnFailure(obj);
            if (i == 1) {
                successOrFailure = (SuccessOrFailure) obj;
            }
            if (successOrFailure.isSuccess()) {
                zzgtx.zza.zzc(zzgtu.zza);
                zzgtw zzgtwVar = this.zzb;
                synchronized (zzgtwVar.zzc) {
                    zzgtwVar.zze.zzb(new ChinaPersistentServiceStep.Status.Failed(ChinaPersistentServiceStep.Error.UNKNOWN));
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                zzgtx.zza.zzg(zzgtt.zza);
                zzgtw zzgtwVar2 = this.zzb;
                synchronized (zzgtwVar2.zzc) {
                    zzgtwVar2.zze.zzb(ChinaPersistentServiceStep.Status.Success.INSTANCE);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzcgs zzcgsVar = this.zzb.zza;
        this.zza = 2;
        obj = zzcgsVar.zzb(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        successOrFailure = (SuccessOrFailure) obj;
        if (successOrFailure.isSuccess()) {
        }
        return Unit.INSTANCE;
    }
}
