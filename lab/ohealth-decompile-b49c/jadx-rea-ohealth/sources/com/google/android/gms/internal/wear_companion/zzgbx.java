package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzgbx implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzgbx(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzgbw zzgbwVar;
        if (continuation instanceof zzgbw) {
            zzgbwVar = (zzgbw) continuation;
            int i = zzgbwVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbwVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzgbwVar = new zzgbw(this, continuation);
            }
        }
        Object obj2 = zzgbwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbwVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            NotificationFilteringModel.MutingMode mutingMode = ((Boolean) obj).booleanValue() ? NotificationFilteringModel.MutingMode.CROSS_DEVICE : NotificationFilteringModel.MutingMode.LOCAL;
            zzgbwVar.zzb = 1;
            if (flowCollector.emit(mutingMode, zzgbwVar) == coroutine_suspended) {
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
