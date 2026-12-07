package com.heytap.health.homev4.cards.insight;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.w45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightIntroductionRepository;", "", "", "mSsoid", "<init>", "(Ljava/lang/String;)V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/LocalDate;", "startDate", "endDate", "", "groupUnitType", "Lcom/heytap/databaseengine/model/SportDataStat;", "b", "(Ljava/time/LocalDate;Ljava/time/LocalDate;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "getMSsoid", "()Ljava/lang/String;", "setMSsoid", "getTAG", "TAG", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightIntroductionRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String mSsoid;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: Multi-variable type inference failed */
    public InsightIntroductionRepository() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, @NotNull Continuation<? super List<SleepMainData>> continuation) {
        InsightIntroductionRepository$fetchSleepMainList$1 insightIntroductionRepository$fetchSleepMainList$1;
        if (continuation instanceof InsightIntroductionRepository$fetchSleepMainList$1) {
            insightIntroductionRepository$fetchSleepMainList$1 = (InsightIntroductionRepository$fetchSleepMainList$1) continuation;
            int i = insightIntroductionRepository$fetchSleepMainList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                insightIntroductionRepository$fetchSleepMainList$1.label = i - Integer.MIN_VALUE;
            } else {
                insightIntroductionRepository$fetchSleepMainList$1 = new InsightIntroductionRepository$fetchSleepMainList$1(this, continuation);
            }
        }
        Object objC = insightIntroductionRepository$fetchSleepMainList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = insightIntroductionRepository$fetchSleepMainList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            dataReadOption.setDataTable(1053);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            insightIntroductionRepository$fetchSleepMainList$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            insightIntroductionRepository$fetchSleepMainList$1.J$0 = j;
            insightIntroductionRepository$fetchSleepMainList$1.J$1 = j2;
            insightIntroductionRepository$fetchSleepMainList$1.label = 1;
            objC = qeh.c(sportHealthData, insightIntroductionRepository$fetchSleepMainList$1);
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
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            f2b.o(this.TAG, "fetchSleepMainList error:" + commonBackBean.getErrorCode());
            return CollectionsKt.emptyList();
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepMainData>");
        List list = (List) obj;
        f2b.o(this.TAG, "fetchSleepMainList size:" + list.size());
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, int i, @NotNull Continuation<? super List<? extends SportDataStat>> continuation) {
        InsightIntroductionRepository$queryStatInDailyActTable$1 insightIntroductionRepository$queryStatInDailyActTable$1;
        if (continuation instanceof InsightIntroductionRepository$queryStatInDailyActTable$1) {
            insightIntroductionRepository$queryStatInDailyActTable$1 = (InsightIntroductionRepository$queryStatInDailyActTable$1) continuation;
            int i2 = insightIntroductionRepository$queryStatInDailyActTable$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                insightIntroductionRepository$queryStatInDailyActTable$1.label = i2 - Integer.MIN_VALUE;
            } else {
                insightIntroductionRepository$queryStatInDailyActTable$1 = new InsightIntroductionRepository$queryStatInDailyActTable$1(this, continuation);
            }
        }
        Object objC = insightIntroductionRepository$queryStatInDailyActTable$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = insightIntroductionRepository$queryStatInDailyActTable$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o(this.TAG, "queryStatInDailyActTable startDate:" + localDate + " endDate:" + localDate2);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mSsoid);
            dataReadOption.setStartTime(w45.i(localDate));
            dataReadOption.setEndTime(w45.i(localDate2));
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1002);
            dataReadOption.setGroupUnitType(i);
            if (h55.i(System.currentTimeMillis()) <= h55.i(dataReadOption.getEndTime())) {
                dataReadOption.setIsParse(2);
            }
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            insightIntroductionRepository$queryStatInDailyActTable$1.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            insightIntroductionRepository$queryStatInDailyActTable$1.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
            insightIntroductionRepository$queryStatInDailyActTable$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            insightIntroductionRepository$queryStatInDailyActTable$1.I$0 = i;
            insightIntroductionRepository$queryStatInDailyActTable$1.label = 1;
            objC = qeh.c(sportHealthData, insightIntroductionRepository$queryStatInDailyActTable$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() != 0) {
            return CollectionsKt.emptyList();
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public InsightIntroductionRepository(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.mSsoid = mSsoid;
        this.TAG = "InsightIntroductionRepository";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightIntroductionRepository(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(str, "getSsoid(...)");
        }
        this(str);
    }
}
