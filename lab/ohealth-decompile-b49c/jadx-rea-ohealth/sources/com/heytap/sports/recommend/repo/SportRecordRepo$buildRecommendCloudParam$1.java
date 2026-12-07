package com.heytap.sports.recommend.repo;

import androidx.media3.common.C;
import com.heytap.sports.recommend.bean.AnalyzeParam;
import com.heytap.sports.recommend.bean.BaseHrInfo;
import com.heytap.sports.recommend.bean.Environment;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthCellStatus;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.MotionPostSportsStatus;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportData;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.bean.TodaySport;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/bean/AnalyzeParam;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.repo.SportRecordRepo$buildRecommendCloudParam$1", f = "SportRecordRepo.kt", i = {0, 0, 0}, l = {74}, m = "invokeSuspend", n = {"last7DayDuration", "baseHrInfo", "last7DaySports"}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nSportRecordRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo$buildRecommendCloudParam$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n774#2:290\n865#2,2:291\n1869#2,2:294\n295#2,2:296\n1#3:293\n*S KotlinDebug\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo$buildRecommendCloudParam$1\n*L\n60#1:290\n60#1:291,2\n86#1:294,2\n102#1:296,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordRepo$buildRecommendCloudParam$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnalyzeParam>, Object> {
    final /* synthetic */ AnalyzeParam $analyzeParam;
    final /* synthetic */ HealthStatus $healthStatus;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SportRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordRepo$buildRecommendCloudParam$1(AnalyzeParam analyzeParam, HealthStatus healthStatus, SportRecordRepo sportRecordRepo, Continuation<? super SportRecordRepo$buildRecommendCloudParam$1> continuation) {
        super(2, continuation);
        this.$analyzeParam = analyzeParam;
        this.$healthStatus = healthStatus;
        this.this$0 = sportRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordRepo$buildRecommendCloudParam$1(this.$analyzeParam, this.$healthStatus, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bc A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        T tBoxInt;
        BaseHrInfo baseHrInfo;
        List list;
        Object objWithTimeout;
        BaseHrInfo baseHrInfo2;
        Ref.ObjectRef objectRef2;
        List<SportCellInfo> data;
        Environment environment;
        SportWorkingInfo info;
        Iterator<T> it;
        Object next;
        HealthCellStatus healthLevel;
        List<SportCellInfo> data2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$analyzeParam.setVersion(this.$healthStatus.getVersion());
            this.$analyzeParam.setDataUpdateTime(this.$healthStatus.getUpdateTimestamp() == 0 ? (int) (System.currentTimeMillis() / 1000) : this.$healthStatus.getUpdateTimestamp());
            objectRef = new Ref.ObjectRef();
            SportWorkingInfo info2 = this.$healthStatus.getInfo();
            if (info2 == null || (data = info2.getData()) == null) {
                tBoxInt = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : data) {
                    if (((SportCellInfo) obj2).getStartTime() * 1000 < z45.x(z45.t(System.currentTimeMillis()))) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it2 = arrayList.iterator();
                int duration = 0;
                while (it2.hasNext()) {
                    duration += ((SportCellInfo) it2.next()).getDuration();
                }
                tBoxInt = Boxing.boxInt(duration);
            }
            objectRef.element = tBoxInt;
            objectRef.element = tBoxInt == 0 ? Boxing.boxInt(0) : Boxing.boxInt(((Number) tBoxInt).intValue() / 60);
            BaseHrInfo hrInfo = this.$healthStatus.getHrInfo();
            List listD = this.this$0.d(this.$healthStatus);
            try {
                SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1 sportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1 = new SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1(this.this$0, null);
                this.L$0 = objectRef;
                this.L$1 = hrInfo;
                this.L$2 = listD;
                this.label = 1;
                objWithTimeout = TimeoutKt.withTimeout(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, sportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1, this);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseHrInfo2 = hrInfo;
                list = listD;
                objectRef2 = objectRef;
                environment = (Environment) objWithTimeout;
            } catch (TimeoutCancellationException e) {
                e = e;
                baseHrInfo = hrInfo;
                list = listD;
                f2b.g("SportRecordRepo", "Weather request timeout e: " + e);
                objectRef2 = objectRef;
                baseHrInfo2 = baseHrInfo;
                environment = null;
                List list2 = list;
                f2b.o("SportRecordRepo", "requestCurrentWeather() end");
                this.$analyzeParam.setEnvironment(environment);
                ArrayList arrayList2 = new ArrayList();
                info = this.$healthStatus.getInfo();
                if (info != null) {
                    while (r2.hasNext()) {
                    }
                }
                AnalyzeParam analyzeParam = this.$analyzeParam;
                HealthStatus healthStatus = this.$healthStatus;
                it = healthStatus.getDataCell().iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                HealthCell healthCell = (HealthCell) next;
                int iIntValue = ((Number) objectRef2.element).intValue();
                if (healthCell != null) {
                }
                if (baseHrInfo2 == null) {
                }
                if (baseHrInfo2 == null) {
                }
                List<Integer> hrSec = baseHrInfo2 != null ? baseHrInfo2.getHrSec() : null;
                MotionPostSportsStatus afterMotion = healthStatus.getAfterMotion();
                analyzeParam.setSportData(new SportData(iIntValue, iOrdinal, numBoxInt, numBoxInt, hrSec, list2, afterMotion != null ? afterMotion.ordinal() : 0, arrayList2));
                return analyzeParam;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            baseHrInfo = (BaseHrInfo) this.L$1;
            objectRef = (Ref.ObjectRef) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objectRef2 = objectRef;
                baseHrInfo2 = baseHrInfo;
                objWithTimeout = obj;
                try {
                    environment = (Environment) objWithTimeout;
                } catch (TimeoutCancellationException e2) {
                    e = e2;
                    baseHrInfo = baseHrInfo2;
                    objectRef = objectRef2;
                    f2b.g("SportRecordRepo", "Weather request timeout e: " + e);
                    objectRef2 = objectRef;
                    baseHrInfo2 = baseHrInfo;
                    environment = null;
                    List list22 = list;
                    f2b.o("SportRecordRepo", "requestCurrentWeather() end");
                    this.$analyzeParam.setEnvironment(environment);
                    ArrayList arrayList22 = new ArrayList();
                    info = this.$healthStatus.getInfo();
                    if (info != null) {
                    }
                    AnalyzeParam analyzeParam2 = this.$analyzeParam;
                    HealthStatus healthStatus2 = this.$healthStatus;
                    it = healthStatus2.getDataCell().iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    HealthCell healthCell2 = (HealthCell) next;
                    int iIntValue2 = ((Number) objectRef2.element).intValue();
                    if (healthCell2 != null) {
                    }
                    if (baseHrInfo2 == null) {
                    }
                    if (baseHrInfo2 == null) {
                    }
                    List<Integer> hrSec2 = baseHrInfo2 != null ? baseHrInfo2.getHrSec() : null;
                    MotionPostSportsStatus afterMotion2 = healthStatus2.getAfterMotion();
                    analyzeParam2.setSportData(new SportData(iIntValue2, iOrdinal, numBoxInt, numBoxInt, hrSec2, list22, afterMotion2 != null ? afterMotion2.ordinal() : 0, arrayList22));
                    return analyzeParam2;
                }
            } catch (TimeoutCancellationException e3) {
                e = e3;
                f2b.g("SportRecordRepo", "Weather request timeout e: " + e);
                objectRef2 = objectRef;
                baseHrInfo2 = baseHrInfo;
                environment = null;
                List list222 = list;
                f2b.o("SportRecordRepo", "requestCurrentWeather() end");
                this.$analyzeParam.setEnvironment(environment);
                ArrayList arrayList222 = new ArrayList();
                info = this.$healthStatus.getInfo();
                if (info != null) {
                }
                AnalyzeParam analyzeParam22 = this.$analyzeParam;
                HealthStatus healthStatus22 = this.$healthStatus;
                it = healthStatus22.getDataCell().iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                HealthCell healthCell22 = (HealthCell) next;
                int iIntValue22 = ((Number) objectRef2.element).intValue();
                if (healthCell22 != null) {
                }
                if (baseHrInfo2 == null) {
                }
                if (baseHrInfo2 == null) {
                }
                List<Integer> hrSec22 = baseHrInfo2 != null ? baseHrInfo2.getHrSec() : null;
                MotionPostSportsStatus afterMotion22 = healthStatus22.getAfterMotion();
                analyzeParam22.setSportData(new SportData(iIntValue22, iOrdinal, numBoxInt, numBoxInt, hrSec22, list222, afterMotion22 != null ? afterMotion22.ordinal() : 0, arrayList222));
                return analyzeParam22;
            }
        }
        List list2222 = list;
        f2b.o("SportRecordRepo", "requestCurrentWeather() end");
        this.$analyzeParam.setEnvironment(environment);
        ArrayList arrayList2222 = new ArrayList();
        info = this.$healthStatus.getInfo();
        if (info != null && (data2 = info.getData()) != null) {
            for (SportCellInfo sportCellInfo : data2) {
                if (sportCellInfo.getStartTime() * 1000 >= z45.x(z45.t(System.currentTimeMillis()))) {
                    arrayList2222.add(new TodaySport(sportCellInfo.getStartTime(), sportCellInfo.getSportMode(), sportCellInfo.getDuration() / 60, sportCellInfo.getDuration(), sportCellInfo.getAvgHr(), sportCellInfo.getKcal()));
                }
            }
        }
        AnalyzeParam analyzeParam222 = this.$analyzeParam;
        HealthStatus healthStatus222 = this.$healthStatus;
        it = healthStatus222.getDataCell().iterator();
        while (true) {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((HealthCell) next).getHealthId() == HealthStatusId.MOTION_CELL) {
                break;
            }
        }
        HealthCell healthCell222 = (HealthCell) next;
        int iIntValue222 = ((Number) objectRef2.element).intValue();
        int iOrdinal = (healthCell222 != null || (healthLevel = healthCell222.getHealthLevel()) == null) ? 0 : healthLevel.ordinal();
        Integer numBoxInt = baseHrInfo2 == null ? Boxing.boxInt(baseHrInfo2.getRestHr()) : null;
        Integer numBoxInt2 = baseHrInfo2 == null ? Boxing.boxInt(baseHrInfo2.getMaxHr()) : null;
        List<Integer> hrSec222 = baseHrInfo2 != null ? baseHrInfo2.getHrSec() : null;
        MotionPostSportsStatus afterMotion222 = healthStatus222.getAfterMotion();
        analyzeParam222.setSportData(new SportData(iIntValue222, iOrdinal, numBoxInt, numBoxInt2, hrSec222, list2222, afterMotion222 != null ? afterMotion222.ordinal() : 0, arrayList2222));
        return analyzeParam222;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AnalyzeParam> continuation) {
        return ((SportRecordRepo$buildRecommendCloudParam$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
