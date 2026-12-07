package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItemBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class zzbjl {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(DataItemBuffer dataItemBuffer, Function2 function2, Continuation continuation) {
        zzbjk zzbjkVar;
        if (continuation instanceof zzbjk) {
            zzbjkVar = (zzbjk) continuation;
            int i = zzbjkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbjkVar = new zzbjk(continuation);
            }
        }
        Object objInvoke = zzbjkVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjkVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                zzbjkVar.zza = dataItemBuffer;
                zzbjkVar.zzc = 1;
                objInvoke = function2.invoke(dataItemBuffer, zzbjkVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dataItemBuffer = (DataItemBuffer) zzbjkVar.zza;
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } finally {
            dataItemBuffer.release();
        }
    }
}
