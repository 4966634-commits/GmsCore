package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhjp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhju zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhjp(zzhju zzhjuVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhjuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhjp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhjp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r6.zzq(r5) == r0) goto L13;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzhju zzhjuVar = this.zzb;
        zzhjuVar.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.STARTED));
        this.zza = 1;
        if (zzhjuVar.zzp(this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzhju zzhjuVar2 = this.zzb;
        this.zza = 2;
    }
}
