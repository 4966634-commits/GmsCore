package com.google.android.gms.internal.wear_companion;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;

@JvmName(name = "KotlinExtensions")
/* loaded from: classes3.dex */
public final class zzjyv {
    public static final Object zza(zzjxr zzjxrVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new zzjyp(zzjxrVar));
        zzjxrVar.zza(new zzjyq(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final Object zzb(zzjxr zzjxrVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new zzjyr(zzjxrVar));
        zzjxrVar.zza(new zzjys(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzc(Exception exc, Continuation continuation) {
        zzjyt zzjytVar;
        if (continuation instanceof zzjyt) {
            zzjytVar = (zzjyt) continuation;
            int i = zzjytVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzjytVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzjytVar = new zzjyt(continuation);
            }
        }
        Object obj = zzjytVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzjytVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzjytVar.zza = exc;
            zzjytVar.zzc = 1;
            Dispatchers.getDefault().mo6422dispatch(zzjytVar.getContext(), new zzjyu(zzjytVar, exc));
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (coroutine_suspended2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zzjytVar);
            }
            if (coroutine_suspended2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
