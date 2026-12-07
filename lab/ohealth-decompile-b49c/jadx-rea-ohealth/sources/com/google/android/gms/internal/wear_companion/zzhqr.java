package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhqr extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhrb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhqr(zzhrb zzhrbVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhrbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhqr(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhqr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r6.zzu(r5) == r0) goto L13;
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
        zzhrb zzhrbVar = this.zzb;
        zzhrbVar.zzA.zzb(new WatchConnectionSetupStep.Status.InProgress(0));
        this.zza = 1;
        if (zzhrbVar.zzD(this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzhrb zzhrbVar2 = this.zzb;
        this.zza = 2;
    }
}
