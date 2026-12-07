package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/cgj;", "", "", "mSsoid", "<init>", "(Ljava/lang/String;)V", "", "groupUnitType", "", "startTime", "endTime", "sortOrder", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IJJI)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", "b", "(JJ)Lcom/oplus/aiunit/vision/ocd;", "Ljava/lang/String;", "getMSsoid", "()Ljava/lang/String;", "c", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class cgj {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String mSsoid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDataStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            f2b.o("SleepWeekDataRepository", "fetchSleepHistoryStatData, errorCode is ：" + commonBackBean.getErrorCode());
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SleepDataStat>");
                arrayList.addAll((List) obj);
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDataStat> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("SleepWeekDataRepository", "fetchSleepHistoryStatData error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepAdvice> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.newsleep.SleepAdvice>");
                arrayList.addAll((List) obj);
            }
            f2b.o("SleepWeekDataRepository", "getSleepAdviceList size:" + arrayList.size() + ", code:" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepAdvice> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("SleepWeekDataRepository", "getSleepAdviceList error:" + it);
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cgj() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final ocd<List<SleepDataStat>> a(int groupUnitType, long startTime, long endTime, int sortOrder) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setDataTable(1011);
        dataReadOption.setGroupUnitType(groupUnitType);
        dataReadOption.setSortOrder(sortOrder);
        ocd<List<SleepDataStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SleepAdvice>> b(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mSsoid);
        dataReadOption.setDataTable(1072);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(0);
        ocd<List<SleepAdvice>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(d.i).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mSsoid = str;
    }

    public cgj(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.mSsoid = mSsoid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ cgj(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(str, "getSsoid(...)");
        }
        this(str);
    }
}
