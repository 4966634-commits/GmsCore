package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzgey implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ FlowCollector zzb;

    public zzgey(Ref.ObjectRef objectRef, FlowCollector flowCollector) {
        this.zza = objectRef;
        this.zzb = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(List list, Continuation continuation) {
        zzgex zzgexVar;
        Iterator it;
        Object obj;
        Iterator it2;
        ?? r2;
        if (continuation instanceof zzgex) {
            zzgexVar = (zzgex) continuation;
            int i = zzgexVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgexVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzgexVar = new zzgex(this, continuation);
            }
        }
        Object obj2 = zzgexVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgexVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj3 : list) {
                linkedHashMap.put(((zzgag) obj3).zza(), obj3);
            }
            it = list.iterator();
            obj = linkedHashMap;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) zzgexVar.zzb;
                Map map = (Map) zzgexVar.zza;
                ResultKt.throwOnFailure(obj2);
                r2 = map;
                while (it2.hasNext()) {
                    zzgab zzgabVar = (zzgab) it2.next();
                    if (!r2.containsKey(zzgabVar)) {
                        FlowCollector flowCollector = this.zzb;
                        zzgeq zzgeqVar = new zzgeq(zzgabVar);
                        zzgexVar.zza = r2;
                        zzgexVar.zzb = it2;
                        zzgexVar.zze = 2;
                        if (flowCollector.emit(zzgeqVar, zzgexVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                this.zza.element = r2;
                return Unit.INSTANCE;
            }
            it = (Iterator) zzgexVar.zzb;
            Object obj4 = (Map) zzgexVar.zza;
            ResultKt.throwOnFailure(obj2);
            obj = obj4;
        }
        while (true) {
            Map map2 = null;
            if (it.hasNext()) {
                zzgag zzgagVar = (zzgag) it.next();
                T t = this.zza.element;
                if (t == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("previousItems");
                } else {
                    map2 = (Map) t;
                }
                if (!Intrinsics.areEqual((zzgag) map2.get(zzgagVar.zza()), zzgagVar)) {
                    FlowCollector flowCollector2 = this.zzb;
                    zzger zzgerVar = new zzger(zzgagVar);
                    zzgexVar.zza = obj;
                    zzgexVar.zzb = it;
                    zzgexVar.zze = 1;
                    if (flowCollector2.emit(zzgerVar, zzgexVar) == coroutine_suspended) {
                        break;
                    }
                }
            } else {
                T t2 = this.zza.element;
                if (t2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("previousItems");
                } else {
                    map2 = (Map) t2;
                }
                it2 = map2.keySet().iterator();
                r2 = obj;
            }
        }
        return coroutine_suspended;
    }
}
