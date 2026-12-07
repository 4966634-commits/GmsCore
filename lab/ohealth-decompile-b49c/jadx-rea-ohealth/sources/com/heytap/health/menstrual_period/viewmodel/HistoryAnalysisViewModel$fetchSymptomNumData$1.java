package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel$fetchSymptomNumData$1", f = "HistoryAnalysisViewModel.kt", i = {0}, l = {184}, m = "invokeSuspend", n = {"allSymptom"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nHistoryAnalysisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchSymptomNumData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,250:1\n1#2:251\n536#3:252\n521#3,6:253\n216#4:259\n217#4:264\n1869#5:260\n1869#5,2:261\n1870#5:263\n1068#5:265\n1563#5:266\n1634#5,3:267\n*S KotlinDebug\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchSymptomNumData$1\n*L\n193#1:252\n193#1:253,6\n195#1:259\n195#1:264\n196#1:260\n200#1:261,2\n196#1:263\n207#1:265\n207#1:266\n207#1:267,3\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryAnalysisViewModel$fetchSymptomNumData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Cycle> $cycleList;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Map<LocalDate, List<SymptomWithTime>> $symptomMap;
    Object L$0;
    int label;
    final /* synthetic */ HistoryAnalysisViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchSymptomNumData$1\n*L\n1#1,328:1\n207#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Pair) t2).getSecond(), (Integer) ((Pair) t).getSecond());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryAnalysisViewModel$fetchSymptomNumData$1(Map<LocalDate, List<SymptomWithTime>> map, HistoryAnalysisViewModel historyAnalysisViewModel, long j, long j2, List<Cycle> list, Continuation<? super HistoryAnalysisViewModel$fetchSymptomNumData$1> continuation) {
        super(2, continuation);
        this.$symptomMap = map;
        this.this$0 = historyAnalysisViewModel;
        this.$startTime = j;
        this.$endTime = j2;
        this.$cycleList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryAnalysisViewModel$fetchSymptomNumData$1(this.$symptomMap, this.this$0, this.$startTime, this.$endTime, this.$cycleList, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0147 A[LOOP:4: B:45:0x0141->B:47:0x0147, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map<LocalDate, List<SymptomWithTime>> map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map<LocalDate, List<SymptomWithTime>> map2 = this.$symptomMap;
            if (map2 == null || map2.isEmpty()) {
                map = (Map) this.this$0.allSymptomLiveData.getValue();
                if (map == null || map.isEmpty()) {
                    HistoryAnalysisViewModel historyAnalysisViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                    this.label = 1;
                    obj = historyAnalysisViewModel.R(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                map = this.$symptomMap;
                if (map != null) {
                    this.this$0.allSymptomLiveData.postValue(map);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j = this.$startTime;
            long j2 = this.$endTime;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<LocalDate, List<SymptomWithTime>> entry : map.entrySet()) {
                if (y45.n(entry.getKey(), y45.A(j, null, 1, null), y45.A(j2, null, 1, null))) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            HistoryAnalysisViewModel historyAnalysisViewModel2 = this.this$0;
            List<Cycle> list = this.$cycleList;
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                LocalDate localDate = (LocalDate) entry2.getKey();
                Iterator it = ((List) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    SymptomType symptomType = ((SymptomWithTime) it.next()).getSymptomType();
                    if (historyAnalysisViewModel2.Q(localDate, symptomType, list) && historyAnalysisViewModel2.P(symptomType)) {
                        for (SymptomType.SymptomValueBase symptomValueBase : symptomType.transBitToSymptomValue(symptomType.getValue())) {
                            linkedHashMap3.put(symptomValueBase, symptomType);
                            linkedHashMap.put(symptomValueBase, Boxing.boxInt(((Number) linkedHashMap.getOrDefault(symptomValueBase, Boxing.boxInt(0))).intValue() + 1));
                        }
                    }
                }
            }
            List<Pair> listSortedWith = CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap), new a());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (Pair pair : listSortedWith) {
                Object obj2 = linkedHashMap3.get(pair.getFirst());
                Intrinsics.checkNotNull(obj2);
                arrayList.add(new Triple(obj2, pair.getFirst(), pair.getSecond()));
            }
            this.this$0._symptomNumList.postValue(arrayList);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        map = (Map) obj;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        long j3 = this.$startTime;
        long j22 = this.$endTime;
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        while (r12.hasNext()) {
        }
        LinkedHashMap linkedHashMap32 = new LinkedHashMap();
        HistoryAnalysisViewModel historyAnalysisViewModel22 = this.this$0;
        List<Cycle> list2 = this.$cycleList;
        while (r1.hasNext()) {
        }
        List<Pair> listSortedWith2 = CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap4), new a());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
        while (r0.hasNext()) {
        }
        this.this$0._symptomNumList.postValue(arrayList2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HistoryAnalysisViewModel$fetchSymptomNumData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
