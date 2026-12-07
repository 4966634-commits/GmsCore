package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzgbj implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ NotificationFilteringModel.Filter zzb;

    public zzgbj(FlowCollector flowCollector, NotificationFilteringModel.Filter filter) {
        this.zza = flowCollector;
        this.zzb = filter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzgbi zzgbiVar;
        if (continuation instanceof zzgbi) {
            zzgbiVar = (zzgbi) continuation;
            int i = zzgbiVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbiVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzgbiVar = new zzgbi(this, continuation);
            }
        }
        Object obj2 = zzgbiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbiVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List listZzb = ((zzgcw) obj).zzb(this.zzb);
            zzgbiVar.zzb = 1;
            if (flowCollector.emit(listZzb, zzgbiVar) == coroutine_suspended) {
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
