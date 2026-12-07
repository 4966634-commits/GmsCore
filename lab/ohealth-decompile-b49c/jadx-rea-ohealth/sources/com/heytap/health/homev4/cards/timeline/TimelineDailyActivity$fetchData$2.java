package com.heytap.health.homev4.cards.timeline;

import android.text.format.DateUtils;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.WorkoutMinuteData;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.cgl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hhn;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.ot4;
import com.oplus.aiunit.vision.phn;
import com.oplus.aiunit.vision.pvk;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ugn;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ugn;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineDailyActivity$fetchData$2", f = "TimelineDailyActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {49, 50, 51, 52}, m = "invokeSuspend", n = {"$this$coroutineScope", "nodes", "tags", "dayStatAsync", "dayDetailAsync", "sportDataStatMoveAboutListAsync", "sportRecordListAsync", "$this$coroutineScope", "nodes", "tags", "dayStatAsync", "dayDetailAsync", "sportDataStatMoveAboutListAsync", "sportRecordListAsync", "dayStat", "$this$coroutineScope", "nodes", "tags", "dayStatAsync", "dayDetailAsync", "sportDataStatMoveAboutListAsync", "sportRecordListAsync", "dayStat", "tempDayDetailList", "$this$coroutineScope", "nodes", "tags", "dayStatAsync", "dayDetailAsync", "sportDataStatMoveAboutListAsync", "sportRecordListAsync", "dayStat", "tempDayDetailList", "sportDataStatMoveAboutList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
@SourceDebugExtension({"SMAP\nTimelineDailyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDailyActivity.kt\ncom/heytap/health/homev4/cards/timeline/TimelineDailyActivity$fetchData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n774#2:570\n865#2,2:571\n1011#2,2:573\n1#3:575\n*S KotlinDebug\n*F\n+ 1 TimelineDailyActivity.kt\ncom/heytap/health/homev4/cards/timeline/TimelineDailyActivity$fetchData$2\n*L\n58#1:570\n58#1:571,2\n197#1:573,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineDailyActivity$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimelineData>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ TimelineDailyActivity this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TimelineDailyActivity.kt\ncom/heytap/health/homev4/cards/timeline/TimelineDailyActivity$fetchData$2\n*L\n1#1,328:1\n197#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((WorkoutMinuteData) t).getStartTime()), Long.valueOf(((WorkoutMinuteData) t2).getStartTime()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineDailyActivity$fetchData$2(TimelineDailyActivity timelineDailyActivity, Continuation<? super TimelineDailyActivity$fetchData$2> continuation) {
        super(2, continuation);
        this.this$0 = timelineDailyActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1() {
        u1.c().a("/daily/DailyActivityDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimelineDailyActivity$fetchData$2 timelineDailyActivity$fetchData$2 = new TimelineDailyActivity$fetchData$2(this.this$0, continuation);
        timelineDailyActivity$fetchData$2.L$0 = obj;
        return timelineDailyActivity$fetchData$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x056f A[LOOP:3: B:161:0x0569->B:163:0x056f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x067b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object objAwait;
        List<hhn> list;
        List list2;
        Deferred deferred;
        Deferred deferred2;
        Object objAwait2;
        Deferred deferred3;
        SportDataStat sportDataStat;
        Deferred deferred4;
        Deferred deferred5;
        Object objAwait3;
        SportDataStat sportDataStat2;
        List list3;
        Deferred deferred6;
        List<hhn> list4;
        List list5;
        Deferred deferred7;
        List list6;
        Object objAwait4;
        List<hhn> list7;
        ArrayList arrayList;
        long j;
        long j2;
        long j3;
        long jU;
        int i;
        long j4;
        long jMax;
        List<String> listA;
        String str;
        int i2;
        ArrayList arrayList2;
        long j5;
        long j6;
        ArrayList<WorkoutMinuteData> arrayList3;
        long jU2;
        long jU3;
        int i3;
        Iterator it;
        Iterator it2;
        List list8;
        boolean z;
        long j7;
        int i4;
        long trainedDuration;
        long j8;
        int i5;
        long j9;
        long j10;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("TimelineDailyActivity", "start get TimelineDailyActivity data");
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineDailyActivity$fetchData$2$dayStatAsync$1(this.this$0, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineDailyActivity$fetchData$2$dayDetailAsync$1(this.this$0, null), 3, null);
            Deferred deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineDailyActivity$fetchData$2$sportDataStatMoveAboutListAsync$1(this.this$0, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineDailyActivity$fetchData$2$sportRecordListAsync$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = arrayList4;
            this.L$2 = arrayList5;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default3);
            this.L$4 = deferredAsync$default;
            this.L$5 = deferredAsync$default4;
            this.L$6 = deferredAsync$default2;
            this.label = 1;
            objAwait = deferredAsync$default3.await(this);
            if (objAwait != coroutine_suspended) {
                list = arrayList4;
                list2 = arrayList5;
                deferred = deferredAsync$default3;
                deferred2 = deferredAsync$default4;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                sportDataStat = (SportDataStat) this.L$7;
                Deferred deferred8 = (Deferred) this.L$6;
                Deferred deferred9 = (Deferred) this.L$5;
                Deferred deferred10 = (Deferred) this.L$4;
                Deferred deferred11 = (Deferred) this.L$3;
                list2 = (List) this.L$2;
                list = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferredAsync$default = deferred10;
                deferred4 = deferred9;
                deferred3 = deferred8;
                deferred5 = deferred11;
                objAwait2 = obj;
                List list9 = (List) objAwait2;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = list;
                this.L$2 = list2;
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred5);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred4);
                this.L$6 = deferred3;
                this.L$7 = sportDataStat;
                this.L$8 = list9;
                this.label = 3;
                objAwait3 = deferred4.await(this);
                if (objAwait3 != coroutine_suspended) {
                    Deferred deferred12 = deferred5;
                    sportDataStat2 = sportDataStat;
                    list3 = list9;
                    deferred6 = deferred4;
                    list4 = list;
                    list5 = list2;
                    deferred7 = deferred12;
                    list6 = (List) objAwait3;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred7);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(deferred3);
                    this.L$7 = sportDataStat2;
                    this.L$8 = list3;
                    this.L$9 = list6;
                    this.label = 4;
                    objAwait4 = deferred3.await(this);
                    if (objAwait4 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i6 == 3) {
                list3 = (List) this.L$8;
                sportDataStat2 = (SportDataStat) this.L$7;
                deferred3 = (Deferred) this.L$6;
                Deferred deferred13 = (Deferred) this.L$5;
                Deferred deferred14 = (Deferred) this.L$4;
                deferred7 = (Deferred) this.L$3;
                list5 = (List) this.L$2;
                List<hhn> list10 = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferredAsync$default = deferred14;
                deferred6 = deferred13;
                list4 = list10;
                objAwait3 = obj;
                list6 = (List) objAwait3;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = list4;
                this.L$2 = list5;
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$7 = sportDataStat2;
                this.L$8 = list3;
                this.L$9 = list6;
                this.label = 4;
                objAwait4 = deferred3.await(this);
                if (objAwait4 != coroutine_suspended) {
                    list7 = list4;
                    List<? extends SportRecord> list11 = (List) objAwait4;
                    f2b.o("TimelineDailyActivity", "daily nodes async finish");
                    if (sportDataStat2 != null) {
                    }
                }
                return coroutine_suspended;
            }
            if (i6 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list12 = (List) this.L$9;
            List list13 = (List) this.L$8;
            SportDataStat sportDataStat3 = (SportDataStat) this.L$7;
            List list14 = (List) this.L$2;
            list7 = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            list6 = list12;
            list5 = list14;
            sportDataStat2 = sportDataStat3;
            list3 = list13;
            objAwait4 = obj;
            List<? extends SportRecord> list112 = (List) objAwait4;
            f2b.o("TimelineDailyActivity", "daily nodes async finish");
            if (sportDataStat2 != null) {
                f2b.v("TimelineDailyActivity", "stat data is empty.");
                return new TimelineData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : list3) {
                if (((SportDataDetail) obj2).getDisplay() == 1) {
                    arrayList6.add(obj2);
                }
            }
            f2b.o("TimelineDailyActivity", "dayDetail.size=" + arrayList6.size() + ", sportDataList.size=" + list6.size());
            if (arrayList6.isEmpty()) {
                f2b.v("TimelineDailyActivity", "detail data is empty.");
            }
            int currentDayStepsGoal = sportDataStat2.getCurrentDayStepsGoal();
            double d = currentDayStepsGoal / 2.0d;
            int currentDayCaloriesGoal = sportDataStat2.getCurrentDayCaloriesGoal();
            String str2 = "TimelineDailyActivity";
            double d2 = currentDayCaloriesGoal / 2.0d;
            long currentDayWorkoutGoal = sportDataStat2.getCurrentDayWorkoutGoal();
            int i7 = currentDayCaloriesGoal;
            double d3 = currentDayWorkoutGoal / 2.0d;
            ArrayList arrayList7 = new ArrayList();
            SportDataStat sportDataStat4 = sportDataStat2;
            Function0<Unit> function0 = new Function0() { // from class: com.heytap.health.homev4.cards.timeline.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimelineDailyActivity$fetchData$2.invokeSuspend$lambda$1();
                }
            };
            int lastIndex = CollectionsKt.getLastIndex(arrayList6);
            List list15 = list5;
            List list16 = list6;
            long startTimestamp = 0;
            long startTimestamp2 = 0;
            long startTimestamp3 = 0;
            long j11 = 0;
            int i8 = 0;
            long j12 = 0;
            while (-1 < lastIndex) {
                SportDataDetail sportDataDetail = (SportDataDetail) arrayList6.get(lastIndex);
                int i9 = lastIndex;
                int steps = i8 + sportDataDetail.getSteps();
                long j13 = j11;
                if (steps >= d && startTimestamp == 0) {
                    startTimestamp = sportDataDetail.getStartTimestamp();
                }
                if (steps >= currentDayStepsGoal && startTimestamp2 == 0) {
                    startTimestamp2 = sportDataDetail.getStartTimestamp();
                }
                long calories = j12 + sportDataDetail.getCalories();
                long j14 = startTimestamp;
                if (calories < d2 || startTimestamp3 != 0) {
                    i5 = i7;
                    j9 = startTimestamp2;
                } else {
                    startTimestamp3 = sportDataDetail.getStartTimestamp();
                    j9 = startTimestamp2;
                    i5 = i7;
                }
                long startTimestamp4 = (calories < ((long) i5) || j13 != 0) ? j13 : sportDataDetail.getStartTimestamp();
                if (sportDataDetail.getWorkout() > 0) {
                    i7 = i5;
                    j10 = startTimestamp4;
                    arrayList7.add(new WorkoutMinuteData(sportDataDetail.getStartTimestamp(), sportDataDetail.getTimestamp(), sportDataDetail.getWorkout() * 60000));
                } else {
                    i7 = i5;
                    j10 = startTimestamp4;
                }
                startTimestamp = j14;
                startTimestamp2 = j9;
                i8 = steps;
                lastIndex = i9 - 1;
                j12 = calories;
                j11 = j10;
            }
            int i10 = i7;
            long j15 = j11;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = ((double) sportDataStat4.getTotalSteps()) >= d ? jCurrentTimeMillis : 0L;
            long j17 = sportDataStat4.getTotalSteps() >= currentDayStepsGoal ? jCurrentTimeMillis : 0L;
            List<String> listB = phn.a.b();
            long j18 = j16;
            if (listB.size() == 3) {
                try {
                    if (Integer.parseInt(listB.get(0)) == sportDataStat4.getCurrentDayStepsGoal()) {
                        j8 = Long.parseLong(listB.get(1));
                        if (!DateUtils.isToday(j8)) {
                            j8 = j18;
                        }
                        try {
                            long j19 = Long.parseLong(listB.get(2));
                            arrayList = arrayList7;
                            j = startTimestamp3;
                            j3 = j8;
                            j2 = DateUtils.isToday(j19) ? j19 : j17;
                        } catch (NumberFormatException e) {
                            e = e;
                            j18 = j8;
                            f2b.h(str2, "get statStepValues error", e);
                            arrayList = arrayList7;
                            j = startTimestamp3;
                            j2 = j17;
                            j3 = j18;
                            jU = this.this$0.u(startTimestamp, j3);
                            if (jU > 0) {
                            }
                            long jU4 = this.this$0.u(startTimestamp2, j2);
                            i = (jU4 > 0L ? 1 : (jU4 == 0L ? 0 : -1));
                            if (i <= 0) {
                            }
                            phn phnVar = phn.a;
                            phnVar.f(currentDayStepsGoal, j4, j2);
                            long j20 = ((double) sportDataStat4.getTotalCalories()) < d2 ? jCurrentTimeMillis : 0L;
                            if (sportDataStat4.getTotalCalories() < i10) {
                            }
                            listA = phnVar.a();
                            if (listA.size() != 3) {
                            }
                            str = str2;
                            i2 = i10;
                            arrayList2 = arrayList;
                            j5 = j20;
                            j6 = jCurrentTimeMillis;
                            arrayList3 = arrayList2;
                            String str3 = str;
                            jU2 = this.this$0.u(j, j5);
                            if (jU2 > 0) {
                            }
                            jU3 = this.this$0.u(j15, j6);
                            if (jU3 > 0) {
                            }
                            phn.a.e(i2, j5, j6);
                            f2b.c(str3, "sportRecords1 -> " + list112);
                            while (r0.hasNext()) {
                            }
                            i3 = i;
                            if (arrayList3.size() > 1) {
                            }
                            f2b.c(str3, "workoutList -> " + arrayList3);
                            it = arrayList3.iterator();
                            long workout = 0L;
                            while (it.hasNext()) {
                            }
                            f2b.c(str3, "sum workoutList=" + workout + "ms");
                            long j21 = 0L;
                            boolean z2 = false;
                            boolean z3 = false;
                            while (r0.hasNext()) {
                            }
                            if (list16.isEmpty()) {
                            }
                            int currentDayMoveAboutTimesGoal = sportDataStat4.getCurrentDayMoveAboutTimesGoal();
                            double d4 = currentDayMoveAboutTimesGoal / 2.0d;
                            it2 = list16.iterator();
                            boolean z4 = false;
                            boolean z5 = false;
                            int i11 = 0;
                            while (it2.hasNext()) {
                            }
                            boolean z6 = z3;
                            if (i3 > 0) {
                            }
                            this.this$0.m(arrayList6, list112, list7);
                            if (sportDataStat4.getTotalSteps() < 15000) {
                            }
                            if (i3 <= 0) {
                            }
                            f2b.c(str3, "dailyActivity nodes result > " + list7);
                            f2b.c(str3, "dailyActivity tags result > " + list8);
                            return new TimelineData(list7, list8);
                        }
                    }
                    arrayList = arrayList7;
                    j = startTimestamp3;
                    str2 = str2;
                } catch (NumberFormatException e2) {
                    e = e2;
                    j8 = j18;
                }
                j2 = j17;
                j3 = j18;
            } else {
                arrayList = arrayList7;
                j = startTimestamp3;
                str2 = str2;
                j2 = j17;
                j3 = j18;
            }
            jU = this.this$0.u(startTimestamp, j3);
            if (jU > 0) {
                list7.add(this.this$0.t(jU, "50%", function0));
            }
            long jU42 = this.this$0.u(startTimestamp2, j2);
            i = (jU42 > 0L ? 1 : (jU42 == 0L ? 0 : -1));
            if (i <= 0) {
                list7.add(this.this$0.t(jU42, "100%", function0));
                j4 = j3;
                jMax = Math.max(jU42, 0L);
            } else {
                j4 = j3;
                jMax = 0;
            }
            phn phnVar2 = phn.a;
            phnVar2.f(currentDayStepsGoal, j4, j2);
            long j202 = ((double) sportDataStat4.getTotalCalories()) < d2 ? jCurrentTimeMillis : 0L;
            if (sportDataStat4.getTotalCalories() < i10) {
                jCurrentTimeMillis = 0;
            }
            listA = phnVar2.a();
            if (listA.size() != 3) {
                try {
                } catch (NumberFormatException e3) {
                    str = str2;
                    f2b.h(str, "get statConsumptionValues error", e3);
                }
                if (Integer.parseInt(listA.get(0)) == sportDataStat4.getCurrentDayCaloriesGoal()) {
                    long j22 = Long.parseLong(listA.get(1));
                    if (DateUtils.isToday(j22)) {
                        j202 = j22;
                    }
                    long j23 = Long.parseLong(listA.get(2));
                    i2 = i10;
                    if (!DateUtils.isToday(j23)) {
                        arrayList2 = arrayList;
                        j5 = j202;
                        str = str2;
                        j6 = jCurrentTimeMillis;
                        arrayList3 = arrayList2;
                        String str32 = str;
                        jU2 = this.this$0.u(j, j5);
                        if (jU2 > 0) {
                        }
                        jU3 = this.this$0.u(j15, j6);
                        if (jU3 > 0) {
                        }
                        phn.a.e(i2, j5, j6);
                        f2b.c(str32, "sportRecords1 -> " + list112);
                        while (r0.hasNext()) {
                        }
                        i3 = i;
                        if (arrayList3.size() > 1) {
                        }
                        f2b.c(str32, "workoutList -> " + arrayList3);
                        it = arrayList3.iterator();
                        long workout2 = 0L;
                        while (it.hasNext()) {
                        }
                        f2b.c(str32, "sum workoutList=" + workout2 + "ms");
                        long j212 = 0L;
                        boolean z22 = false;
                        boolean z32 = false;
                        while (r0.hasNext()) {
                        }
                        if (list16.isEmpty()) {
                        }
                        int currentDayMoveAboutTimesGoal2 = sportDataStat4.getCurrentDayMoveAboutTimesGoal();
                        double d42 = currentDayMoveAboutTimesGoal2 / 2.0d;
                        it2 = list16.iterator();
                        boolean z42 = false;
                        boolean z52 = false;
                        int i112 = 0;
                        while (it2.hasNext()) {
                        }
                        boolean z62 = z32;
                        if (i3 > 0) {
                            ce5 ce5Var = new ce5(NodeType.DAILY_ACTIVITY, jMax, 0L, 4, null);
                            ce5Var.v(R$drawable.home_timeline_daily_activity);
                            ce5Var.t(w0h.j(R$string.home_tl_daily_activity_goal_all));
                            ce5Var.w(function0);
                            list7.add(ce5Var);
                        }
                        this.this$0.m(arrayList6, list112, list7);
                        if (sportDataStat4.getTotalSteps() < 15000) {
                        }
                        if (i3 <= 0) {
                            list8.add(new ot4(function0));
                        }
                        f2b.c(str32, "dailyActivity nodes result > " + list7);
                        f2b.c(str32, "dailyActivity tags result > " + list8);
                        return new TimelineData(list7, list8);
                    }
                    j5 = j202;
                    arrayList2 = arrayList;
                    j6 = j23;
                    str = str2;
                    arrayList3 = arrayList2;
                    String str322 = str;
                    jU2 = this.this$0.u(j, j5);
                    if (jU2 > 0) {
                        list7.add(this.this$0.o(jU2, "50%", function0));
                    }
                    jU3 = this.this$0.u(j15, j6);
                    if (jU3 > 0) {
                        list7.add(this.this$0.o(jU3, "100%", function0));
                        jMax = Math.max(jU3, jMax);
                    }
                    phn.a.e(i2, j5, j6);
                    f2b.c(str322, "sportRecords1 -> " + list112);
                    for (SportRecord sportRecord : list112) {
                        if (cgl.u(sportRecord.getTrackType()) && o56.e(sportRecord.getDeviceType())) {
                            SportMetaData sportMetaData = (SportMetaData) nk8.a(sportRecord.getMetaData(), SportMetaData.class);
                            if (sportMetaData == null || sportMetaData.getFitSourceType() == 1) {
                                i4 = i;
                                trainedDuration = 0;
                            } else {
                                i4 = i;
                                trainedDuration = sportMetaData.getTrainedDuration();
                            }
                            arrayList3.add(new WorkoutMinuteData(sportRecord.getStartTime(), sportRecord.getEndTime(), trainedDuration));
                            i = i4;
                        }
                    }
                    i3 = i;
                    if (arrayList3.size() > 1) {
                        CollectionsKt.sortWith(arrayList3, new a());
                    }
                    f2b.c(str322, "workoutList -> " + arrayList3);
                    it = arrayList3.iterator();
                    long workout22 = 0L;
                    while (it.hasNext()) {
                        workout22 += ((WorkoutMinuteData) it.next()).getWorkout();
                    }
                    f2b.c(str322, "sum workoutList=" + workout22 + "ms");
                    long j2122 = 0L;
                    boolean z222 = false;
                    boolean z322 = false;
                    for (WorkoutMinuteData workoutMinuteData : arrayList3) {
                        boolean z7 = z222;
                        long workout3 = j2122 + (workoutMinuteData.getWorkout() / 60000);
                        Function0<Unit> function02 = function0;
                        if (workout3 < d3 || z7) {
                            j7 = workout3;
                            function0 = function02;
                            z222 = z7;
                        } else {
                            j7 = workout3;
                            function0 = function02;
                            list7.add(this.this$0.v(workoutMinuteData.getStartTime(), "50%", function0));
                            z222 = true;
                        }
                        if (j7 < currentDayWorkoutGoal || z322) {
                            j2122 = j7;
                        } else {
                            list7.add(this.this$0.v(workoutMinuteData.getStartTime(), "100%", function0));
                            jMax = Math.max(workoutMinuteData.getStartTime(), jMax);
                            j2122 = j7;
                            z322 = true;
                        }
                    }
                    if (list16.isEmpty()) {
                        f2b.v(str322, "moveAbout data is empty");
                    }
                    int currentDayMoveAboutTimesGoal22 = sportDataStat4.getCurrentDayMoveAboutTimesGoal();
                    double d422 = currentDayMoveAboutTimesGoal22 / 2.0d;
                    it2 = list16.iterator();
                    boolean z422 = false;
                    boolean z522 = false;
                    int i1122 = 0;
                    while (it2.hasNext()) {
                        SportDataDetail sportDataDetail2 = (SportDataDetail) it2.next();
                        if (sportDataDetail2.getMoveAbout() > 0) {
                            Iterator it3 = it2;
                            int i12 = i1122 + 1;
                            double d5 = d422;
                            if (i12 < d5 || z422) {
                                z = z322;
                            } else {
                                z = z322;
                                list7.add(this.this$0.s(sportDataDetail2.getStartTimestamp(), "50%", function0));
                                z422 = true;
                            }
                            if (i12 < currentDayMoveAboutTimesGoal22 || z522) {
                                i1122 = i12;
                                it2 = it3;
                                d422 = d5;
                                z322 = z;
                            } else {
                                list7.add(this.this$0.s(sportDataDetail2.getStartTimestamp(), "100%", function0));
                                jMax = Math.max(sportDataDetail2.getStartTimestamp(), jMax);
                                i1122 = i12;
                                it2 = it3;
                                d422 = d5;
                                z322 = z;
                                z522 = true;
                            }
                        }
                    }
                    boolean z622 = z322;
                    if (i3 > 0 && jU3 > 0 && z622 && z522) {
                        ce5 ce5Var2 = new ce5(NodeType.DAILY_ACTIVITY, jMax, 0L, 4, null);
                        ce5Var2.v(R$drawable.home_timeline_daily_activity);
                        ce5Var2.t(w0h.j(R$string.home_tl_daily_activity_goal_all));
                        ce5Var2.w(function0);
                        list7.add(ce5Var2);
                    }
                    this.this$0.m(arrayList6, list112, list7);
                    if (sportDataStat4.getTotalSteps() < 15000) {
                        list8 = list15;
                        list8.add(new pvk(3, w0h.j(R$string.home_tl_tag_very_active), function0));
                    } else {
                        list8 = list15;
                        if (sportDataStat4.getTotalSteps() >= 8000) {
                            list8.add(new pvk(2, w0h.j(R$string.home_tl_tag_more_active), function0));
                        } else if (sportDataStat4.getTotalSteps() >= 2000) {
                            list8.add(new pvk(1, w0h.j(R$string.home_tl_tag_normal_active), function0));
                        }
                    }
                    if (i3 <= 0 || jU3 > 0 || z622 || z522) {
                        list8.add(new ot4(function0));
                    }
                    f2b.c(str322, "dailyActivity nodes result > " + list7);
                    f2b.c(str322, "dailyActivity tags result > " + list8);
                    return new TimelineData(list7, list8);
                }
            }
            str = str2;
            i2 = i10;
            arrayList2 = arrayList;
            j5 = j202;
            j6 = jCurrentTimeMillis;
            arrayList3 = arrayList2;
            String str3222 = str;
            jU2 = this.this$0.u(j, j5);
            if (jU2 > 0) {
            }
            jU3 = this.this$0.u(j15, j6);
            if (jU3 > 0) {
            }
            phn.a.e(i2, j5, j6);
            f2b.c(str3222, "sportRecords1 -> " + list112);
            while (r0.hasNext()) {
            }
            i3 = i;
            if (arrayList3.size() > 1) {
            }
            f2b.c(str3222, "workoutList -> " + arrayList3);
            it = arrayList3.iterator();
            long workout222 = 0L;
            while (it.hasNext()) {
            }
            f2b.c(str3222, "sum workoutList=" + workout222 + "ms");
            long j21222 = 0L;
            boolean z2222 = false;
            boolean z3222 = false;
            while (r0.hasNext()) {
            }
            if (list16.isEmpty()) {
            }
            int currentDayMoveAboutTimesGoal222 = sportDataStat4.getCurrentDayMoveAboutTimesGoal();
            double d4222 = currentDayMoveAboutTimesGoal222 / 2.0d;
            it2 = list16.iterator();
            boolean z4222 = false;
            boolean z5222 = false;
            int i11222 = 0;
            while (it2.hasNext()) {
            }
            boolean z6222 = z3222;
            if (i3 > 0) {
            }
            this.this$0.m(arrayList6, list112, list7);
            if (sportDataStat4.getTotalSteps() < 15000) {
            }
            if (i3 <= 0) {
            }
            f2b.c(str3222, "dailyActivity nodes result > " + list7);
            f2b.c(str3222, "dailyActivity tags result > " + list8);
            return new TimelineData(list7, list8);
        }
        deferredAsync$default2 = (Deferred) this.L$6;
        deferred2 = (Deferred) this.L$5;
        Deferred deferred15 = (Deferred) this.L$4;
        deferred = (Deferred) this.L$3;
        List list17 = (List) this.L$2;
        List<hhn> list18 = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred15;
        list = list18;
        objAwait = obj;
        list2 = list17;
        SportDataStat sportDataStat5 = (SportDataStat) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = list;
        this.L$2 = list2;
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$5 = deferred2;
        this.L$6 = deferredAsync$default2;
        this.L$7 = sportDataStat5;
        this.label = 2;
        objAwait2 = deferredAsync$default.await(this);
        if (objAwait2 != coroutine_suspended) {
            deferred3 = deferredAsync$default2;
            sportDataStat = sportDataStat5;
            Deferred deferred16 = deferred;
            deferred4 = deferred2;
            deferred5 = deferred16;
            List list92 = (List) objAwait2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = list;
            this.L$2 = list2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred5);
            this.L$4 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred4);
            this.L$6 = deferred3;
            this.L$7 = sportDataStat;
            this.L$8 = list92;
            this.label = 3;
            objAwait3 = deferred4.await(this);
            if (objAwait3 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimelineData> continuation) {
        return ((TimelineDailyActivity$fetchData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
