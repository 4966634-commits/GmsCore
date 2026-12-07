package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzflf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzflr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflf(zzflr zzflrVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzflrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzflf(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzflf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r5).zzf(r2, r4) == r0) goto L13;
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
        zzbjd zzbjdVar = this.zzb.zzb;
        this.zza = 1;
        obj = zzbjdVar.zzg("/system_logging/settings", this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzfle zzfleVar = new zzfle(this.zzb, null);
        this.zza = 2;
    }
}
