package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzegq implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ List zzb;

    public zzegq(FlowCollector flowCollector, List list) {
        this.zza = flowCollector;
        this.zzb = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzegp zzegpVar;
        if (continuation instanceof zzegp) {
            zzegpVar = (zzegp) continuation;
            int i = zzegpVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzegpVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzegpVar = new zzegp(this, continuation);
            }
        }
        Object obj2 = zzegpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzegpVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List list = this.zzb;
            zzegpVar.zzb = 1;
            if (flowCollector.emit(list, zzegpVar) == coroutine_suspended) {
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
