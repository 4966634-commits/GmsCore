package com.heytap.health.hrv.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.hrv.bean.HrvRank;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cx9;
import com.oplus.aiunit.vision.ek9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.uz4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n !*\u0004\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/hrv/model/StressDetailRepository;", "Lcom/oplus/aiunit/vision/cx9;", "<init>", "()V", "", "ssoid", "", "groupUnitType", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "c", "(Ljava/lang/String;IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "d", "(Ljava/lang/String;JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "b", "(Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "g", "avgStatus", CmcdData.STREAMING_FORMAT_HLS, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/UserInfo;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ek9;", "kotlin.jvm.PlatformType", "Lcom/oplus/aiunit/vision/ek9;", "mNetService", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StressDetailRepository implements cx9 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final ek9 mNetService = (ek9) k3h.b(ek9.class);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat>");
                List list = (List) obj;
                f2b.o("HrvDetailRepository", "queryLastDataTime result: dataList.size() is " + list.size());
                if (!list.isEmpty()) {
                    return Long.valueOf(h55.a(((PhysicalMentalStat) list.get(0)).getDate()));
                }
            }
            return Long.MIN_VALUE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>");
                List<SleepDayStat> list = (List) obj;
                f2b.c("HrvDetailRepository", "querySleepData result: dataList is " + list);
                if (!list.isEmpty()) {
                    return list;
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    public static /* synthetic */ Object e(StressDetailRepository stressDetailRepository, String str, long j, long j2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 4;
        }
        return stressDetailRepository.d(str, j, j2, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.cx9
    @NotNull
    public ocd<Long> a() {
        f2b.c("HrvDetailRepository", "queryLastDataTime");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1074);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull String str, long j, long j2, @NotNull Continuation<? super List<PhysicalMentalAchievement>> continuation) {
        StressDetailRepository$fetchAchievementData$1 stressDetailRepository$fetchAchievementData$1;
        List list;
        if (continuation instanceof StressDetailRepository$fetchAchievementData$1) {
            stressDetailRepository$fetchAchievementData$1 = (StressDetailRepository$fetchAchievementData$1) continuation;
            int i = stressDetailRepository$fetchAchievementData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$fetchAchievementData$1.label = i - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$fetchAchievementData$1 = new StressDetailRepository$fetchAchievementData$1(this, continuation);
            }
        }
        Object obj = stressDetailRepository$fetchAchievementData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stressDetailRepository$fetchAchievementData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("HrvDetailRepository", "fetchAchievementData , startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
            ArrayList arrayList = new ArrayList();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setDataTable(1075);
            dataReadOption.setGroupUnitType(4);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stressDetailRepository$fetchAchievementData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            stressDetailRepository$fetchAchievementData$1.L$1 = arrayList;
            stressDetailRepository$fetchAchievementData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stressDetailRepository$fetchAchievementData$1.J$0 = j;
            stressDetailRepository$fetchAchievementData$1.J$1 = j2;
            stressDetailRepository$fetchAchievementData$1.label = 1;
            Object objC = qeh.c(sportHealthData, stressDetailRepository$fetchAchievementData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) stressDetailRepository$fetchAchievementData$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("HrvDetailRepository", "fetchAchievementData failed errorCode: " + commonBackBean.getErrorCode());
            return list;
        }
        Object obj2 = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement>");
        list.addAll((List) obj2);
        f2b.c("HrvDetailRepository", "fetchAchievementData data: " + list);
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@NotNull String str, int i, long j, long j2, @NotNull Continuation<? super List<PhysicalMentalStatus>> continuation) {
        StressDetailRepository$fetchDayDetailData$1 stressDetailRepository$fetchDayDetailData$1;
        List<PhysicalMentalStatus> list;
        if (continuation instanceof StressDetailRepository$fetchDayDetailData$1) {
            stressDetailRepository$fetchDayDetailData$1 = (StressDetailRepository$fetchDayDetailData$1) continuation;
            int i2 = stressDetailRepository$fetchDayDetailData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$fetchDayDetailData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$fetchDayDetailData$1 = new StressDetailRepository$fetchDayDetailData$1(this, continuation);
            }
        }
        Object obj = stressDetailRepository$fetchDayDetailData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = stressDetailRepository$fetchDayDetailData$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("HrvDetailRepository", "fetchDayChartData , startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
            ArrayList arrayList = new ArrayList();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(i);
            dataReadOption.setDataTable(1073);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stressDetailRepository$fetchDayDetailData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            stressDetailRepository$fetchDayDetailData$1.L$1 = arrayList;
            stressDetailRepository$fetchDayDetailData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stressDetailRepository$fetchDayDetailData$1.I$0 = i;
            stressDetailRepository$fetchDayDetailData$1.J$0 = j;
            stressDetailRepository$fetchDayDetailData$1.J$1 = j2;
            stressDetailRepository$fetchDayDetailData$1.label = 1;
            Object objC = qeh.c(sportHealthData, stressDetailRepository$fetchDayDetailData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objC;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = stressDetailRepository$fetchDayDetailData$1.J$0;
            list = (List) stressDetailRepository$fetchDayDetailData$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus>");
            list.addAll((List) obj2);
            f2b.c("HrvDetailRepository", "fetchDayChartData data: " + list);
        } else {
            f2b.g("HrvDetailRepository", "fetchDayChartData failed errorCode: " + commonBackBean.getErrorCode());
        }
        return new uz4().c(j, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.List] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull String str, long j, long j2, int i, @NotNull Continuation<? super List<PhysicalMentalStat>> continuation) {
        StressDetailRepository$fetchStatData$1 stressDetailRepository$fetchStatData$1;
        int i2;
        ArrayList arrayList;
        if (continuation instanceof StressDetailRepository$fetchStatData$1) {
            stressDetailRepository$fetchStatData$1 = (StressDetailRepository$fetchStatData$1) continuation;
            int i3 = stressDetailRepository$fetchStatData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$fetchStatData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$fetchStatData$1 = new StressDetailRepository$fetchStatData$1(this, continuation);
            }
        }
        Object obj = stressDetailRepository$fetchStatData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = stressDetailRepository$fetchStatData$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("HrvDetailRepository", "fetchStatData , startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
            ArrayList arrayList2 = new ArrayList();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(i);
            dataReadOption.setDataTable(1074);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stressDetailRepository$fetchStatData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            stressDetailRepository$fetchStatData$1.L$1 = arrayList2;
            stressDetailRepository$fetchStatData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stressDetailRepository$fetchStatData$1.J$0 = j;
            stressDetailRepository$fetchStatData$1.J$1 = j2;
            stressDetailRepository$fetchStatData$1.I$0 = i;
            stressDetailRepository$fetchStatData$1.label = 1;
            Object objC = qeh.c(sportHealthData, stressDetailRepository$fetchStatData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
            arrayList = arrayList2;
            obj = objC;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = stressDetailRepository$fetchStatData$1.I$0;
            j2 = stressDetailRepository$fetchStatData$1.J$1;
            j = stressDetailRepository$fetchStatData$1.J$0;
            ?? r7 = (List) stressDetailRepository$fetchStatData$1.L$1;
            ResultKt.throwOnFailure(obj);
            i2 = i5;
            arrayList = r7;
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat>");
            arrayList.addAll((List) obj2);
            f2b.c("HrvDetailRepository", "fetchStatData data: " + arrayList);
        } else {
            f2b.g("HrvDetailRepository", "fetchStatData failed errorCode: " + commonBackBean.getErrorCode());
        }
        return new uz4().e(j, j2, arrayList, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, java.lang.Object] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull Continuation<? super UserInfo> continuation) {
        StressDetailRepository$fetchUserInfo$1 stressDetailRepository$fetchUserInfo$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof StressDetailRepository$fetchUserInfo$1) {
            stressDetailRepository$fetchUserInfo$1 = (StressDetailRepository$fetchUserInfo$1) continuation;
            int i = stressDetailRepository$fetchUserInfo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$fetchUserInfo$1.label = i - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$fetchUserInfo$1 = new StressDetailRepository$fetchUserInfo$1(this, continuation);
            }
        }
        Object obj = stressDetailRepository$fetchUserInfo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stressDetailRepository$fetchUserInfo$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ocd<CommonBackBean> userInfo = SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid());
            Intrinsics.checkNotNullExpressionValue(userInfo, "getUserInfo(...)");
            stressDetailRepository$fetchUserInfo$1.L$0 = objectRef2;
            stressDetailRepository$fetchUserInfo$1.label = 1;
            Object objC = qeh.c(userInfo, stressDetailRepository$fetchUserInfo$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) stressDetailRepository$fetchUserInfo$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null && (!list.isEmpty())) {
                objectRef.element = list.get(0);
            }
        } else {
            f2b.g("HrvDetailRepository", "fetchUserInfo failed errorCode: " + commonBackBean.getErrorCode());
        }
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull String str, long j, long j2, @NotNull Continuation<? super List<SleepDayStat>> continuation) {
        StressDetailRepository$querySleepStat$1 stressDetailRepository$querySleepStat$1;
        if (continuation instanceof StressDetailRepository$querySleepStat$1) {
            stressDetailRepository$querySleepStat$1 = (StressDetailRepository$querySleepStat$1) continuation;
            int i = stressDetailRepository$querySleepStat$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$querySleepStat$1.label = i - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$querySleepStat$1 = new StressDetailRepository$querySleepStat$1(this, continuation);
            }
        }
        Object objC = stressDetailRepository$querySleepStat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stressDetailRepository$querySleepStat$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.c("HrvDetailRepository", "querySleepData");
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setCount(1);
            dataReadOption.setDataTable(1052);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setSortOrder(1);
            udd uddVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(c.i);
            Intrinsics.checkNotNullExpressionValue(uddVarE0, "map(...)");
            stressDetailRepository$querySleepStat$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            stressDetailRepository$querySleepStat$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            stressDetailRepository$querySleepStat$1.J$0 = j;
            stressDetailRepository$querySleepStat$1.J$1 = j2;
            stressDetailRepository$querySleepStat$1.label = 1;
            objC = qeh.c(uddVarE0, stressDetailRepository$querySleepStat$1);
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
        return objC;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(int i, @NotNull Continuation<? super Integer> continuation) {
        StressDetailRepository$queryStatusPercent$1 stressDetailRepository$queryStatusPercent$1;
        Object objM4889constructorimpl;
        int iMax;
        if (continuation instanceof StressDetailRepository$queryStatusPercent$1) {
            stressDetailRepository$queryStatusPercent$1 = (StressDetailRepository$queryStatusPercent$1) continuation;
            int i2 = stressDetailRepository$queryStatusPercent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stressDetailRepository$queryStatusPercent$1.label = i2 - Integer.MIN_VALUE;
            } else {
                stressDetailRepository$queryStatusPercent$1 = new StressDetailRepository$queryStatusPercent$1(this, continuation);
            }
        }
        Object objA = stressDetailRepository$queryStatusPercent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = stressDetailRepository$queryStatusPercent$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objA);
                Result.Companion companion = Result.INSTANCE;
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("avgHrv", Boxing.boxInt(i)));
                ek9 ek9Var = this.mNetService;
                stressDetailRepository$queryStatusPercent$1.L$0 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                stressDetailRepository$queryStatusPercent$1.I$0 = i;
                stressDetailRepository$queryStatusPercent$1.I$1 = 0;
                stressDetailRepository$queryStatusPercent$1.label = 1;
                objA = ek9Var.a(mapMapOf, stressDetailRepository$queryStatusPercent$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            BaseResponse baseResponse = (BaseResponse) objA;
            if (baseResponse.getErrorCode() == 0) {
                f2b.o("HrvDetailRepository", "hrv rank: " + baseResponse.getBody());
                iMax = Math.max(((HrvRank) baseResponse.getBody()).getPercentRank() * 100, 1);
            } else if (baseResponse.getErrorCode() == 20113) {
                iMax = 20113;
            } else {
                f2b.g("HrvDetailRepository", "queryStatusPercentWithAge failed");
                iMax = -1;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxInt(iMax));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m4896isSuccessimpl(objM4889constructorimpl) ? Boxing.boxInt(((Number) objM4889constructorimpl).intValue()) : Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null ? Boxing.boxInt(-1) : Boxing.boxInt(-1);
    }
}
