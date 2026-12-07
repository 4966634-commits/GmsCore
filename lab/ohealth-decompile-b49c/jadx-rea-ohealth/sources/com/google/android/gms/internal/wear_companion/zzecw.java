package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzecw implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzedm zzb;

    public zzecw(FlowCollector flowCollector, zzedm zzedmVar) {
        this.zza = flowCollector;
        this.zzb = zzedmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzecv zzecvVar;
        if (continuation instanceof zzecv) {
            zzecvVar = (zzecv) continuation;
            int i = zzecvVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzecvVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzecvVar = new zzecv(this, continuation);
            }
        }
        Object obj2 = zzecvVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzecvVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            zzeim zzeimVar = (zzeim) obj;
            if (Intrinsics.areEqual(zzeimVar.zzb(), this.zzb.zzb.getId()) && zzeimVar.zza().zzc()) {
                zzecvVar.zzb = 1;
                if (flowCollector.emit(obj, zzecvVar) == coroutine_suspended) {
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
