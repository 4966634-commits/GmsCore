package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzfam implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzfam(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzfal zzfalVar;
        if (continuation instanceof zzfal) {
            zzfalVar = (zzfal) continuation;
            int i = zzfalVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfalVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzfalVar = new zzfal(this, continuation);
            }
        }
        Object obj2 = zzfalVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfalVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Boolean boolBoxBoolean = Boxing.boxBoolean(((NotificationOffloadingHandler) obj) != null);
            zzfalVar.zzb = 1;
            if (flowCollector.emit(boolBoxBoolean, zzfalVar) == coroutine_suspended) {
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
