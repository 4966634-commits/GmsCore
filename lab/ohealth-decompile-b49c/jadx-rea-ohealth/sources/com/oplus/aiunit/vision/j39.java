package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.hrnewdaycard.HeartRateReadNewDayCard;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class j39 {
    public static /* synthetic */ List a(int i, CommonBackBean commonBackBean) {
        List<? extends SleepIndex> arrayList = new ArrayList<>();
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("HeartRateCardRepository", "getSleepIndex result size:" + arrayList.size() + "/" + commonBackBean.getErrorCode());
        return 4 == i ? new w5j().b(arrayList) : arrayList;
    }

    public static /* synthetic */ List b(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List c(CommonBackBean commonBackBean) {
        sm8.c("HeartRateCardRepository", "fetchHeartRateLineData, errorCode is ：" + commonBackBean.getErrorCode());
        List<HeartRateReadNewDayCard> arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (HeartRateReadNewDayCard heartRateReadNewDayCard : arrayList) {
            int size = 0;
            int size2 = heartRateReadNewDayCard.getCurveHalfAnHour() != null ? heartRateReadNewDayCard.getCurveHalfAnHour().size() : 0;
            int size3 = heartRateReadNewDayCard.getHistogramHalfAnHour() != null ? heartRateReadNewDayCard.getHistogramHalfAnHour().size() : 0;
            if (heartRateReadNewDayCard.getRestHR() != null) {
                size = heartRateReadNewDayCard.getRestHR().size();
            }
            sm8.c("HeartRateCardRepository", "fetchHeartRateLineData size:" + size2 + "/" + size3 + "/" + size);
        }
        return arrayList;
    }

    public static /* synthetic */ List d(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List e(Throwable th) {
        f2b.o("HeartRateCardRepository", "fetchHeartRateHistoryStatData error:" + th.getMessage());
        return new ArrayList();
    }

    public static /* synthetic */ List f(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List g(Throwable th) {
        f2b.o("HeartRateCardRepository", "getSleepIndex error:" + th.getMessage());
        return new ArrayList();
    }

    public static /* synthetic */ List h(CommonBackBean commonBackBean) {
        sm8.c("HeartRateCardRepository", "fetchHeartRateLineData2, errorCode is ：" + commonBackBean.getErrorCode());
        List arrayList = (List) commonBackBean.getObj();
        if (bwa.a(arrayList)) {
            arrayList = new ArrayList();
        }
        if (arrayList.size() > 0) {
            HeartRate heartRate = (HeartRate) arrayList.get(0);
            sm8.c("HeartRateCardRepository", "fetchHeartRateLineData2 ：" + heartRate.getHeartRateValue() + "/" + heartRate.getHeartRateType() + "/" + heartRate.getDataCreatedTimestamp());
        }
        return arrayList;
    }

    public static /* synthetic */ List i(int i, boolean z, CommonBackBean commonBackBean) {
        sm8.c("HeartRateCardRepository", "fetchHeartRateHistoryStatData end： errorCode " + commonBackBean.getErrorCode());
        List<HeartRateDataStat> arrayList = new ArrayList();
        if (commonBackBean.getObj() != null) {
            v2b.e("HeartRateCardRepository", "fetchHeartRateHistoryStatData list is : " + commonBackBean.getObj().toString());
            arrayList = (List) commonBackBean.getObj();
        }
        ArrayList arrayList2 = new ArrayList();
        for (HeartRateDataStat heartRateDataStat : arrayList) {
            q49 q49Var = new q49(heartRateDataStat);
            arrayList2.add(q49Var);
            if (8 == i) {
                f2b.c("HeartRateCardRepository", "type:" + i + "item:" + q49Var);
            }
            if (z) {
                f2b.c("HeartRateCardRepository", "HeartRateStat item:" + heartRateDataStat);
            }
        }
        if (i == 4) {
            f2b.c("HeartRateCardRepository", "fetchHeartRateHistoryStatData:" + arrayList2.size() + "type:" + i);
            return arrayList2;
        }
        if (i == 6) {
            f2b.c("HeartRateCardRepository", "fetchHeartRateHistoryStatData:" + arrayList2.size() + "type:" + i);
        }
        return arrayList2;
    }

    public static /* synthetic */ List j(CommonBackBean commonBackBean) {
        List arrayList = new ArrayList();
        if (commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        v2b.e("HeartRateCardRepository", "fetchHeartRateWarning result : " + arrayList.toString());
        f2b.c("HeartRateCardRepository", "fetchHeartRateWarning end");
        return arrayList;
    }

    public ocd<List<q49>> k(long j, long j2, int i) {
        return l(j, j2, i, false);
    }

    public ocd<List<q49>> l(long j, long j2, final int i, final boolean z) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        sm8.c("HeartRateCardRepository", "fetchHeartRateHistoryStatData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1009);
        dataReadOption.setGroupUnitType(i);
        dataReadOption.setSortOrder(0);
        if (h55.i(System.currentTimeMillis()) <= h55.i(j2)) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.b39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.i(i, z, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.c39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.e((Throwable) obj);
            }
        });
    }

    public ocd<List<HeartRateReadNewDayCard>> m(long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        sm8.c("HeartRateCardRepository", "fetchHeartRateLineData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setAggregateType(105);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        if (h55.i(System.currentTimeMillis()) <= h55.i(j2)) {
            dataReadOption.setIsParse(2);
        }
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setDataTable(1008);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.h39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.c((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.i39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.d((Throwable) obj);
            }
        });
    }

    public ocd<List<HeartRate>> n(long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        sm8.c("HeartRateCardRepository", "fetchHeartRateLineData2 begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setDataTable(1008);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.f39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.h((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.g39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.b((Throwable) obj);
            }
        });
    }

    public ocd<List<HeartRateWarning>> o(long j, long j2) {
        f2b.c("HeartRateCardRepository", "fetchHeartRateWarning begin");
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1019);
        dataReadOption.setSortOrder(0);
        if (h55.i(System.currentTimeMillis()) <= h55.i(j2)) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.d39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.j((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.e39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.f((Throwable) obj);
            }
        });
    }

    public ocd<List<SleepIndex>> p(long j, long j2, final int i) {
        f2b.c("HeartRateCardRepository", "getSleepIndex: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1049);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(i);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.z29
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.a(i, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.a39
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j39.g((Throwable) obj);
            }
        });
    }

    public void q(String str) {
    }
}
