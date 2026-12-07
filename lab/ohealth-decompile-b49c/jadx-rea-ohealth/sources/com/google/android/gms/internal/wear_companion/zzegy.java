package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzegy implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ FlowCollector zzc;

    public zzegy(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, FlowCollector flowCollector) {
        this.zza = objectRef;
        this.zzb = objectRef2;
        this.zzc = flowCollector;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Object, java.util.List] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(IndexedValue indexedValue, Continuation continuation) {
        int index = indexedValue.getIndex();
        List list = (List) indexedValue.component2();
        List list2 = list;
        ?? linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            zzegc zzegcVar = (zzegc) obj;
            linkedHashMap.put(obj, zzegcVar.zzj().booleanValue() ? Boxing.boxInt(index) : (Integer) ((Map) this.zza.element).get(zzegcVar));
        }
        Ref.ObjectRef objectRef = this.zza;
        objectRef.element = linkedHashMap;
        Ref.ObjectRef objectRef2 = this.zzb;
        Comparator comparatorReversed = new zzegw(new zzegv(new zzegu(new zzegt()), objectRef)).reversed();
        Intrinsics.checkNotNullExpressionValue(comparatorReversed, "reversed(...)");
        ?? SortedWith = CollectionsKt.sortedWith(list2, new zzegx(comparatorReversed, objectRef2, list));
        objectRef2.element = SortedWith;
        Object objEmit = this.zzc.emit(SortedWith, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
