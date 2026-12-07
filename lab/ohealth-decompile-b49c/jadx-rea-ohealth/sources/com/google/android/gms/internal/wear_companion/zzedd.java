package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzedd implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzedd(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzedc zzedcVar;
        if (continuation instanceof zzedc) {
            zzedcVar = (zzedc) continuation;
            int i = zzedcVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzedcVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzedcVar = new zzedc(this, continuation);
            }
        }
        Object obj2 = zzedcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzedcVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzzs zzzsVarZzd = ((zzeim) obj).zza().zzd();
            zzedcVar.zzb = 1;
            if (flowCollector.emit(zzzsVarZzd, zzedcVar) == coroutine_suspended) {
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
