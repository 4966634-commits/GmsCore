package com.heytap.sports.record.details.vm;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1;
import com.oplus.aiunit.vision.AdvancedPaceData;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1", f = "SportChartDataViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {217, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER}, m = "invokeSuspend", n = {"$this$launch", "dilutionLineParams", "typeList", "$this$launch", "dilutionLineParams", "typeList", "map", "$this$launch", "dilutionLineParams", "typeList", "map"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nSportChartDataViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$getAdvancedPaceData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,698:1\n774#2:699\n865#2,2:700\n*S KotlinDebug\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$getAdvancedPaceData$1\n*L\n208#1:699\n208#1:700,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportChartDataViewModel$getAdvancedPaceData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $data;
    final /* synthetic */ long $startTime;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ SportChartDataViewModel this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1$3", f = "SportChartDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TimeStampedData>>, Object> {
        final /* synthetic */ Map<String, List<SportChartOriginData>> $map;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(long j, Map<String, ? extends List<SportChartOriginData>> map, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$startTime = j;
            this.$map = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$startTime, this.$map, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            long j = this.$startTime;
            List<SportChartOriginData> listEmptyList = this.$map.get(RecordCombinedLineChart.KEY_HEART_RATE);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listG = SportChartDataUtils.g(sportChartDataUtils, j, false, false, listEmptyList, null, false, null, 112, null);
            f2b.o("SportChartDataViewModel", "AdvancedPaceData HrData(" + (listG != null ? Boxing.boxInt(listG.size()) : null) + ")");
            return listG == null ? CollectionsKt.emptyList() : listG;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TimeStampedData>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1$4", f = "SportChartDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.vm.SportChartDataViewModel$getAdvancedPaceData$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TimeStampedData>>, Object> {
        final /* synthetic */ Map<String, List<SportChartOriginData>> $map;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(long j, Map<String, ? extends List<SportChartOriginData>> map, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$startTime = j;
            this.$map = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invokeSuspend$lambda$0(float f) {
            return f * (-1);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$startTime, this.$map, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            long j = this.$startTime;
            List<SportChartOriginData> listEmptyList = this.$map.get(RecordCombinedLineChart.KEY_PACE);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listG = SportChartDataUtils.g(sportChartDataUtils, j, false, false, listEmptyList, null, false, new Function1() { // from class: com.heytap.sports.record.details.vm.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Float.valueOf(SportChartDataViewModel$getAdvancedPaceData$1.AnonymousClass4.invokeSuspend$lambda$0(((Float) obj2).floatValue()));
                }
            }, 48, null);
            f2b.o("SportChartDataViewModel", "AdvancedPaceData paceData(" + (listG != null ? Boxing.boxInt(listG.size()) : null) + ")");
            return listG == null ? CollectionsKt.emptyList() : listG;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TimeStampedData>> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataViewModel$getAdvancedPaceData$1(SportChartDataViewModel sportChartDataViewModel, String str, long j, Continuation<? super SportChartDataViewModel$getAdvancedPaceData$1> continuation) {
        super(2, continuation);
        this.this$0 = sportChartDataViewModel;
        this.$data = str;
        this.$startTime = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(SportChartDataViewModel.DilutionParam dilutionParam) {
        return dilutionParam.getUiKey() + ":" + dilutionParam.getDataKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$2(Map map, String str) {
        List list = (List) map.get(str);
        return str + ":" + (list != null ? Integer.valueOf(list.size()) : null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportChartDataViewModel$getAdvancedPaceData$1 sportChartDataViewModel$getAdvancedPaceData$1 = new SportChartDataViewModel$getAdvancedPaceData$1(this.this$0, this.$data, this.$startTime, continuation);
        sportChartDataViewModel$getAdvancedPaceData$1.L$0 = obj;
        return sportChartDataViewModel$getAdvancedPaceData$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0212  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        List<String> listListOf;
        Object objS;
        Collection collection;
        List<String> list;
        Map map;
        MutableLiveData<AdvancedPaceData> mutableLiveDataD;
        Object objAwait;
        Integer num;
        Object objAwait2;
        Map map2;
        List list2;
        MutableLiveData<AdvancedPaceData> mutableLiveData;
        List listEmptyList;
        List listEmptyList2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list3 = this.this$0.dilutionLineParams;
            Collection arrayList = new ArrayList();
            for (Object obj2 : list3) {
                if (ArraysKt.contains(new String[]{ChartUiKey.DILUTION_HEART_RATE.getKey(), ChartUiKey.DILUTION_PACE.getKey()}, ((SportChartDataViewModel.DilutionParam) obj2).getUiKey())) {
                    arrayList.add(obj2);
                }
            }
            f2b.c("SportChartDataViewModel", "getAdvancedPaceData " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.heytap.sports.record.details.vm.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return SportChartDataViewModel$getAdvancedPaceData$1.invokeSuspend$lambda$1((SportChartDataViewModel.DilutionParam) obj3);
                }
            }, 31, null));
            listListOf = CollectionsKt.listOf((Object[]) new String[]{RecordCombinedLineChart.KEY_HEART_RATE, RecordCombinedLineChart.KEY_PACE, "distance"});
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            String str = this.$data;
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$2 = listListOf;
            this.label = 1;
            objS = sportChartDataUtils.s(listListOf, str, this);
            if (objS != coroutine_suspended) {
                collection = arrayList;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) this.L$5;
                mutableLiveData = (MutableLiveData) this.L$4;
                map2 = (Map) this.L$3;
                ResultKt.throwOnFailure(obj);
                objAwait2 = obj;
                num = null;
                List list4 = (List) objAwait2;
                listEmptyList = (List) map2.get("distance");
                f2b.o("SportChartDataViewModel", "AdvancedPaceData HrOriginData(" + (listEmptyList == null ? Boxing.boxInt(listEmptyList.size()) : num) + ")");
                Unit unit = Unit.INSTANCE;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                listEmptyList2 = (List) map2.get(RecordCombinedLineChart.KEY_HEART_RATE);
                f2b.o("SportChartDataViewModel", "AdvancedPaceData DistanceOriginData(" + (listEmptyList2 == null ? Boxing.boxInt(listEmptyList2.size()) : num) + ")");
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                mutableLiveData.postValue(new AdvancedPaceData(list2, list4, listEmptyList, listEmptyList2));
                return Unit.INSTANCE;
            }
            MutableLiveData<AdvancedPaceData> mutableLiveData2 = (MutableLiveData) this.L$4;
            Map map3 = (Map) this.L$3;
            List<String> list5 = (List) this.L$2;
            Collection collection2 = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            mutableLiveDataD = mutableLiveData2;
            map = map3;
            list = list5;
            collection = collection2;
            objAwait = obj;
            List list6 = (List) objAwait;
            num = null;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass4(this.$startTime, map, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(collection);
            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
            this.L$3 = map;
            this.L$4 = mutableLiveDataD;
            this.L$5 = list6;
            this.label = 3;
            objAwait2 = deferredAsync$default.await(this);
            if (objAwait2 != coroutine_suspended) {
                map2 = map;
                list2 = list6;
                mutableLiveData = mutableLiveDataD;
                List list42 = (List) objAwait2;
                listEmptyList = (List) map2.get("distance");
                if (listEmptyList == null) {
                }
                f2b.o("SportChartDataViewModel", "AdvancedPaceData HrOriginData(" + (listEmptyList == null ? Boxing.boxInt(listEmptyList.size()) : num) + ")");
                Unit unit2 = Unit.INSTANCE;
                if (listEmptyList == null) {
                }
                listEmptyList2 = (List) map2.get(RecordCombinedLineChart.KEY_HEART_RATE);
                if (listEmptyList2 == null) {
                }
                f2b.o("SportChartDataViewModel", "AdvancedPaceData DistanceOriginData(" + (listEmptyList2 == null ? Boxing.boxInt(listEmptyList2.size()) : num) + ")");
                if (listEmptyList2 == null) {
                }
                mutableLiveData.postValue(new AdvancedPaceData(list2, list42, listEmptyList, listEmptyList2));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        listListOf = (List) this.L$2;
        Collection collection3 = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        collection = collection3;
        objS = obj;
        list = listListOf;
        final Map map4 = (Map) objS;
        f2b.o("SportChartDataViewModel", "advancedPaceLiveData post map(" + map4.size() + "):" + CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.heytap.sports.record.details.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return SportChartDataViewModel$getAdvancedPaceData$1.invokeSuspend$lambda$2(map4, (String) obj3);
            }
        }, 31, null));
        map = map4;
        mutableLiveDataD = this.this$0.D();
        Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass3(this.$startTime, map4, null), 3, null);
        this.L$0 = coroutineScope;
        this.L$1 = SpillingKt.nullOutSpilledVariable(collection);
        this.L$2 = SpillingKt.nullOutSpilledVariable(list);
        this.L$3 = map;
        this.L$4 = mutableLiveDataD;
        this.label = 2;
        objAwait = deferredAsync$default2.await(this);
        if (objAwait != coroutine_suspended) {
            List list62 = (List) objAwait;
            num = null;
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass4(this.$startTime, map, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(collection);
            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
            this.L$3 = map;
            this.L$4 = mutableLiveDataD;
            this.L$5 = list62;
            this.label = 3;
            objAwait2 = deferredAsync$default3.await(this);
            if (objAwait2 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportChartDataViewModel$getAdvancedPaceData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
