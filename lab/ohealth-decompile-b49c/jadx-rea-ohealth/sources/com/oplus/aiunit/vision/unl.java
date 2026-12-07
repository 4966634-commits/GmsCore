package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;

/* loaded from: classes11.dex */
public class unl {
    public ocd<CommonBackBean> a(String str, int i, long j, long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(i);
        dataReadOption.setDataTable(1017);
        boolean z = h55.i(System.currentTimeMillis()) <= h55.i(j2);
        if (z) {
            dataReadOption.setIsParse(2);
        }
        rnl.a("StressRepository", "fetchStressDetailData, groupUnitType = " + i + ", startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm") + ",sameDay = " + z);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d());
    }

    public ocd<CommonBackBean> b(String str, long j, long j2, int i, int i2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1017);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setSortOrder(i2);
        boolean z = h55.i(System.currentTimeMillis()) <= h55.i(j2);
        if (z) {
            dataReadOption.setIsParse(2);
        }
        rnl.c("StressRepository", "fetchStressDetailData, startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm") + " sameDay is " + z);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d());
    }

    public ocd<CommonBackBean> c(String str, int i, long j, long j2) {
        rnl.c("StressRepository", "fetchStressStatData, groupUnitType = " + i + ", startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(i);
        dataReadOption.setDataTable(1018);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d());
    }
}
