package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzfbx implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzfbx(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzfbw zzfbwVar;
        if (continuation instanceof zzfbw) {
            zzfbwVar = (zzfbw) continuation;
            int i = zzfbwVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfbwVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzfbwVar = new zzfbw(this, continuation);
            }
        }
        Object obj2 = zzfbwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfbwVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Boolean boolBoxBoolean = Boxing.boxBoolean(!((Boolean) obj).booleanValue());
            zzfbwVar.zzb = 1;
            if (flowCollector.emit(boolBoxBoolean, zzfbwVar) == coroutine_suspended) {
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
