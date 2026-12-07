package com.heytap.sports.home.frag.badminton;

import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.te9;
import com.oplus.aiunit.vision.xt7;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeVM$queryLatestAdvanceRecord$1", f = "BadmintonHomeVM.kt", i = {0}, l = {69}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nBadmintonHomeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n774#2:227\n865#2,2:228\n1068#2:230\n774#2:231\n865#2,2:232\n1068#2:234\n774#2:235\n865#2,2:236\n1491#2:238\n1516#2,3:239\n1519#2,3:249\n1068#2:255\n774#2:256\n865#2,2:257\n1068#2:259\n774#2:260\n865#2,2:261\n1068#2:263\n382#3,7:242\n216#4:252\n217#4:254\n1#5:253\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n72#1:227\n72#1:228,2\n74#1:230\n93#1:231\n93#1:232,2\n95#1:234\n115#1:235\n115#1:236,2\n117#1:238\n117#1:239,3\n117#1:249,3\n122#1:255\n141#1:256\n141#1:257,2\n143#1:259\n170#1:260\n170#1:261,2\n172#1:263\n117#1:242,7\n119#1:252\n119#1:254\n*E\n"})
/* loaded from: classes7.dex */
public final class BadmintonHomeVM$queryLatestAdvanceRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BadmintonHomeVM this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n1#1,328:1\n75#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n1#1,328:1\n96#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n1#1,328:1\n123#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t2).getFirst(), (Long) ((Pair) t).getFirst());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n1#1,328:1\n144#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BadmintonHomeVM.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeVM$queryLatestAdvanceRecord$1\n*L\n1#1,328:1\n173#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadmintonHomeVM$queryLatestAdvanceRecord$1(BadmintonHomeVM badmintonHomeVM, Continuation<? super BadmintonHomeVM$queryLatestAdvanceRecord$1> continuation) {
        super(2, continuation);
        this.this$0 = badmintonHomeVM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$8(Long l, Long l2) {
        long jLongValue = l2.longValue();
        Intrinsics.checkNotNull(l);
        return (int) (jLongValue - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$9(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BadmintonHomeVM$queryLatestAdvanceRecord$1 badmintonHomeVM$queryLatestAdvanceRecord$1 = new BadmintonHomeVM$queryLatestAdvanceRecord$1(this.this$0, continuation);
        badmintonHomeVM$queryLatestAdvanceRecord$1.L$0 = obj;
        return badmintonHomeVM$queryLatestAdvanceRecord$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        int i;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        int i2;
        int value;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            BadmintonHomeRepo badmintonHomeRepo = this.this$0.repository;
            this.L$0 = coroutineScope;
            this.label = 1;
            objA = badmintonHomeRepo.a(this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        ArrayList arrayList = new ArrayList();
        List list = (List) objA;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((MetadataUnit) obj2).getType() == 600002) {
                arrayList2.add(obj2);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new a());
        List list2 = listSortedWith;
        int i4 = 0;
        int value2 = !list2.isEmpty() ? (int) ((MetadataUnit) listSortedWith.get(0)).getValue() : 0;
        int value3 = (list2.isEmpty() || listSortedWith.size() != 2) ? 0 : (int) ((MetadataUnit) listSortedWith.get(1)).getValue();
        int iN = fwk.n(value2);
        int iN2 = fwk.n(value3);
        arrayList.add(new te9.Data(R$drawable.sport_badminton_ic_advance_max_swing_speed, R$string.sports_badminton_max_swing, iN + " " + StringsKt.trim((CharSequence) cwk.INSTANCE.h(iN)).toString(), ComparisonsKt.compareValues(Boxing.boxInt(iN), Boxing.boxInt(iN2)), iN <= 0, iN2 <= 0));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((MetadataUnit) obj3).getType() == 600005) {
                arrayList3.add(obj3);
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList3, new b());
        List list3 = listSortedWith2;
        int value4 = !list3.isEmpty() ? (int) ((MetadataUnit) listSortedWith2.get(0)).getValue() : 0;
        int value5 = (list3.isEmpty() || listSortedWith2.size() != 2) ? 0 : (int) ((MetadataUnit) listSortedWith2.get(1)).getValue();
        int i5 = R$drawable.sport_badminton_ic_advance_max_tribble;
        int i6 = R$string.sports_badminton_card_max_tribble;
        String strE = xt7.e(R$plurals.sports_badminton_card_tribble_unit, value4, Boxing.boxInt(value4));
        Intrinsics.checkNotNullExpressionValue(strE, "findQuantityString(...)");
        arrayList.add(new te9.Data(i5, i6, strE, ComparisonsKt.compareValues(Boxing.boxInt(value4), Boxing.boxInt(value5)), value4 <= 0, value5 <= 0));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list) {
            MetadataUnit metadataUnit = (MetadataUnit) obj4;
            if (metadataUnit.getType() == 600008 || metadataUnit.getType() == 600009) {
                arrayList5.add(obj4);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj5 : arrayList5) {
            Long lBoxLong = Boxing.boxLong(((MetadataUnit) obj5).getStartTimestamp());
            Object arrayList6 = linkedHashMap.get(lBoxLong);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap.put(lBoxLong, arrayList6);
            }
            ((List) arrayList6).add(obj5);
        }
        final Function2 function2 = new Function2() { // from class: com.heytap.sports.home.frag.badminton.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj6, Object obj7) {
                return Integer.valueOf(BadmintonHomeVM$queryLatestAdvanceRecord$1.invokeSuspend$lambda$8((Long) obj6, (Long) obj7));
            }
        };
        for (Map.Entry entry : MapsKt.toSortedMap(linkedHashMap, new Comparator() { // from class: com.heytap.sports.home.frag.badminton.b
            @Override // java.util.Comparator
            public final int compare(Object obj6, Object obj7) {
                return BadmintonHomeVM$queryLatestAdvanceRecord$1.invokeSuspend$lambda$9(function2, obj6, obj7);
            }
        }).entrySet()) {
            Long l = (Long) entry.getKey();
            List list4 = (List) entry.getValue();
            Intrinsics.checkNotNull(list4);
            Iterator it = list4.iterator();
            int value6 = 0;
            while (it.hasNext()) {
                value6 += (int) ((MetadataUnit) it.next()).getValue();
            }
            arrayList4.add(TuplesKt.to(l, Boxing.boxInt(value6)));
        }
        List listSortedWith3 = CollectionsKt.sortedWith(arrayList4, new c());
        List list5 = listSortedWith3;
        int iIntValue = !list5.isEmpty() ? ((Number) ((Pair) listSortedWith3.get(0)).getSecond()).intValue() : 0;
        int iIntValue2 = (list5.isEmpty() || listSortedWith3.size() != 2) ? 0 : ((Number) ((Pair) listSortedWith3.get(1)).getSecond()).intValue();
        int i7 = R$drawable.sport_badminton_ic_advance_record;
        int i8 = R$string.sports_badminton_card_swing_num_title;
        String strE2 = xt7.e(R$plurals.sports_badminton_card_times_unit, iIntValue, Boxing.boxInt(iIntValue));
        Intrinsics.checkNotNullExpressionValue(strE2, "findQuantityString(...)");
        arrayList.add(new te9.Data(i7, i8, strE2, ComparisonsKt.compareValues(Boxing.boxInt(iIntValue), Boxing.boxInt(iIntValue2)), iIntValue <= 0, iIntValue2 <= 0));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj6 : list) {
            if (((MetadataUnit) obj6).getType() == 600006) {
                arrayList7.add(obj6);
            }
        }
        List listSortedWith4 = CollectionsKt.sortedWith(arrayList7, new d());
        List list6 = listSortedWith4;
        int value7 = !list6.isEmpty() ? (int) ((MetadataUnit) listSortedWith4.get(0)).getValue() : 0;
        int value8 = (list6.isEmpty() || listSortedWith4.size() != 2) ? 0 : (int) ((MetadataUnit) listSortedWith4.get(1)).getValue();
        Iterator it2 = arrayList4.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = i4;
                next = null;
                break;
            }
            next = it2.next();
            long jLongValue = ((Number) ((Pair) next).getFirst()).longValue();
            Number numberBoxLong = !list6.isEmpty() ? Boxing.boxLong(((MetadataUnit) listSortedWith4.get(i4)).getStartTimestamp()) : Boxing.boxInt(i4);
            i = i4;
            if ((numberBoxLong instanceof Long) && jLongValue == numberBoxLong.longValue()) {
                break;
            }
            i4 = i;
        }
        Pair pair = (Pair) next;
        int iIntValue3 = pair != null ? ((Number) pair.getSecond()).intValue() : i;
        Iterator it3 = arrayList4.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            long jLongValue2 = ((Number) ((Pair) next2).getFirst()).longValue();
            Number numberBoxInt = (list6.isEmpty() || listSortedWith4.size() != 2) ? Boxing.boxInt(i) : Boxing.boxLong(((MetadataUnit) listSortedWith4.get(1)).getStartTimestamp());
            if ((numberBoxInt instanceof Long) && jLongValue2 == numberBoxInt.longValue()) {
                break;
            }
        }
        Pair pair2 = (Pair) next2;
        int iIntValue4 = pair2 != null ? ((Number) pair2.getSecond()).intValue() : i;
        float f = 100;
        int iCoerceAtLeast = (int) (((value7 * 1.0f) / RangesKt.coerceAtLeast(iIntValue3, 1)) * f);
        int iCoerceAtLeast2 = (int) (((value8 * 1.0f) / RangesKt.coerceAtLeast(iIntValue4, 1)) * f);
        arrayList.add(new te9.Data(R$drawable.sport_badminton_ic_advance_over_hand_ratio, R$string.sports_badminton_card_over_hand_ratio, iCoerceAtLeast + " %", ComparisonsKt.compareValues(Boxing.boxInt(iCoerceAtLeast), Boxing.boxInt(iCoerceAtLeast2)), (value7 <= 0 || iIntValue3 <= 0) ? 1 : i, (value8 <= 0 || iIntValue4 <= 0) ? 1 : i));
        ArrayList arrayList8 = new ArrayList();
        for (Object obj7 : list) {
            if (((MetadataUnit) obj7).getType() == 600001) {
                arrayList8.add(obj7);
            }
        }
        List listSortedWith5 = CollectionsKt.sortedWith(arrayList8, new e());
        List list7 = listSortedWith5;
        long startTimestamp = !list7.isEmpty() ? ((MetadataUnit) listSortedWith5.get(i)).getStartTimestamp() : 0L;
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            MetadataUnit metadataUnit2 = (MetadataUnit) next3;
            if (metadataUnit2.getType() == 600030 && metadataUnit2.getStartTimestamp() == startTimestamp) {
                break;
            }
        }
        MetadataUnit metadataUnit3 = (MetadataUnit) next3;
        int value9 = metadataUnit3 != null ? (int) metadataUnit3.getValue() : 0;
        long startTimestamp2 = (list7.isEmpty() || listSortedWith5.size() != 2) ? 0L : ((MetadataUnit) listSortedWith5.get(1)).getStartTimestamp();
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it5.next();
            MetadataUnit metadataUnit4 = (MetadataUnit) next4;
            if (metadataUnit4.getType() == 600030 && metadataUnit4.getStartTimestamp() == startTimestamp2) {
                break;
            }
        }
        MetadataUnit metadataUnit5 = (MetadataUnit) next4;
        int value10 = metadataUnit5 != null ? (int) metadataUnit5.getValue() : 0;
        if (list7.isEmpty()) {
            i2 = 0;
            value = 0;
        } else {
            i2 = 0;
            value = (int) ((MetadataUnit) listSortedWith5.get(0)).getValue();
        }
        int value11 = (list7.isEmpty() || listSortedWith5.size() != 2) ? i2 : (int) ((MetadataUnit) listSortedWith5.get(1)).getValue();
        int iCoerceAtLeast3 = (int) (((value * 1000.0f) / RangesKt.coerceAtLeast(value9, 1)) * f);
        int iCoerceAtLeast4 = (int) (((value11 * 1000.0f) / RangesKt.coerceAtLeast(value10, 1)) * f);
        arrayList.add(new te9.Data(R$drawable.sport_badminton_ic_advance_active_ratio, R$string.sports_badminton_card_active_ratio, iCoerceAtLeast3 + " %", ComparisonsKt.compareValues(Boxing.boxInt(iCoerceAtLeast3), Boxing.boxInt(iCoerceAtLeast4)), (value9 <= 0 || value <= 0) ? 1 : i2, (value10 <= 0 || value11 <= 0) ? 1 : i2));
        this.this$0.s().postValue(arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BadmintonHomeVM$queryLatestAdvanceRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
