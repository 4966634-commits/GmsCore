package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzeiu implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzeiu(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzeit zzeitVar;
        Collection collectionEmptyList;
        if (continuation instanceof zzeit) {
            zzeitVar = (zzeit) continuation;
            int i = zzeitVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeitVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzeitVar = new zzeit(this, continuation);
            }
        }
        Object obj2 = zzeitVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeitVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            List list = (List) obj;
            if (list != null) {
                List list2 = list;
                collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    collectionEmptyList.add(((zzekp) it.next()).zzh());
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            zzeitVar.zzb = 1;
            if (flowCollector.emit(collectionEmptyList, zzeitVar) == coroutine_suspended) {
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
