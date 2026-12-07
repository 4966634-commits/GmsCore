package com.heytap.sports.record.details.vm;

import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.SportChartDataUtils;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportChartDataViewModel$queryRunningPostureList$1", f = "SportChartDataViewModel.kt", i = {}, l = {553}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportChartDataViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$queryRunningPostureList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,698:1\n1869#2:699\n774#2:700\n865#2,2:701\n1563#2:703\n1634#2,3:704\n1870#2:707\n*S KotlinDebug\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel$queryRunningPostureList$1\n*L\n554#1:699\n602#1:700\n602#1:701,2\n604#1:703\n604#1:704,3\n554#1:707\n*E\n"})
/* loaded from: classes7.dex */
public final class SportChartDataViewModel$queryRunningPostureList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $data;
    final /* synthetic */ List<String> $listTypeArr;
    final /* synthetic */ long $sportStartTime;
    final /* synthetic */ int $validAvgPace;
    int label;
    final /* synthetic */ SportChartDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataViewModel$queryRunningPostureList$1(List<String> list, String str, SportChartDataViewModel sportChartDataViewModel, long j, int i, Continuation<? super SportChartDataViewModel$queryRunningPostureList$1> continuation) {
        super(2, continuation);
        this.$listTypeArr = list;
        this.$data = str;
        this.this$0 = sportChartDataViewModel;
        this.$sportStartTime = j;
        this.$validAvgPace = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeStampedData invokeSuspend$lambda$11$lambda$0(long j, float f, float f2, float f3) {
        return new TimeStampedData(j, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$11$lambda$1(float f) {
        return f / 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HealthCandleEntry invokeSuspend$lambda$11$lambda$2(long j, float f, float f2, float f3) {
        return new HealthCandleEntry(j, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$11$lambda$3(float f) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HealthCandleEntry invokeSuspend$lambda$11$lambda$4(long j, float f, float f2, float f3) {
        return new HealthCandleEntry(j, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$11$lambda$5(float f) {
        return f / 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HealthCandleEntry invokeSuspend$lambda$11$lambda$6(long j, float f, float f2, float f3) {
        return new HealthCandleEntry(j, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$11$lambda$7(float f) {
        return f / 10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportChartDataViewModel$queryRunningPostureList$1(this.$listTypeArr, this.$data, this.this$0, this.$sportStartTime, this.$validAvgPace, continuation);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Object objS;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            List<String> list = this.$listTypeArr;
            String str = this.$data;
            this.label = 1;
            objS = sportChartDataUtils.s(list, str, this);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objS = obj;
        }
        Map map = (Map) objS;
        List<String> list2 = this.$listTypeArr;
        SportChartDataViewModel sportChartDataViewModel = this.this$0;
        long j = this.$sportStartTime;
        int i2 = this.$validAvgPace;
        for (String str2 : list2) {
            List list3 = (List) map.get(str2);
            if (list3 != null) {
                f2b.o("SportChartDataViewModel", "queryRunningPostureList: list(" + list3.size() + ")");
                switch (str2.hashCode()) {
                    case -1528833652:
                        if (str2.equals("stanceBalance")) {
                            sportChartDataViewModel.q0(list3, j, str2, sportChartDataViewModel.c0(), new Function4() { // from class: com.heytap.sports.record.details.vm.f
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    return SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$0(((Long) obj2).longValue(), ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                                }
                            }, new Function1() { // from class: com.heytap.sports.record.details.vm.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Float.valueOf(SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$1(((Float) obj2).floatValue()));
                                }
                            });
                            break;
                        } else {
                            break;
                        }
                    case -1310300643:
                        if (str2.equals("stanceTime")) {
                            sportChartDataViewModel.q0(list3, j, str2, sportChartDataViewModel.d0(), new Function4() { // from class: com.heytap.sports.record.details.vm.h
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    return SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$2(((Long) obj2).longValue(), ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                                }
                            }, new Function1() { // from class: com.heytap.sports.record.details.vm.i
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Float.valueOf(SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$3(((Float) obj2).floatValue()));
                                }
                            });
                            break;
                        } else {
                            break;
                        }
                    case -1124519371:
                        if (str2.equals("verticalRatio")) {
                            sportChartDataViewModel.q0(list3, j, str2, sportChartDataViewModel.l0(), new Function4() { // from class: com.heytap.sports.record.details.vm.l
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    return SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$6(((Long) obj2).longValue(), ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                                }
                            }, new Function1() { // from class: com.heytap.sports.record.details.vm.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Float.valueOf(SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$7(((Float) obj2).floatValue()));
                                }
                            });
                            break;
                        } else {
                            break;
                        }
                    case -24354923:
                        if (str2.equals("verticalOscillation")) {
                            sportChartDataViewModel.q0(list3, j, str2, sportChartDataViewModel.k0(), new Function4() { // from class: com.heytap.sports.record.details.vm.j
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    return SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$4(((Long) obj2).longValue(), ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                                }
                            }, new Function1() { // from class: com.heytap.sports.record.details.vm.k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Float.valueOf(SportChartDataViewModel$queryRunningPostureList$1.invokeSuspend$lambda$11$lambda$5(((Float) obj2).floatValue()));
                                }
                            });
                            break;
                        } else {
                            break;
                        }
                    case 3432979:
                        if (!str2.equals(RecordCombinedLineChart.KEY_PACE) || i2 > 0 || list3.isEmpty()) {
                            break;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = list3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(Boxing.boxFloat(((SportChartOriginData) it2.next()).getData()));
                                    }
                                    f2b.o("SportChartDataViewModel", "calculateEffectiveAvgPace: count->" + arrayList2.size());
                                    BuildersKt__Builders_commonKt.launch$default(sportChartDataViewModel.mScope, fw8.a.c("SportChartVM"), null, new SportChartDataViewModel$queryRunningPostureList$1$1$9(sportChartDataViewModel, arrayList2.isEmpty() ? 0.0f : (float) CollectionsKt.averageOfFloat(arrayList2), null), 2, null);
                                    break;
                                } else {
                                    Object next = it.next();
                                    SportChartOriginData sportChartOriginData = (SportChartOriginData) next;
                                    if (sportChartOriginData.getState() == 0 && sportChartOriginData.getData() > 0.0f) {
                                        arrayList.add(next);
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportChartDataViewModel$queryRunningPostureList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
