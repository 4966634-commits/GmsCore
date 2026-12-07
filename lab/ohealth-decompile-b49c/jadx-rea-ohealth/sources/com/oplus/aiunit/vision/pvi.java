package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class pvi {
    public final qvi a = new qvi();

    public static /* synthetic */ lvi a(Throwable th) {
        f2b.o("SleepCalibrationRepository", "getCalibrationData error:" + th.getMessage());
        return new lvi();
    }

    public ocd<lvi> c(String str, final long j, final long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1011);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.nvi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.d(j, j2, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.ovi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return pvi.a((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ lvi d(long j, long j2, CommonBackBean commonBackBean) throws Throwable {
        return this.a.c(j, j2, (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList<>() : (List) commonBackBean.getObj());
    }
}
