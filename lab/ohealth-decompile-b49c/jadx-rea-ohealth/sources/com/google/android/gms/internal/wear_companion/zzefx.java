package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzefx implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzefx(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzefw zzefwVar;
        if (continuation instanceof zzefw) {
            zzefwVar = (zzefw) continuation;
            int i = zzefwVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzefwVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzefwVar = new zzefw(this, continuation);
            }
        }
        Object obj2 = zzefwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzefwVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Unit unit = Unit.INSTANCE;
            zzefwVar.zzb = 1;
            if (flowCollector.emit(unit, zzefwVar) == coroutine_suspended) {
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
