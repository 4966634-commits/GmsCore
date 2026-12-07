package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineDailyActivity;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.ejm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hhn;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ-\u0010 \u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bH\u0002¢\u0006\u0004\b \u0010\u001eJ-\u0010!\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001bH\u0002¢\u0006\u0004\b!\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J+\u0010'\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b'\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010)H\u0082@¢\u0006\u0004\b*\u0010\u0006J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b+\u0010\u0006J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b,\u0010\u0006J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0082@¢\u0006\u0004\b-\u0010\u0006¨\u0006."}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineDailyActivity;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/SportDataDetail;", "dayDetailList", "Lcom/heytap/databaseengine/model/SportRecord;", "sportRecords", "", "Lcom/oplus/aiunit/vision/hhn;", "nodes", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "startTime", "endTime", "", "continuousSteps", TtmlNode.TAG_P, "(JJI)Lcom/oplus/aiunit/vision/hhn;", "", "percent", "Lkotlin/Function0;", "onClick", "t", "(JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/hhn;", "o", "v", CmcdData.STREAMING_FORMAT_SS, "detailTime", "statTime", "u", "(JJ)J", "excludeSportStepList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/util/List;)V", "Lcom/heytap/databaseengine/model/SportDataStat;", "x", "w", "r", "n", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineDailyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDailyActivity.kt\ncom/heytap/health/homev4/cards/timeline/TimelineDailyActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,569:1\n2746#2,3:570\n*S KotlinDebug\n*F\n+ 1 TimelineDailyActivity.kt\ncom/heytap/health/homev4/cards/timeline/TimelineDailyActivity\n*L\n344#1:570,3\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineDailyActivity extends c {
    public static final Unit q() {
        u1.c().a("/step/StepHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        return CoroutineScopeKt.coroutineScope(new TimelineDailyActivity$fetchData$2(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(List<? extends SportDataDetail> excludeSportStepList, List<hhn> nodes) {
        int i;
        int i2;
        int i3;
        int i4;
        ContinuousStepConfig continuousStepConfigC = ejm.a.c();
        f2b.o("TimelineDailyActivity", "continuous step config=" + continuousStepConfigC);
        int stepsAMinLeast = continuousStepConfigC.getStepsAMinLeast();
        int stepsTotalLeast = continuousStepConfigC.getStepsTotalLeast();
        int startMin = continuousStepConfigC.getStartMin();
        int i5 = 60000;
        int endMin = continuousStepConfigC.getEndMin() * 60000;
        int lastIndex = CollectionsKt.getLastIndex(excludeSportStepList);
        SportDataDetail sportDataDetail = null;
        int i6 = 0;
        int steps = 0;
        SportDataDetail sportDataDetail2 = null;
        while (-1 < lastIndex) {
            SportDataDetail sportDataDetail3 = excludeSportStepList.get(lastIndex);
            if (lastIndex < CollectionsKt.getLastIndex(excludeSportStepList)) {
                if (sportDataDetail3.getSteps() > stepsAMinLeast) {
                    if (sportDataDetail3.getStartTimestamp() - (sportDataDetail != null ? sportDataDetail.getStartTimestamp() : 0L) <= 60000) {
                        i6++;
                        int steps2 = steps + sportDataDetail3.getSteps();
                        if (i6 < startMin || lastIndex != 0) {
                            i = i5;
                            i2 = lastIndex;
                        } else {
                            i = i5;
                            i2 = lastIndex;
                            if (System.currentTimeMillis() - sportDataDetail3.getStartTimestamp() >= endMin + i5 && steps2 > stepsTotalLeast) {
                                i4 = steps2;
                                nodes.add(p(sportDataDetail2 != null ? sportDataDetail2.getStartTimestamp() : 0L, sportDataDetail3.getEndTimestamp() - 1, i4));
                            }
                            sportDataDetail = sportDataDetail3;
                            steps = i4;
                        }
                        i4 = steps2;
                        sportDataDetail = sportDataDetail3;
                        steps = i4;
                    } else {
                        i = i5;
                        i2 = lastIndex;
                        if (sportDataDetail != null && sportDataDetail3.getStartTimestamp() - sportDataDetail.getStartTimestamp() > endMin) {
                            if (i6 >= startMin && steps > stepsTotalLeast) {
                                nodes.add(p(sportDataDetail2 != null ? sportDataDetail2.getStartTimestamp() : 0L, sportDataDetail.getEndTimestamp() - 1, steps));
                            }
                            if (sportDataDetail3.getSteps() > stepsAMinLeast) {
                                steps = sportDataDetail3.getSteps();
                                sportDataDetail = sportDataDetail3;
                                sportDataDetail2 = sportDataDetail;
                                i6 = 1;
                            }
                            i6 = 0;
                            steps = 0;
                            sportDataDetail2 = null;
                        } else if (i6 >= startMin) {
                            if (sportDataDetail3.getSteps() > stepsAMinLeast) {
                                i6++;
                                steps += sportDataDetail3.getSteps();
                                sportDataDetail = sportDataDetail3;
                            }
                            if (i2 != 0 || sportDataDetail == null || System.currentTimeMillis() - sportDataDetail.getStartTimestamp() < endMin + i || steps <= stepsTotalLeast) {
                                i3 = steps;
                            } else {
                                i3 = steps;
                                nodes.add(p(sportDataDetail2 != null ? sportDataDetail2.getStartTimestamp() : 0L, sportDataDetail.getEndTimestamp() - 1, i3));
                            }
                            steps = i3;
                        } else {
                            if (sportDataDetail3.getSteps() > stepsAMinLeast) {
                                steps = sportDataDetail3.getSteps();
                                sportDataDetail = sportDataDetail3;
                                sportDataDetail2 = sportDataDetail;
                                i6 = 1;
                            }
                            i6 = 0;
                            steps = 0;
                            sportDataDetail2 = null;
                        }
                    }
                }
            } else {
                i = i5;
                i2 = lastIndex;
                if (sportDataDetail3.getSteps() > stepsAMinLeast) {
                    steps = sportDataDetail3.getSteps();
                    sportDataDetail = sportDataDetail3;
                    sportDataDetail2 = sportDataDetail;
                    i6 = 1;
                }
            }
            lastIndex = i2 - 1;
            i5 = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[LOOP:1: B:6:0x002a->B:30:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083 A[EDGE_INSN: B:41:0x0083->B:26:0x0083 BREAK  A[LOOP:1: B:6:0x002a->B:30:0x008f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(@NotNull List<? extends SportDataDetail> dayDetailList, @NotNull List<? extends SportRecord> sportRecords, @NotNull List<hhn> nodes) {
        Intrinsics.checkNotNullParameter(dayDetailList, "dayDetailList");
        Intrinsics.checkNotNullParameter(sportRecords, "sportRecords");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < dayDetailList.size()) {
            SportDataDetail sportDataDetail = dayDetailList.get(i);
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                List<? extends SportRecord> list = sportRecords;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList2.add(sportDataDetail);
                    i++;
                    if (i < dayDetailList.size()) {
                    }
                } else {
                    for (SportRecord sportRecord : list) {
                        long startTime = sportRecord.getStartTime();
                        long endTime = sportRecord.getEndTime();
                        SportDataDetail sportDataDetail2 = sportDataDetail;
                        long startTimestamp = sportDataDetail2.getStartTimestamp();
                        if (startTime <= startTimestamp && startTimestamp <= endTime) {
                            break;
                        }
                        long startTime2 = sportRecord.getStartTime();
                        long endTime2 = sportRecord.getEndTime();
                        long endTimestamp = sportDataDetail2.getEndTimestamp();
                        if (startTime2 <= endTimestamp && endTimestamp <= endTime2) {
                            break;
                        }
                    }
                    arrayList2.add(sportDataDetail);
                    i++;
                    if (i < dayDetailList.size()) {
                        break;
                    } else {
                        sportDataDetail = dayDetailList.get(i);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(arrayList2);
            }
            i++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l((List) it.next(), nodes);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Continuation<? super List<? extends SportRecord>> continuation) {
        TimelineDailyActivity$fetchSportRecords$1 timelineDailyActivity$fetchSportRecords$1;
        if (continuation instanceof TimelineDailyActivity$fetchSportRecords$1) {
            timelineDailyActivity$fetchSportRecords$1 = (TimelineDailyActivity$fetchSportRecords$1) continuation;
            int i = timelineDailyActivity$fetchSportRecords$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineDailyActivity$fetchSportRecords$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineDailyActivity$fetchSportRecords$1 = new TimelineDailyActivity$fetchSportRecords$1(this, continuation);
            }
        }
        Object objC = timelineDailyActivity$fetchSportRecords$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineDailyActivity$fetchSportRecords$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1003);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineDailyActivity$fetchSportRecords$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineDailyActivity$fetchSportRecords$1.J$0 = jCurrentTimeMillis;
            timelineDailyActivity$fetchSportRecords$1.J$1 = jD;
            timelineDailyActivity$fetchSportRecords$1.label = 1;
            objC = qeh.c(sportHealthData, timelineDailyActivity$fetchSportRecords$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportRecord>");
        return listB;
    }

    public final hhn o(long startTime, String percent, Function0<Unit> onClick) {
        ce5 ce5Var = new ce5(NodeType.CONSUMPTION, startTime, 0L, 4, null);
        ce5Var.v(R$drawable.home_timeline_consumption);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_tl_consumption_goal), Arrays.copyOf(new Object[]{percent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        ce5Var.w(onClick);
        return ce5Var;
    }

    public final hhn p(long startTime, long endTime, int continuousSteps) {
        ce5 ce5Var = new ce5(NodeType.CONTINUOUS_STEP, startTime, endTime);
        ce5Var.v(R$drawable.home_timeline_continuous_step);
        ce5Var.u(R$drawable.home_timeline_step_bg);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_tl_continuous_step), Arrays.copyOf(new Object[]{Integer.valueOf(continuousSteps)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        ce5Var.w(new Function0() { // from class: com.oplus.aiunit.vision.tgn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineDailyActivity.q();
            }
        });
        return ce5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(Continuation<? super List<? extends SportDataDetail>> continuation) {
        TimelineDailyActivity$getMoveAboutDetails$1 timelineDailyActivity$getMoveAboutDetails$1;
        if (continuation instanceof TimelineDailyActivity$getMoveAboutDetails$1) {
            timelineDailyActivity$getMoveAboutDetails$1 = (TimelineDailyActivity$getMoveAboutDetails$1) continuation;
            int i = timelineDailyActivity$getMoveAboutDetails$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineDailyActivity$getMoveAboutDetails$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineDailyActivity$getMoveAboutDetails$1 = new TimelineDailyActivity$getMoveAboutDetails$1(this, continuation);
            }
        }
        Object objC = timelineDailyActivity$getMoveAboutDetails$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineDailyActivity$getMoveAboutDetails$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            dataReadOption.setDataTable(1001);
            dataReadOption.setGroupUnitType(3);
            dataReadOption.setReadSportMode(-3);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineDailyActivity$getMoveAboutDetails$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineDailyActivity$getMoveAboutDetails$1.J$0 = jCurrentTimeMillis;
            timelineDailyActivity$getMoveAboutDetails$1.J$1 = jD;
            timelineDailyActivity$getMoveAboutDetails$1.J$2 = jC;
            timelineDailyActivity$getMoveAboutDetails$1.label = 1;
            objC = qeh.c(sportHealthData, timelineDailyActivity$getMoveAboutDetails$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportDataDetail>");
        return listB;
    }

    public final hhn s(long startTime, String percent, Function0<Unit> onClick) {
        ce5 ce5Var = new ce5(NodeType.MOVE_ABOUT, startTime, 0L, 4, null);
        ce5Var.v(R$drawable.home_timeline_moveabout);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_tl_moveabout_goal), Arrays.copyOf(new Object[]{percent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        ce5Var.w(onClick);
        return ce5Var;
    }

    public final hhn t(long startTime, String percent, Function0<Unit> onClick) {
        ce5 ce5Var = new ce5(NodeType.STEP, startTime, 0L, 4, null);
        ce5Var.v(R$drawable.home_timeline_step);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_tl_step_goal), Arrays.copyOf(new Object[]{percent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        ce5Var.w(onClick);
        return ce5Var;
    }

    public final long u(long detailTime, long statTime) {
        if (detailTime > 0 && statTime > 0) {
            return Math.min(detailTime, statTime);
        }
        if (detailTime > 0) {
            return detailTime;
        }
        if (statTime > 0) {
            return statTime;
        }
        return 0L;
    }

    public final hhn v(long startTime, String percent, Function0<Unit> onClick) {
        ce5 ce5Var = new ce5(NodeType.WORKOUT, startTime, 0L, 4, null);
        ce5Var.v(R$drawable.home_timeline_workout);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_tl_workout_goal), Arrays.copyOf(new Object[]{percent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        ce5Var.w(onClick);
        return ce5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(Continuation<? super List<? extends SportDataDetail>> continuation) {
        TimelineDailyActivity$queryDayDetail$1 timelineDailyActivity$queryDayDetail$1;
        if (continuation instanceof TimelineDailyActivity$queryDayDetail$1) {
            timelineDailyActivity$queryDayDetail$1 = (TimelineDailyActivity$queryDayDetail$1) continuation;
            int i = timelineDailyActivity$queryDayDetail$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineDailyActivity$queryDayDetail$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineDailyActivity$queryDayDetail$1 = new TimelineDailyActivity$queryDayDetail$1(this, continuation);
            }
        }
        Object objC = timelineDailyActivity$queryDayDetail$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineDailyActivity$queryDayDetail$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("TimelineDailyActivity", "queryDayDetail start");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setDataTable(1001);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineDailyActivity$queryDayDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineDailyActivity$queryDayDetail$1.J$0 = jCurrentTimeMillis;
            timelineDailyActivity$queryDayDetail$1.J$1 = jD;
            timelineDailyActivity$queryDayDetail$1.label = 1;
            objC = qeh.c(sportHealthData, timelineDailyActivity$queryDayDetail$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        f2b.o("TimelineDailyActivity", "queryDayDetail end");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportDataDetail>");
        return listB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(Continuation<? super SportDataStat> continuation) {
        TimelineDailyActivity$queryDayStat$1 timelineDailyActivity$queryDayStat$1;
        if (continuation instanceof TimelineDailyActivity$queryDayStat$1) {
            timelineDailyActivity$queryDayStat$1 = (TimelineDailyActivity$queryDayStat$1) continuation;
            int i = timelineDailyActivity$queryDayStat$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineDailyActivity$queryDayStat$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineDailyActivity$queryDayStat$1 = new TimelineDailyActivity$queryDayStat$1(this, continuation);
            }
        }
        Object objC = timelineDailyActivity$queryDayStat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineDailyActivity$queryDayStat$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("TimelineDailyActivity", "queryDayStat start");
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            dataReadOption.setDataTable(1002);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setAggregateType(108);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineDailyActivity$queryDayStat$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineDailyActivity$queryDayStat$1.J$0 = jCurrentTimeMillis;
            timelineDailyActivity$queryDayStat$1.J$1 = jD;
            timelineDailyActivity$queryDayStat$1.J$2 = jC;
            timelineDailyActivity$queryDayStat$1.label = 1;
            objC = qeh.c(sportHealthData, timelineDailyActivity$queryDayStat$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        f2b.o("TimelineDailyActivity", "queryDayStat end");
        if (listB.isEmpty()) {
            return null;
        }
        Object obj = listB.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.SportDataStat");
        return (SportDataStat) obj;
    }
}
