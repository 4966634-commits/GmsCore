package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes4.dex */
public final class zzp implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzp(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzo zzoVar;
        if (continuation instanceof zzo) {
            zzoVar = (zzo) continuation;
            int i = zzoVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzoVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzoVar = new zzo(this, continuation);
            }
        }
        Object obj2 = zzoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzoVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Object zza = ((Result) obj).getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            zzoVar.zzb = 1;
            if (flowCollector.emit(zza, zzoVar) == coroutine_suspended) {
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
