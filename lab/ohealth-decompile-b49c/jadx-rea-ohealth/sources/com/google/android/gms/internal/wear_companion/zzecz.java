package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzecz implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzedm zzb;

    public zzecz(FlowCollector flowCollector, zzedm zzedmVar) {
        this.zza = flowCollector;
        this.zzb = zzedmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzecy zzecyVar;
        if (continuation instanceof zzecy) {
            zzecyVar = (zzecy) continuation;
            int i = zzecyVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzecyVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzecyVar = new zzecy(this, continuation);
            }
        }
        Object obj2 = zzecyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzecyVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzeim zzeimVar = (zzeim) obj;
            if (Intrinsics.areEqual(zzeimVar.zzb(), this.zzb.zzb.getId()) && zzeimVar.zza().zza()) {
                zzecyVar.zzb = 1;
                if (flowCollector.emit(obj, zzecyVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
