package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzega implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzega(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzefz zzefzVar;
        if (continuation instanceof zzefz) {
            zzefzVar = (zzefz) continuation;
            int i = zzefzVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzefzVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzefzVar = new zzefz(this, continuation);
            }
        }
        Object obj2 = zzefzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzefzVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Unit unit = Unit.INSTANCE;
            zzefzVar.zzb = 1;
            if (flowCollector.emit(unit, zzefzVar) == coroutine_suspended) {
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
