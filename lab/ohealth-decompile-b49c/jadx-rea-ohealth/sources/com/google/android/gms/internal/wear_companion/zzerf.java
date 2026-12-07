package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzerf implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzerf(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzere zzereVar;
        Object next;
        if (continuation instanceof zzere) {
            zzereVar = (zzere) continuation;
            int i = zzereVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzereVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzereVar = new zzere(this, continuation);
            }
        }
        Object obj2 = zzereVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzereVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List list = (List) obj;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Watch watch = (Watch) next;
                Intrinsics.checkNotNull(watch);
                if (zzhxj.zza(watch) == ConnectionState.BLUETOOTH) {
                    break;
                }
            }
            Watch watch2 = (Watch) next;
            if (watch2 == null) {
                watch2 = (Watch) CollectionsKt.firstOrNull(list);
            }
            zzereVar.zzb = 1;
            if (flowCollector.emit(watch2, zzereVar) == coroutine_suspended) {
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
