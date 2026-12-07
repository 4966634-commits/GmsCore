package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzejf implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ List zzb;
    final /* synthetic */ zzejm zzc;

    public zzejf(FlowCollector flowCollector, List list, zzejm zzejmVar) {
        this.zza = flowCollector;
        this.zzb = list;
        this.zzc = zzejmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzeje zzejeVar;
        if (continuation instanceof zzeje) {
            zzejeVar = (zzeje) continuation;
            int i = zzejeVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzejeVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzejeVar = new zzeje(this, continuation);
            }
        }
        Object obj2 = zzejeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzejeVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List list = this.zzb;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (zzejm.zzb(this.zzc, (zzekp) obj3)) {
                    arrayList.add(obj3);
                } else {
                    arrayList2.add(obj3);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list2 = (List) pair.component1();
            this.zzc.zzf((List) pair.component2(), list2);
            zzejeVar.zzb = 1;
            if (flowCollector.emit(list2, zzejeVar) == coroutine_suspended) {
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
