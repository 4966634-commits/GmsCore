package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;

/* loaded from: classes11.dex */
public class xtg {
    public ocd<CommonBackBean> a(long j, long j2) {
        rtg.c("RelaxRepository", "fetchRelaxDetailData, startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1024);
        dataReadOption.setReadHealthDataType(-2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
    }

    public ocd<CommonBackBean> b(long j, long j2) {
        rtg.c("RelaxRepository", "fetchRelaxHourStatData, groupUnitType = 8, startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(8);
        dataReadOption.setDataTable(1024);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
    }

    public ocd<CommonBackBean> c(int i, int i2, long j, long j2) {
        rtg.c("RelaxRepository", "fetchRelaxStatData, groupUnitType = " + i + ", startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j2, "yyyMMMdd HH:mm"));
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(i);
        dataReadOption.setDataTable(1025);
        dataReadOption.setReadHealthDataType(i2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
    }
}
