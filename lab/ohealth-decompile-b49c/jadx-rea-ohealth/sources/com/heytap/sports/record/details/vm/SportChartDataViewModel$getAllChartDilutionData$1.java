package com.heytap.sports.record.details.vm;

import androidx.lifecycle.MutableLiveData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportChartDataViewModel$getAllChartDilutionData$1", f = "SportChartDataViewModel.kt", i = {0, 0, 0}, l = {153}, m = "invokeSuspend", n = {"uiKeyList", "hasPosted", Constants.EXTRA_PARAMS}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nSportChartDataViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$getAllChartDilutionData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1563#2:699\n1634#2,3:700\n774#2:703\n865#2,2:704\n1193#2,2:706\n1267#2,4:708\n1869#2,2:712\n1#3:714\n*S KotlinDebug\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$getAllChartDilutionData$1\n*L\n147#1:699\n147#1:700,3\n150#1:703\n150#1:704,2\n150#1:706,2\n150#1:708,4\n195#1:712,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportChartDataViewModel$getAllChartDilutionData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ChartUiKey> $chartUiKeys;
    final /* synthetic */ String $data;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SportChartDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportChartDataViewModel$getAllChartDilutionData$1(List<? extends ChartUiKey> list, SportChartDataViewModel sportChartDataViewModel, String str, long j, Continuation<? super SportChartDataViewModel$getAllChartDilutionData$1> continuation) {
        super(2, continuation);
        this.$chartUiKeys = list;
        this.this$0 = sportChartDataViewModel;
        this.$data = str;
        this.$startTime = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$5(List list, Map map, SportChartDataViewModel sportChartDataViewModel, Set set, String str, List list2) {
        String str2;
        int size = list2.size();
        List list3 = list2;
        if (list3.isEmpty()) {
            str2 = "";
        } else {
            str2 = ((TimeStampedData) CollectionsKt.first(list2)).getTimestamp() + "-" + ((TimeStampedData) CollectionsKt.last(list2)).getTimestamp();
        }
        f2b.o("SportChartDataViewModel", "getAllChartDilutionData(" + str + ") list:" + size + " time:" + str2);
        int size2 = list.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            if (Intrinsics.areEqual(list.get(i2), str)) {
                Triple triple = (Triple) map.get(str);
                if (triple != null && ((Boolean) triple.getSecond()).booleanValue() && !CollectionsKt.listOf((Object[]) new String[]{ChartUiKey.DILUTION_ELEVATION.getKey(), ChartUiKey.DILUTION_TREADMILL_SLOPE.getKey()}).contains(str)) {
                    int size3 = list2.size();
                    int size4 = list3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size4) {
                            if (((TimeStampedData) list2.get(i3)).getY() != 0.0f) {
                                size3 = i3;
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    }
                    int size5 = list2.size() - 1;
                    while (true) {
                        if (-1 < size5) {
                            if (((TimeStampedData) list2.get(size5)).getY() != 0.0f) {
                                i = size5 + 1;
                                break;
                            }
                            size5--;
                        } else {
                            break;
                        }
                    }
                    list2 = i > size3 ? list2.subList(size3, i) : CollectionsKt.emptyList();
                }
                MutableLiveData mutableLiveData = (MutableLiveData) sportChartDataViewModel.dilutionLineLiveDataMap.get(str);
                if (mutableLiveData != null) {
                    set.add(str);
                    mutableLiveData.postValue(list2);
                }
            } else {
                i2++;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportChartDataViewModel$getAllChartDilutionData$1(this.$chartUiKeys, this.this$0, this.$data, this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SportChartDataViewModel$getAllChartDilutionData$1 sportChartDataViewModel$getAllChartDilutionData$1;
        Set set;
        List<String> list;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<ChartUiKey> list2 = this.$chartUiKeys;
            final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ChartUiKey) it.next()).getKey());
            }
            f2b.c("SportChartDataViewModel", "getAllChartDilutionData " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.heytap.sports.record.details.vm.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SportChartDataViewModel$getAllChartDilutionData$1.invokeSuspend$lambda$1((String) obj2);
                }
            }, 31, null));
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            List list3 = this.this$0.dilutionLineParams;
            ArrayList<SportChartDataViewModel.DilutionParam> arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (arrayList.contains(((SportChartDataViewModel.DilutionParam) obj2).getUiKey())) {
                    arrayList2.add(obj2);
                }
            }
            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (SportChartDataViewModel.DilutionParam dilutionParam : arrayList2) {
                Pair pair = TuplesKt.to(dilutionParam.getUiKey(), new Triple(dilutionParam.getDataKey(), Boxing.boxBoolean(dilutionParam.getUseZero()), dilutionParam.b()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            String str = this.$data;
            long j = this.$startTime;
            final SportChartDataViewModel sportChartDataViewModel = this.this$0;
            Function2<? super String, ? super List<? extends TimeStampedData>, Unit> function2 = new Function2() { // from class: com.heytap.sports.record.details.vm.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return SportChartDataViewModel$getAllChartDilutionData$1.invokeSuspend$lambda$5(arrayList, linkedHashMap, sportChartDataViewModel, linkedHashSet, (String) obj3, (List) obj4);
                }
            };
            this.L$0 = arrayList;
            this.L$1 = linkedHashSet;
            this.L$2 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            this.label = 1;
            sportChartDataViewModel$getAllChartDilutionData$1 = this;
            if (sportChartDataUtils.j(str, j, linkedHashMap, function2, sportChartDataViewModel$getAllChartDilutionData$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            set = linkedHashSet;
            list = arrayList;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) this.L$1;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            sportChartDataViewModel$getAllChartDilutionData$1 = this;
        }
        SportChartDataViewModel sportChartDataViewModel2 = sportChartDataViewModel$getAllChartDilutionData$1.this$0;
        for (String str2 : list) {
            if (!set.contains(str2) && (mutableLiveData = (MutableLiveData) sportChartDataViewModel2.dilutionLineLiveDataMap.get(str2)) != null) {
                mutableLiveData.postValue(CollectionsKt.emptyList());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportChartDataViewModel$getAllChartDilutionData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
