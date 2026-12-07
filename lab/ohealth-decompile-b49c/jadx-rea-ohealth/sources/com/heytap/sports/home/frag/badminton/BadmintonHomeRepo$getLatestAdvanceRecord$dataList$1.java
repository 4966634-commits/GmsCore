package com.heytap.sports.home.frag.badminton;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1", f = "BadmintonHomeRepo.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {143, 178}, m = "invokeSuspend", n = {"dataTypeMap", "option", "dataTypeMap", "option", "resultList", "dataTypeMap2", "option2", "startTime", "endTime"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
@SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n774#2:188\n865#2,2:189\n1056#2:191\n774#2:192\n865#2,2:193\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1\n*L\n145#1:188\n145#1:189,2\n147#1:191\n178#1:192\n178#1:193,2\n*E\n"})
/* loaded from: classes7.dex */
public final class BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MetadataUnit>>, Object> {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1$4\n*L\n173#1:188,2\n*E\n"})
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(CommonBackBean commonBackBean) {
            Object obj;
            ArrayList<MetadataUnit> arrayList = new ArrayList<>();
            if (commonBackBean != null && (obj = commonBackBean.getObj()) != null && commonBackBean.getErrorCode() == 0) {
                List list = obj instanceof List ? (List) obj : null;
                if (list != null) {
                    for (T t : list) {
                        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.databaseengine.model.MetadataUnit");
                        arrayList.add((MetadataUnit) t);
                    }
                }
            }
            f2b.o("SportsBadminton_Repo", "getLatestAdvanceRecord totalTimeList " + arrayList);
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList<>();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1\n*L\n1#1,328:1\n148#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t).getStartTimestamp()), Long.valueOf(((MetadataUnit) t2).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1$resultList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1$resultList$1\n*L\n138#1:188,2\n*E\n"})
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(CommonBackBean commonBackBean) {
            Object obj;
            ArrayList<MetadataUnit> arrayList = new ArrayList<>();
            if (commonBackBean != null && (obj = commonBackBean.getObj()) != null && commonBackBean.getErrorCode() == 0) {
                List list = obj instanceof List ? (List) obj : null;
                if (list != null) {
                    for (T t : list) {
                        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.databaseengine.model.MetadataUnit");
                        arrayList.add((MetadataUnit) t);
                    }
                }
            }
            f2b.o("SportsBadminton_Repo", "getLatestAdvanceRecord dataList " + arrayList);
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList<>();
        }
    }

    public BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1(Continuation<? super BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MetadataUnit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MetadataUnit>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0239  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        DataReadOptionV2 dataReadOptionV2;
        Object objC;
        Object objC2;
        long j;
        long j2;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("SportsBadminton_Repo", "getLatestAdvanceRecord");
            map = new HashMap();
            map.put(Boxing.boxInt(600002), Boxing.boxInt(0));
            map.put(Boxing.boxInt(600005), Boxing.boxInt(0));
            map.put(Boxing.boxInt(600008), Boxing.boxInt(0));
            map.put(Boxing.boxInt(600009), Boxing.boxInt(0));
            map.put(Boxing.boxInt(600006), Boxing.boxInt(0));
            map.put(Boxing.boxInt(600001), Boxing.boxInt(0));
            dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1065);
            dataReadOptionV2.setReadSportMode(31);
            dataReadOptionV2.setGroupUnitType(1);
            dataReadOptionV2.setStartTime(0L);
            dataReadOptionV2.setCount(2);
            dataReadOptionV2.setEndTime(System.currentTimeMillis());
            dataReadOptionV2.setSortOrder(1);
            dataReadOptionV2.setReadConfig(map);
            dataReadOptionV2.setReadValidCountData(true);
            ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(d.i).n0(e.i);
            Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(map);
            this.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            this.label = 1;
            objC = qeh.c(ocdVarN0, this);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.J$1;
            j = this.J$0;
            list = (List) this.L$2;
            ResultKt.throwOnFailure(obj);
            objC2 = obj;
            Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) objC2) {
                MetadataUnit metadataUnit = (MetadataUnit) obj2;
                if (metadataUnit.getStartTimestamp() == j || metadataUnit.getStartTimestamp() == j2) {
                    arrayList.add(obj2);
                }
            }
            list.addAll(arrayList);
            return CollectionsKt.toList(list);
        }
        dataReadOptionV2 = (DataReadOptionV2) this.L$1;
        map = (HashMap) this.L$0;
        ResultKt.throwOnFailure(obj);
        objC = obj;
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List mutableList = CollectionsKt.toMutableList((Collection) objC);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : mutableList) {
            if (((MetadataUnit) obj3).getType() == 600001) {
                arrayList2.add(obj3);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new c());
        Pair pair = listSortedWith.isEmpty() ? TuplesKt.to(Boxing.boxLong(0L), Boxing.boxLong(0L)) : TuplesKt.to(Boxing.boxLong(((MetadataUnit) listSortedWith.get(0)).getStartTimestamp()), Boxing.boxLong(listSortedWith.size() == 2 ? ((MetadataUnit) listSortedWith.get(1)).getStartTimestamp() : ((MetadataUnit) listSortedWith.get(0)).getTimestamp()));
        long jLongValue = ((Number) pair.component1()).longValue();
        long jLongValue2 = ((Number) pair.component2()).longValue();
        HashMap map2 = new HashMap();
        map2.put(Boxing.boxInt(600030), Boxing.boxInt(0));
        DataReadOptionV2 dataReadOptionV22 = new DataReadOptionV2();
        dataReadOptionV22.setSsoid(bm.a().getSsoid());
        dataReadOptionV22.setDataTable(1065);
        dataReadOptionV22.setReadSportMode(31);
        dataReadOptionV22.setGroupUnitType(1);
        dataReadOptionV22.setStartTime(jLongValue);
        dataReadOptionV22.setEndTime(jLongValue2);
        dataReadOptionV22.setSortOrder(1);
        dataReadOptionV22.setReadConfig(map2);
        dataReadOptionV22.setReadValidCountData(true);
        ocd ocdVarN02 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV22).e0(a.i).n0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN02, "onErrorReturn(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(map);
        this.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
        this.L$2 = mutableList;
        this.L$3 = SpillingKt.nullOutSpilledVariable(map2);
        this.L$4 = SpillingKt.nullOutSpilledVariable(dataReadOptionV22);
        this.J$0 = jLongValue;
        this.J$1 = jLongValue2;
        this.label = 2;
        objC2 = qeh.c(ocdVarN02, this);
        if (objC2 != coroutine_suspended) {
            j = jLongValue;
            j2 = jLongValue2;
            list = mutableList;
            Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
            ArrayList arrayList3 = new ArrayList();
            while (r0.hasNext()) {
            }
            list.addAll(arrayList3);
            return CollectionsKt.toList(list);
        }
        return coroutine_suspended;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MetadataUnit>> continuation) {
        return ((BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
