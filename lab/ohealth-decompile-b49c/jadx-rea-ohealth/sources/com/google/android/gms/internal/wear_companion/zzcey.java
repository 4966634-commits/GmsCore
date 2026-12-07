package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzcey implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzcey(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzcex zzcexVar;
        if (continuation instanceof zzcex) {
            zzcexVar = (zzcex) continuation;
            int i = zzcexVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcexVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzcexVar = new zzcex(this, continuation);
            }
        }
        Object obj2 = zzcexVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcexVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Object zza = ((Result) obj).getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            zzcexVar.zzb = 1;
            if (flowCollector.emit(zza, zzcexVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
