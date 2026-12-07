package com.heytap.sports.record.details;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.RecordCombinedData;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.yyk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsUtils$Companion$buildChartDataList$3", f = "RecordDetailsUtils.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {AnalyticsListener.EVENT_RENDERER_READY_CHANGED}, m = "invokeSuspend", n = {"$this$withContext", "$this$forEach$iv", "element$iv", "chartType", "jhKey", "useZeroValue", "checkValue", "$i$f$forEach", "$i$a$-forEach-RecordDetailsUtils$Companion$buildChartDataList$3$1"}, s = {"L$0", "L$1", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nRecordDetailsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsUtils.kt\ncom/heytap/sports/record/details/RecordDetailsUtils$Companion$buildChartDataList$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1124:1\n1869#2:1125\n1870#2:1127\n1#3:1126\n*S KotlinDebug\n*F\n+ 1 RecordDetailsUtils.kt\ncom/heytap/sports/record/details/RecordDetailsUtils$Companion$buildChartDataList$3\n*L\n863#1:1125\n863#1:1127\n*E\n"})
/* loaded from: classes7.dex */
public final class RecordDetailsUtils$Companion$buildChartDataList$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<RecordCombinedData> $chartDataList;
    final /* synthetic */ Map<String, List<SportChartOriginData>> $map;
    final /* synthetic */ OneTimeSport $oneTimeSport;
    final /* synthetic */ SportMetaData $sportMetaData;
    final /* synthetic */ ArrayList<String> $typeList;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecordDetailsUtils$Companion$buildChartDataList$3(ArrayList<String> arrayList, SportMetaData sportMetaData, OneTimeSport oneTimeSport, Map<String, ? extends List<SportChartOriginData>> map, List<RecordCombinedData> list, Continuation<? super RecordDetailsUtils$Companion$buildChartDataList$3> continuation) {
        super(2, continuation);
        this.$typeList = arrayList;
        this.$sportMetaData = sportMetaData;
        this.$oneTimeSport = oneTimeSport;
        this.$map = map;
        this.$chartDataList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$0(float f) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$1(float f) {
        return Math.min(Math.max(f, 40.0f), 220.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$11(float f) {
        float f2 = f / 10.0f;
        if (f2 < -422.0f) {
            return -422.0f;
        }
        return Math.min(f2, 8848.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$12(float f) {
        float f2 = 0;
        if (f < f2) {
            return f2;
        }
        float f3 = 96;
        return f > f3 ? f3 : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$13(float f) {
        if (f > 200.0f) {
            return 200.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$4(OneTimeSport oneTimeSport, float f) {
        return oneTimeSport.getSportMode() == 705 ? new BigDecimal(yyk.k(f)).setScale(1, RoundingMode.DOWN).floatValue() : new BigDecimal(yyk.l(f)).setScale(1, RoundingMode.DOWN).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$5(float f) {
        return RangesKt.coerceAtMost(f, 400.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$6(float f) {
        if (f < 120.0f) {
            return -120.0f;
        }
        if (f >= 3000.0f) {
            return -3000.0f;
        }
        return f * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$7(float f) {
        if (fwk.L()) {
            if (f < 35.0f) {
                return -35.0f;
            }
            if (f >= 540.0f) {
                return -540.0f;
            }
        } else {
            if (f < 40.0f) {
                return -40.0f;
            }
            if (f >= 600.0f) {
                return -600.0f;
            }
        }
        return f * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$8(float f) {
        if (f > 300.0f) {
            return 300.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$15$lambda$9(float f) {
        return Math.min(Math.max(f, 0.0f), 300.0f);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecordDetailsUtils$Companion$buildChartDataList$3 recordDetailsUtils$Companion$buildChartDataList$3 = new RecordDetailsUtils$Companion$buildChartDataList$3(this.$typeList, this.$sportMetaData, this.$oneTimeSport, this.$map, this.$chartDataList, continuation);
        recordDetailsUtils$Companion$buildChartDataList$3.L$0 = obj;
        return recordDetailsUtils$Companion$buildChartDataList$3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0211  */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.heytap.sports.record.details.a] */
    /* JADX WARN: Type inference failed for: r7v10, types: [T, com.heytap.sports.record.details.h] */
    /* JADX WARN: Type inference failed for: r7v12, types: [T, com.heytap.sports.record.details.b] */
    /* JADX WARN: Type inference failed for: r7v18, types: [T, com.heytap.sports.record.details.k] */
    /* JADX WARN: Type inference failed for: r7v20, types: [T, com.heytap.sports.record.details.g] */
    /* JADX WARN: Type inference failed for: r7v23, types: [T, com.heytap.sports.record.details.f] */
    /* JADX WARN: Type inference failed for: r7v25, types: [T, com.heytap.sports.record.details.d] */
    /* JADX WARN: Type inference failed for: r7v28, types: [T, com.heytap.sports.record.details.e] */
    /* JADX WARN: Type inference failed for: r7v32, types: [T, com.heytap.sports.record.details.c] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, com.heytap.sports.record.details.i] */
    /* JADX WARN: Type inference failed for: r8v8, types: [T, com.heytap.sports.record.details.j] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01fb -> B:68:0x01fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0207 -> B:73:0x020d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SportMetaData sportMetaData;
        Object obj2;
        final OneTimeSport oneTimeSport;
        Map<String, List<SportChartOriginData>> map;
        List<RecordCombinedData> list;
        Iterator it;
        int i;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<String> arrayList = this.$typeList;
            sportMetaData = this.$sportMetaData;
            OneTimeSport oneTimeSport2 = this.$oneTimeSport;
            obj2 = arrayList;
            oneTimeSport = oneTimeSport2;
            map = this.$map;
            list = this.$chartDataList;
            it = arrayList.iterator();
            i = 0;
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            Iterator it2 = (Iterator) this.L$6;
            list = (List) this.L$5;
            Map<String, List<SportChartOriginData>> map2 = (Map) this.L$4;
            OneTimeSport oneTimeSport3 = (OneTimeSport) this.L$3;
            SportMetaData sportMetaData2 = (SportMetaData) this.L$2;
            Object obj3 = (Iterable) this.L$1;
            ResultKt.throwOnFailure(obj);
            oneTimeSport = oneTimeSport3;
            boolean z2 = true;
            SportMetaData sportMetaData3 = sportMetaData2;
            obj2 = obj3;
            i = i3;
            it = it2;
            Object objAwait = obj;
            RecordCombinedData recordCombinedData = (RecordCombinedData) objAwait;
            if (recordCombinedData != null) {
                list.add(recordCombinedData);
            }
            map = map2;
            sportMetaData = sportMetaData3;
            z = z2;
            if (!it.hasNext()) {
                Object next = it.next();
                String str = (String) next;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$0(((Float) obj4).floatValue()));
                    }
                };
                switch (str.hashCode()) {
                    case -2048123946:
                        if (str.equals(RecordCombinedLineChart.KEY_100M_PACE)) {
                            objectRef.element = "pace2";
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.h
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$7(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case -1759080899:
                        boolean z3 = z;
                        if (str.equals(RecordCombinedLineChart.KEY_CLIMB_SPEED)) {
                            objectRef.element = "climbSpeed";
                            booleanRef.element = z3;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$12(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case -891986215:
                        boolean z4 = z;
                        if (str.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                            objectRef.element = RecordCombinedLineChart.KEY_STRIDE;
                            booleanRef.element = z4;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.i
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$8(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case -70023844:
                        if (str.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                            objectRef.element = RecordCombinedLineChart.KEY_STEP_CADENCE;
                            booleanRef.element = true;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.j
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$9(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            String runExtra = sportMetaData.getRunExtra();
                            if (runExtra == null) {
                                runExtra = "";
                            }
                            RunExtra runExtra2 = (RunExtra) nk8.a(runExtra, RunExtra.class);
                            if (v56.a.a(oneTimeSport.getDeviceType()) && runExtra2 != null && runExtra2.getBarometerStatus() == 0) {
                                objectRef.element = "elevation";
                                booleanRef.element = true;
                                objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.k
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$11(((Float) obj4).floatValue()));
                                    }
                                };
                                break;
                            }
                        }
                        break;
                    case 3432979:
                        if (str.equals(RecordCombinedLineChart.KEY_PACE)) {
                            objectRef.element = RecordCombinedLineChart.KEY_PACE;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$6(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case 109641799:
                        if (str.equals(RecordCombinedLineChart.KEY_SPEED)) {
                            objectRef.element = RecordCombinedLineChart.KEY_PACE;
                            booleanRef.element = z;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$5(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case 200416838:
                        if (str.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                            objectRef.element = RecordCombinedLineChart.KEY_HEART_RATE;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$1(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case 1130304918:
                        if (str.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                            objectRef.element = RecordCombinedLineChart.KEY_PACE;
                            booleanRef.element = z;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$4(oneTimeSport, ((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                    case 1931377695:
                        if (str.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                            objectRef.element = "strokeFreq";
                            booleanRef.element = z;
                            objectRef2.element = new Function1() { // from class: com.heytap.sports.record.details.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    return Float.valueOf(RecordDetailsUtils$Companion$buildChartDataList$3.invokeSuspend$lambda$15$lambda$13(((Float) obj4).floatValue()));
                                }
                            };
                            break;
                        }
                        break;
                }
                if (objectRef.element != 0) {
                    Map<String, List<SportChartOriginData>> map3 = map;
                    sportMetaData3 = sportMetaData;
                    List<RecordCombinedData> list2 = list;
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecordDetailsUtils$Companion$buildChartDataList$3$1$11(objectRef, oneTimeSport, booleanRef, str, map, objectRef2, null), 3, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                    this.L$2 = sportMetaData3;
                    this.L$3 = oneTimeSport;
                    this.L$4 = map3;
                    this.L$5 = list2;
                    this.L$6 = it;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(objectRef);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(objectRef2);
                    this.I$0 = i;
                    this.I$1 = 0;
                    z2 = true;
                    this.label = 1;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map2 = map3;
                    list = list2;
                    RecordCombinedData recordCombinedData2 = (RecordCombinedData) objAwait;
                    if (recordCombinedData2 != null) {
                    }
                    map = map2;
                    sportMetaData = sportMetaData3;
                    z = z2;
                    if (!it.hasNext()) {
                        return Unit.INSTANCE;
                    }
                } else {
                    sportMetaData3 = sportMetaData;
                    z2 = true;
                    sportMetaData = sportMetaData3;
                    z = z2;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecordDetailsUtils$Companion$buildChartDataList$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
