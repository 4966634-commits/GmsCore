package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f0\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/cfj;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "sleepDatStat", "Lcom/oplus/aiunit/vision/ocd;", "", "c", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;)Lcom/oplus/aiunit/vision/ocd;", "", "ssoid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class cfj {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>");
                arrayList.addAll((List) obj);
            }
            f2b.o("SleepStatRepository", "queryLastDaySleepStat size:" + arrayList.size() + ", :" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("SleepStatRepository", "queryLastDaySleepStat error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.getErrorCode() == 0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("SleepStatRepository", "saveSleepStat error:" + it.getMessage());
            return Boolean.FALSE;
        }
    }

    public static /* synthetic */ ocd b(cfj cfjVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return cfjVar.a(str);
    }

    @NotNull
    public final ocd<List<SleepDayStat>> a(@Nullable String ssoid) {
        DataReadOption dataReadOption = new DataReadOption();
        if (ssoid == null) {
            ssoid = bm.a().getSsoid();
        }
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setDataTable(1052);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setSortOrder(1);
        ocd<List<SleepDayStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<Boolean> c(@NotNull SleepDayStat sleepDatStat) {
        Intrinsics.checkNotNullParameter(sleepDatStat, "sleepDatStat");
        ArrayList arrayList = new ArrayList();
        arrayList.add(sleepDatStat);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(1052);
        ocd<Boolean> ocdVarN0 = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(d.i).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }
}
